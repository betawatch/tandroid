// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class uy9 extends ty9 {
    public byte d;

    public static uy9 d(String str, SharedPreferences sharedPreferences) {
        uy9 uy9Var = new uy9();
        uy9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        uy9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        uy9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return uy9Var;
    }

    @Override // ty9
    public final void b() {
        super.b();
        a5f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(pf6.M0(2131745635, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(pf6.M0(2131745628, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(ol.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(pf6.M0(2131745636, null));
        }
        LongSparseArray l = ygc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(pf6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
