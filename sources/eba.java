// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class eba extends dba {
    public byte d;

    public static eba d(String str, SharedPreferences sharedPreferences) {
        eba ebaVar = new eba();
        ebaVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        ebaVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        ebaVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return ebaVar;
    }

    @Override // dba
    public final void b() {
        super.b();
        i6h.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(qo6.M0(2131745482, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(qo6.M0(2131745475, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(an.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(qo6.M0(2131745483, null));
        }
        LongSparseArray l = mfe.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(qo6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
