// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h3a extends g3a {
    public byte d;

    public static h3a d(String str, SharedPreferences sharedPreferences) {
        h3a h3aVar = new h3a();
        h3aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        h3aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        h3aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return h3aVar;
    }

    @Override // g3a
    public final void b() {
        super.b();
        q0i.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(fj6.M0(2131745449, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(fj6.M0(2131745442, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(nm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(fj6.M0(2131745450, null));
        }
        LongSparseArray l = t9f.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(fj6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
