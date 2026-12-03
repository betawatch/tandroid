// default package

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nx6 implements Parcelable {
    public static final Parcelable.Creator<nx6> CREATOR;
    public static final ct c;
    public static final String[] d;
    public final Bundle a;
    public MediaMetadata b;

    static {
        ct ctVar = new ct(0);
        c = ctVar;
        ctVar.put("android.media.metadata.TITLE", 1);
        ctVar.put("android.media.metadata.ARTIST", 1);
        ctVar.put("android.media.metadata.DURATION", 0);
        ctVar.put("android.media.metadata.ALBUM", 1);
        ctVar.put("android.media.metadata.AUTHOR", 1);
        ctVar.put("android.media.metadata.WRITER", 1);
        ctVar.put("android.media.metadata.COMPOSER", 1);
        ctVar.put("android.media.metadata.COMPILATION", 1);
        ctVar.put("android.media.metadata.DATE", 1);
        ctVar.put("android.media.metadata.YEAR", 0);
        ctVar.put("android.media.metadata.GENRE", 1);
        ctVar.put("android.media.metadata.TRACK_NUMBER", 0);
        ctVar.put("android.media.metadata.NUM_TRACKS", 0);
        ctVar.put("android.media.metadata.DISC_NUMBER", 0);
        ctVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        ctVar.put("android.media.metadata.ART", 2);
        ctVar.put("android.media.metadata.ART_URI", 1);
        ctVar.put("android.media.metadata.ALBUM_ART", 2);
        ctVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        ctVar.put("android.media.metadata.USER_RATING", 3);
        ctVar.put("android.media.metadata.RATING", 3);
        ctVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        ctVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        ctVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        ctVar.put("android.media.metadata.DISPLAY_ICON", 2);
        ctVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        ctVar.put("android.media.metadata.MEDIA_ID", 1);
        ctVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        ctVar.put("android.media.metadata.MEDIA_URI", 1);
        ctVar.put("android.media.metadata.ADVERTISEMENT", 0);
        ctVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        d = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new f41((byte) 28);
    }

    public nx6(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.a = bundle2;
        ClassLoader classLoader = o17.class.getClassLoader();
        classLoader.getClass();
        bundle2.setClassLoader(classLoader);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.a);
    }

    public nx6(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(o17.class.getClassLoader());
        readBundle.getClass();
        this.a = readBundle;
    }
}
