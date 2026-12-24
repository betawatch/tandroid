// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class d4a extends c4a {
    public byte d;

    public static d4a d(String str, SharedPreferences sharedPreferences) {
        d4a d4aVar = new d4a();
        d4aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        d4aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        d4aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return d4aVar;
    }

    @Override // c4a
    public final void b() {
        super.b();
        ycf.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(wi6.M0(2131745510, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(wi6.M0(2131745503, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(bm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(wi6.M0(2131745511, null));
        }
        LongSparseArray l = znc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(wi6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
