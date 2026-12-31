// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jx9 extends ix9 {
    public byte d;

    public static jx9 d(String str, SharedPreferences sharedPreferences) {
        jx9 jx9Var = new jx9();
        jx9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        jx9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        jx9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return jx9Var;
    }

    @Override // ix9
    public final void b() {
        super.b();
        r8i.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(rf6.M0(2131745449, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745442, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(pm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(rf6.M0(2131745450, null));
        }
        LongSparseArray l = zhf.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(rf6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
