// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class sm9 extends tm9 {
    public final od9 f;
    public final hm8 h;

    public sm9(is4 is4Var, lv5 lv5Var, iaa iaaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, lv5Var, iaaVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((gi0) lv5Var.get(0)).a);
        long j = iaaVar.e;
        od9 od9Var = j <= 0 ? null : new od9(iaaVar.d, j, null);
        this.f = od9Var;
        this.h = od9Var == null ? new hm8(new od9(0L, -1L, null), (byte) 19) : null;
    }

    @Override // tm9
    public final String b() {
        return null;
    }

    @Override // tm9
    public final z83 c() {
        return this.h;
    }

    @Override // tm9
    public final od9 d() {
        return this.f;
    }
}
