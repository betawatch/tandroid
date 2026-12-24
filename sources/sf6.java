// default package

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class sf6 {
    public static final /* synthetic */ int a = 0;

    static {
        n16.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                wo6.j(dg9.m(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static b77 b(a77 a77Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        oo4 oo4Var = new oo4((byte) 18);
        oo4Var.A("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = a77Var.a;
        Bundle bundle = a77Var.K;
        Integer num = a77Var.q;
        Uri uri2 = a77Var.n;
        if (charSequence != null) {
            oo4Var.F(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = a77Var.e;
        if (charSequence2 != null) {
            oo4Var.F(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = a77Var.f;
        if (charSequence3 != null) {
            oo4Var.F(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = a77Var.g;
        if (charSequence4 != null) {
            oo4Var.F(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = a77Var.b;
        if (charSequence5 != null) {
            oo4Var.F(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = a77Var.c;
        if (charSequence6 != null) {
            oo4Var.F(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = a77Var.d;
        if (charSequence7 != null) {
            oo4Var.F(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        if (a77Var.u != null) {
            oo4Var.y(r7.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = a77Var.A;
        if (charSequence8 != null) {
            oo4Var.F(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = a77Var.B;
        if (charSequence9 != null) {
            oo4Var.F(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            oo4Var.A("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            oo4Var.A("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            oo4Var.A("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            oo4Var.A("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            oo4Var.v("android.media.metadata.DISPLAY_ICON", bitmap);
            oo4Var.v("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            oo4Var.y(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = a77Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        oo4Var.y(j, "android.media.metadata.DURATION");
        qk9 d = d(a77Var.i);
        if (d != null) {
            oo4Var.z("android.media.metadata.USER_RATING", d);
        }
        qk9 d2 = d(a77Var.j);
        if (d2 != null) {
            oo4Var.z("android.media.metadata.RATING", d2);
        }
        if (a77Var.J != null) {
            oo4Var.y(r6.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj == null || (obj instanceof CharSequence)) {
                    oo4Var.F((CharSequence) obj, str2);
                } else if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                    oo4Var.y(((Number) obj).longValue(), str2);
                }
            }
        }
        return new b77((Bundle) oo4Var.b);
    }

    public static ok9 c(qk9 qk9Var) {
        if (qk9Var == null) {
            return null;
        }
        float f = qk9Var.b;
        int i = qk9Var.a;
        switch (i) {
            case 1:
                if (qk9Var.b()) {
                    return new gs5(i == 1 && f == 1.0f);
                }
                return new gs5();
            case 2:
                if (qk9Var.b()) {
                    return new ccc(i == 2 && f == 1.0f);
                }
                return new ccc();
            case 3:
                return qk9Var.b() ? new ueb(3, qk9Var.a()) : new ueb(3);
            case 4:
                return qk9Var.b() ? new ueb(4, qk9Var.a()) : new ueb(4);
            case 5:
                return qk9Var.b() ? new ueb(5, qk9Var.a()) : new ueb(5);
            case 6:
                if (!qk9Var.b()) {
                    return new pn8();
                }
                if (i != 6 || !qk9Var.b()) {
                    f = -1.0f;
                }
                return new pn8(f);
            default:
                return null;
        }
    }

    public static qk9 d(ok9 ok9Var) {
        if (ok9Var != null) {
            int e = e(ok9Var);
            if (!ok9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new qk9(e, -1.0f);
                    default:
                        return null;
                }
            }
            switch (e) {
                case 1:
                    return new qk9(1, ((gs5) ok9Var).c ? 1.0f : 0.0f);
                case 2:
                    return new qk9(2, ((ccc) ok9Var).c ? 1.0f : 0.0f);
                case 3:
                case 4:
                case 5:
                    return qk9.d(((ueb) ok9Var).c, e);
                case 6:
                    return qk9.c(((pn8) ok9Var).b);
            }
        }
        return null;
    }

    public static int e(ok9 ok9Var) {
        if (ok9Var instanceof gs5) {
            return 1;
        }
        if (ok9Var instanceof ccc) {
            return 2;
        }
        if (!(ok9Var instanceof ueb)) {
            return ok9Var instanceof pn8 ? 6 : 0;
        }
        int i = ((ueb) ok9Var).b;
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
