// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bt9 extends at9 {
    public byte d;

    public static bt9 d(String str, SharedPreferences sharedPreferences) {
        bt9 bt9Var = new bt9();
        bt9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        bt9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        bt9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return bt9Var;
    }

    @Override // at9
    public final void b() {
        super.b();
        e9i.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(md6.M0(2131745449, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(md6.M0(2131745442, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(pm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(md6.M0(2131745450, null));
        }
        LongSparseArray l = yhf.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(md6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
