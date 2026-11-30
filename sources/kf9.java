// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kf9 extends lf9 {
    public final b69 f;
    public final es8 h;

    public kf9(np4 np4Var, sq5 sq5Var, e3a e3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(np4Var, sq5Var, e3aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((xg0) sq5Var.get(0)).a);
        long j = e3aVar.e;
        b69 b69Var = j <= 0 ? null : new b69(e3aVar.d, j, null);
        this.f = b69Var;
        this.h = b69Var == null ? new es8(new b69(0L, -1L, null), (byte) 17) : null;
    }

    @Override // lf9
    public final String a() {
        return null;
    }

    @Override // lf9
    public final v63 b() {
        return this.h;
    }

    @Override // lf9
    public final b69 c() {
        return this.f;
    }
}
