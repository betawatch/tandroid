// default package

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ns9 {
    public final gx4 a;
    public final x06 b;
    public final long c;
    public final List d;
    public final ij9 e;

    public ns9(gx4 gx4Var, x06 x06Var, xga xgaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        tjf.f(!x06Var.isEmpty());
        this.a = gx4Var;
        this.b = x06.q(x06Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = xgaVar.b(this);
        long j = xgaVar.c;
        long j2 = xgaVar.b;
        String str = swc.a;
        this.c = swc.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract mb3 b();

    public ij9 c() {
        return null;
    }
}
