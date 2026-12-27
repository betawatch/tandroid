// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class faa extends eaa {
    public byte d;

    public static faa d(String str, SharedPreferences sharedPreferences) {
        faa faaVar = new faa();
        faaVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        faaVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        faaVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return faaVar;
    }

    @Override // eaa
    public final void b() {
        super.b();
        u4h.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(oo6.M0(2131745482, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(oo6.M0(2131745475, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(an.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(oo6.M0(2131745483, null));
        }
        LongSparseArray l = aee.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(oo6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
