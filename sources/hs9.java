// default package

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class hs9 {
    public final bx4 a;
    public final r06 b;
    public final long c;
    public final List d;
    public final dj9 e;

    public hs9(bx4 bx4Var, r06 r06Var, qga qgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        v2h.f(!r06Var.isEmpty());
        this.a = bx4Var;
        this.b = r06.q(r06Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = qgaVar.b(this);
        long j = qgaVar.c;
        long j2 = qgaVar.b;
        String str = ufe.a;
        this.c = ufe.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract fb3 b();

    public dj9 c() {
        return null;
    }
}
