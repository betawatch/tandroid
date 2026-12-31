// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ip9 {
    public final fp9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final jp9 e;
    public int f;
    public int g;
    public jp9 h;

    public ip9(fp9 fp9Var, ArrayList arrayList, int i, int i2, jp9 jp9Var, int i3, int i4, jp9 jp9Var2) {
        this.a = fp9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = jp9Var;
        this.f = i3;
        this.g = i4;
        this.h = jp9Var2;
    }

    public final urc a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (urc) this.b.get(i) : b(i).b(i2, i3);
    }

    public final jp9 b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        fp9 fp9Var = this.a;
        if (i != i2) {
            urc urcVar = (urc) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new jp9(urcVar, identityHashMap, fp9Var.o(urcVar, 0, identityHashMap).length(), 0);
        }
        jp9 jp9Var = this.h;
        if (jp9Var != null) {
            return jp9Var;
        }
        urc urcVar2 = (urc) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        jp9 jp9Var2 = new jp9(urcVar2, identityHashMap2, fp9Var.o(urcVar2, 0, identityHashMap2).length(), 0);
        this.h = jp9Var2;
        return jp9Var2;
    }
}
