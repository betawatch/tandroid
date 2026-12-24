// default package

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b77 implements Parcelable {
    public static final Parcelable.Creator<b77> CREATOR;
    public static final ru c;
    public static final String[] d;
    public final Bundle a;
    public MediaMetadata b;

    static {
        ru ruVar = new ru(0);
        c = ruVar;
        ruVar.put("android.media.metadata.TITLE", 1);
        ruVar.put("android.media.metadata.ARTIST", 1);
        ruVar.put("android.media.metadata.DURATION", 0);
        ruVar.put("android.media.metadata.ALBUM", 1);
        ruVar.put("android.media.metadata.AUTHOR", 1);
        ruVar.put("android.media.metadata.WRITER", 1);
        ruVar.put("android.media.metadata.COMPOSER", 1);
        ruVar.put("android.media.metadata.COMPILATION", 1);
        ruVar.put("android.media.metadata.DATE", 1);
        ruVar.put("android.media.metadata.YEAR", 0);
        ruVar.put("android.media.metadata.GENRE", 1);
        ruVar.put("android.media.metadata.TRACK_NUMBER", 0);
        ruVar.put("android.media.metadata.NUM_TRACKS", 0);
        ruVar.put("android.media.metadata.DISC_NUMBER", 0);
        ruVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        ruVar.put("android.media.metadata.ART", 2);
        ruVar.put("android.media.metadata.ART_URI", 1);
        ruVar.put("android.media.metadata.ALBUM_ART", 2);
        ruVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        ruVar.put("android.media.metadata.USER_RATING", 3);
        ruVar.put("android.media.metadata.RATING", 3);
        ruVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        ruVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        ruVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        ruVar.put("android.media.metadata.DISPLAY_ICON", 2);
        ruVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        ruVar.put("android.media.metadata.MEDIA_ID", 1);
        ruVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        ruVar.put("android.media.metadata.MEDIA_URI", 1);
        ruVar.put("android.media.metadata.ADVERTISEMENT", 0);
        ruVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        d = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new g61((byte) 28);
    }

    public b77(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.a = bundle2;
        ClassLoader classLoader = ab7.class.getClassLoader();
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

    public b77(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(ab7.class.getClassLoader());
        readBundle.getClass();
        this.a = readBundle;
    }
}
