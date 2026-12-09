// default package

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class iz6 implements Parcelable {
    public static final Parcelable.Creator<iz6> CREATOR;
    public static final ot c;
    public static final String[] d;
    public final Bundle a;
    public MediaMetadata b;

    static {
        ot otVar = new ot(0);
        c = otVar;
        otVar.put("android.media.metadata.TITLE", 1);
        otVar.put("android.media.metadata.ARTIST", 1);
        otVar.put("android.media.metadata.DURATION", 0);
        otVar.put("android.media.metadata.ALBUM", 1);
        otVar.put("android.media.metadata.AUTHOR", 1);
        otVar.put("android.media.metadata.WRITER", 1);
        otVar.put("android.media.metadata.COMPOSER", 1);
        otVar.put("android.media.metadata.COMPILATION", 1);
        otVar.put("android.media.metadata.DATE", 1);
        otVar.put("android.media.metadata.YEAR", 0);
        otVar.put("android.media.metadata.GENRE", 1);
        otVar.put("android.media.metadata.TRACK_NUMBER", 0);
        otVar.put("android.media.metadata.NUM_TRACKS", 0);
        otVar.put("android.media.metadata.DISC_NUMBER", 0);
        otVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        otVar.put("android.media.metadata.ART", 2);
        otVar.put("android.media.metadata.ART_URI", 1);
        otVar.put("android.media.metadata.ALBUM_ART", 2);
        otVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        otVar.put("android.media.metadata.USER_RATING", 3);
        otVar.put("android.media.metadata.RATING", 3);
        otVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        otVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        otVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        otVar.put("android.media.metadata.DISPLAY_ICON", 2);
        otVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        otVar.put("android.media.metadata.MEDIA_ID", 1);
        otVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        otVar.put("android.media.metadata.MEDIA_URI", 1);
        otVar.put("android.media.metadata.ADVERTISEMENT", 0);
        otVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        d = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new p41((byte) 28);
    }

    public iz6(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.a = bundle2;
        ClassLoader classLoader = i37.class.getClassLoader();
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

    public iz6(Parcel parcel) {
        Bundle readBundle = parcel.readBundle(i37.class.getClassLoader());
        readBundle.getClass();
        this.a = readBundle;
    }
}
