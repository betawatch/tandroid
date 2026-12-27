// default package

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class gt9 {
    public final cx4 a;
    public final t06 b;
    public final long c;
    public final List d;
    public final dk9 e;

    public gt9(cx4 cx4Var, t06 t06Var, pha phaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        i4h.f(!t06Var.isEmpty());
        this.a = cx4Var;
        this.b = t06.q(t06Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = phaVar.b(this);
        long j = phaVar.c;
        long j2 = phaVar.b;
        String str = ghe.a;
        this.c = ghe.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract gb3 b();

    public dk9 c() {
        return null;
    }
}
