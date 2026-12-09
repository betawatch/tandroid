// default package

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ak9 {
    public final ur4 a;
    public final cu5 b;
    public final long c;
    public final List d;
    public final ua9 e;

    public ak9(ur4 ur4Var, cu5 cu5Var, k7a k7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        p5f.f(!cu5Var.isEmpty());
        this.a = ur4Var;
        this.b = cu5.q(cu5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = k7aVar.b(this);
        long j = k7aVar.c;
        long j2 = k7aVar.b;
        String str = wkc.a;
        this.c = wkc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract s83 b();

    public ua9 c() {
        return null;
    }
}
