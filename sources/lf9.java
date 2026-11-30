// default package

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class lf9 {
    public final np4 a;
    public final sq5 b;
    public final long c;
    public final List d;
    public final b69 e;

    public lf9(np4 np4Var, sq5 sq5Var, f3a f3aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        u0f.f(!sq5Var.isEmpty());
        this.a = np4Var;
        this.b = sq5.q(sq5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = f3aVar.b(this);
        long j = f3aVar.c;
        long j2 = f3aVar.b;
        String str = egc.a;
        this.c = egc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract v63 b();

    public b69 c() {
        return null;
    }
}
