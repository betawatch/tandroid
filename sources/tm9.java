// default package

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class tm9 {
    public final is4 a;
    public final lv5 b;
    public final long c;
    public final List d;
    public final od9 e;

    public tm9(is4 is4Var, lv5 lv5Var, jaa jaaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        uaf.f(!lv5Var.isEmpty());
        this.a = is4Var;
        this.b = lv5.q(lv5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = jaaVar.b(this);
        long j = jaaVar.c;
        long j2 = jaaVar.b;
        String str = spc.a;
        this.c = spc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String b() {
        return null;
    }

    public abstract z83 c();

    public od9 d() {
        return null;
    }
}
