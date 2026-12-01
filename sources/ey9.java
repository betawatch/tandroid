// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ey9 extends dy9 {
    public byte d;

    public static ey9 d(String str, SharedPreferences sharedPreferences) {
        ey9 ey9Var = new ey9();
        ey9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        ey9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        ey9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return ey9Var;
    }

    @Override // dy9
    public final void b() {
        super.b();
        c4f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(ue6.M0(2131745638, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(ue6.M0(2131745631, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(gl.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(ue6.M0(2131745639, null));
        }
        LongSparseArray l = dgc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(ue6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
