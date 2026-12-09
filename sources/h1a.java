// default package

import android.content.SharedPreferences;
import android.util.LongSparseArray;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class h1a extends g1a {
    public byte d;

    public static h1a d(String str, SharedPreferences sharedPreferences) {
        h1a h1aVar = new h1a();
        h1aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        h1aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        h1aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return h1aVar;
    }

    @Override // g1a
    public final void b() {
        super.b();
        t7f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(kh6.M0(2131745584, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(kh6.M0(2131745577, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(bm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(kh6.M0(2131745585, null));
        }
        LongSparseArray l = njc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(kh6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}
