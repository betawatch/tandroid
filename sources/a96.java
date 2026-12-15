// default package

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class a96 {
    public static final /* synthetic */ int a = 0;

    static {
        iv5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                ei6.j(ms9.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static rz6 b(pz6 pz6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        t64 t64Var = new t64((byte) 18);
        t64Var.u0("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = pz6Var.a;
        Bundle bundle = pz6Var.K;
        Integer num = pz6Var.q;
        Uri uri2 = pz6Var.n;
        if (charSequence != null) {
            t64Var.v0(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = pz6Var.e;
        if (charSequence2 != null) {
            t64Var.v0(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = pz6Var.f;
        if (charSequence3 != null) {
            t64Var.v0(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = pz6Var.g;
        if (charSequence4 != null) {
            t64Var.v0(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = pz6Var.b;
        if (charSequence5 != null) {
            t64Var.v0(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = pz6Var.c;
        if (charSequence6 != null) {
            t64Var.v0(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = pz6Var.d;
        if (charSequence7 != null) {
            t64Var.v0(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (pz6Var.u != null) {
            t64Var.s0(r7.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = pz6Var.A;
        if (charSequence8 != null) {
            t64Var.v0(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = pz6Var.B;
        if (charSequence9 != null) {
            t64Var.v0(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            t64Var.u0("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            t64Var.u0("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            t64Var.u0("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            t64Var.u0("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            t64Var.r0("android.media.metadata.DISPLAY_ICON", bitmap);
            t64Var.r0("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            t64Var.s0(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = pz6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        t64Var.s0(j, "android.media.metadata.DURATION");
        tb9 d = d(pz6Var.i);
        if (d != null) {
            t64Var.t0("android.media.metadata.USER_RATING", d);
        }
        tb9 d2 = d(pz6Var.j);
        if (d2 != null) {
            t64Var.t0("android.media.metadata.RATING", d2);
        }
        if (pz6Var.J != null) {
            t64Var.s0(r6.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    t64Var.v0((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    t64Var.s0(((Number) obj).longValue(), str2);
                }
            }
        }
        return new rz6((Bundle) t64Var.a);
    }

    public static rb9 c(tb9 tb9Var) {
        if (tb9Var == null) {
            return null;
        }
        float f = tb9Var.b;
        int i = tb9Var.a;
        switch (i) {
            case 1:
                if (tb9Var.b()) {
                    return new cm5(i == 1 && f == 1.0f);
                }
                return new cm5();
            case 2:
                if (tb9Var.b()) {
                    return new k1c(i == 2 && f == 1.0f);
                }
                return new k1c();
            case 3:
                return tb9Var.b() ? new x4b(3, tb9Var.a()) : new x4b(3);
            case 4:
                return tb9Var.b() ? new x4b(4, tb9Var.a()) : new x4b(4);
            case 5:
                return tb9Var.b() ? new x4b(5, tb9Var.a()) : new x4b(5);
            case 6:
                if (!tb9Var.b()) {
                    return new hf8();
                }
                if (i != 6 || !tb9Var.b()) {
                    f = -1.0f;
                }
                return new hf8(f);
            default:
                return null;
        }
    }

    public static tb9 d(rb9 rb9Var) {
        if (rb9Var != null) {
            int e = e(rb9Var);
            if (!rb9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new tb9(e, -1.0f);
                    default:
                        return null;
                }
            }
            switch (e) {
                case 1:
                    return new tb9(1, ((cm5) rb9Var).c ? 1.0f : 0.0f);
                case 2:
                    return new tb9(2, ((k1c) rb9Var).c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return tb9.d(((x4b) rb9Var).c, e);
                case 6:
                    return tb9.c(((hf8) rb9Var).b);
            }
        }
        return null;
    }

    public static int e(rb9 rb9Var) {
        if (rb9Var instanceof cm5) {
            return 1;
        }
        if (rb9Var instanceof k1c) {
            return 2;
        }
        if (!(rb9Var instanceof x4b)) {
            return rb9Var instanceof hf8 ? 6 : 0;
        }
        int i = ((x4b) rb9Var).b;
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
