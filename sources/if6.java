// default package

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class if6 {
    public static final /* synthetic */ int a = 0;

    static {
        d16.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
    }

    public static long a(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                no6.j(uwb.i(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static g67 b(f67 f67Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        gk3 gk3Var = new gk3((byte) 24);
        gk3Var.O("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = f67Var.a;
        Bundle bundle = f67Var.K;
        Integer num = f67Var.q;
        Uri uri2 = f67Var.n;
        if (charSequence != null) {
            gk3Var.P(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = f67Var.e;
        if (charSequence2 != null) {
            gk3Var.P(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = f67Var.f;
        if (charSequence3 != null) {
            gk3Var.P(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = f67Var.g;
        if (charSequence4 != null) {
            gk3Var.P(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = f67Var.b;
        if (charSequence5 != null) {
            gk3Var.P(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = f67Var.c;
        if (charSequence6 != null) {
            gk3Var.P(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = f67Var.d;
        if (charSequence7 != null) {
            gk3Var.P(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (f67Var.u != null) {
            gk3Var.M(r7.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = f67Var.A;
        if (charSequence8 != null) {
            gk3Var.P(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = f67Var.B;
        if (charSequence9 != null) {
            gk3Var.P(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            gk3Var.O("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            gk3Var.O("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            gk3Var.O("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            gk3Var.O("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            gk3Var.L("android.media.metadata.DISPLAY_ICON", bitmap);
            gk3Var.L("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            gk3Var.M(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = f67Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        gk3Var.M(j, "android.media.metadata.DURATION");
        kj9 d = d(f67Var.i);
        if (d != null) {
            gk3Var.N("android.media.metadata.USER_RATING", d);
        }
        kj9 d2 = d(f67Var.j);
        if (d2 != null) {
            gk3Var.N("android.media.metadata.RATING", d2);
        }
        if (f67Var.J != null) {
            gk3Var.M(r6.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    gk3Var.P((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    gk3Var.M(((Number) obj).longValue(), str2);
                }
            }
        }
        return new g67((Bundle) gk3Var.b);
    }

    public static ij9 c(kj9 kj9Var) {
        if (kj9Var == null) {
            return null;
        }
        float f = kj9Var.b;
        int i = kj9Var.a;
        switch (i) {
            case 1:
                if (kj9Var.b()) {
                    return new vr5(i == 1 && f == 1.0f);
                }
                return new vr5();
            case 2:
                if (kj9Var.b()) {
                    return new wtd(i == 2 && f == 1.0f);
                }
                return new wtd();
            case 3:
                return kj9Var.b() ? new pdb(3, kj9Var.a()) : new pdb(3);
            case 4:
                return kj9Var.b() ? new pdb(4, kj9Var.a()) : new pdb(4);
            case 5:
                return kj9Var.b() ? new pdb(5, kj9Var.a()) : new pdb(5);
            case 6:
                if (!kj9Var.b()) {
                    return new lm8();
                }
                if (i != 6 || !kj9Var.b()) {
                    f = -1.0f;
                }
                return new lm8(f);
            default:
                return null;
        }
    }

    public static kj9 d(ij9 ij9Var) {
        if (ij9Var != null) {
            int e = e(ij9Var);
            if (!ij9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new kj9(e, -1.0f);
                    default:
                        return null;
                }
            }
            switch (e) {
                case 1:
                    return new kj9(1, ((vr5) ij9Var).c ? 1.0f : 0.0f);
                case 2:
                    return new kj9(2, ((wtd) ij9Var).c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return kj9.d(((pdb) ij9Var).c, e);
                case 6:
                    return kj9.c(((lm8) ij9Var).b);
            }
        }
        return null;
    }

    public static int e(ij9 ij9Var) {
        if (ij9Var instanceof vr5) {
            return 1;
        }
        if (ij9Var instanceof wtd) {
            return 2;
        }
        if (!(ij9Var instanceof pdb)) {
            return ij9Var instanceof lm8 ? 6 : 0;
        }
        int i = ((pdb) ij9Var).b;
        int i2 = 3;
        if (i != 3) {
            i2 = 4;
            if (i != 4) {
                i2 = 5;
                if (i != 5) {
                    return 0;
                }
            }
        }
        return i2;
    }
}
