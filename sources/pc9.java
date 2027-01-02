// default package

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class pc9 {
    public final wo4 a;
    public final xp5 b;
    public final long c;
    public final List d;
    public final z39 e;

    public pc9(wo4 wo4Var, xp5 xp5Var, fz9 fz9Var, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        d7i.f(!xp5Var.isEmpty());
        this.a = wo4Var;
        this.b = xp5.q(xp5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = fz9Var.b(this);
        long j = fz9Var.c;
        long j2 = fz9Var.b;
        String str = ojf.a;
        this.c = ojf.g0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract r53 b();

    public z39 d() {
        return null;
    }
}
