// default package

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class l66 {
    public static final /* synthetic */ int a = 0;

    static {
        ws5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                pf6.i(ep9.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static nx6 b(lx6 lx6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        mx6 mx6Var = new mx6();
        mx6Var.k("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = lx6Var.a;
        Bundle bundle = lx6Var.K;
        Integer num = lx6Var.q;
        Uri uri2 = lx6Var.n;
        if (charSequence != null) {
            mx6Var.l(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = lx6Var.e;
        if (charSequence2 != null) {
            mx6Var.l(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = lx6Var.f;
        if (charSequence3 != null) {
            mx6Var.l(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = lx6Var.g;
        if (charSequence4 != null) {
            mx6Var.l(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = lx6Var.b;
        if (charSequence5 != null) {
            mx6Var.l(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = lx6Var.c;
        if (charSequence6 != null) {
            mx6Var.l(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = lx6Var.d;
        if (charSequence7 != null) {
            mx6Var.l(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (lx6Var.u != null) {
            mx6Var.i(r7.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = lx6Var.A;
        if (charSequence8 != null) {
            mx6Var.l(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = lx6Var.B;
        if (charSequence9 != null) {
            mx6Var.l(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            mx6Var.k("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            mx6Var.k("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            mx6Var.k("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            mx6Var.k("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            mx6Var.h("android.media.metadata.DISPLAY_ICON", bitmap);
            mx6Var.h("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            mx6Var.i(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = lx6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        mx6Var.i(j, "android.media.metadata.DURATION");
        e89 d = d(lx6Var.i);
        if (d != null) {
            mx6Var.j("android.media.metadata.USER_RATING", d);
        }
        e89 d2 = d(lx6Var.j);
        if (d2 != null) {
            mx6Var.j("android.media.metadata.RATING", d2);
        }
        if (lx6Var.J != null) {
            mx6Var.i(r6.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    mx6Var.l((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    mx6Var.i(((Number) obj).longValue(), str2);
                }
            }
        }
        return new nx6(mx6Var.a);
    }

    public static c89 c(e89 e89Var) {
        if (e89Var == null) {
            return null;
        }
        float f = e89Var.b;
        int i = e89Var.a;
        switch (i) {
            case 1:
                if (e89Var.b()) {
                    return new qj5(i == 1 && f == 1.0f);
                }
                return new qj5();
            case 2:
                if (e89Var.b()) {
                    return new gxb(i == 2 && f == 1.0f);
                }
                return new gxb();
            case 3:
                return e89Var.b() ? new y0b(3, e89Var.a()) : new y0b(3);
            case 4:
                return e89Var.b() ? new y0b(4, e89Var.a()) : new y0b(4);
            case 5:
                return e89Var.b() ? new y0b(5, e89Var.a()) : new y0b(5);
            case 6:
                if (!e89Var.b()) {
                    return new ub8();
                }
                if (i != 6 || !e89Var.b()) {
                    f = -1.0f;
                }
                return new ub8(f);
            default:
                return null;
        }
    }

    public static e89 d(c89 c89Var) {
        if (c89Var != null) {
            int e = e(c89Var);
            if (!c89Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new e89(e, -1.0f);
                    default:
                        return null;
                }
            }
            switch (e) {
                case 1:
                    return new e89(1, ((qj5) c89Var).c ? 1.0f : 0.0f);
                case 2:
                    return new e89(2, ((gxb) c89Var).c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return e89.d(((y0b) c89Var).c, e);
                case 6:
                    return e89.c(((ub8) c89Var).b);
            }
        }
        return null;
    }

    public static int e(c89 c89Var) {
        if (c89Var instanceof qj5) {
            return 1;
        }
        if (c89Var instanceof gxb) {
            return 2;
        }
        if (!(c89Var instanceof y0b)) {
            return c89Var instanceof ub8 ? 6 : 0;
        }
        int i = ((y0b) c89Var).b;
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
