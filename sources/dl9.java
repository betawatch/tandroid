// default package

import java.util.ArrayList;
import java.util.IdentityHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dl9 {
    public final al9 a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final wr e;
    public int f;
    public int g;
    public wr h;

    public dl9(al9 al9Var, ArrayList arrayList, int i, int i2, wr wrVar, int i3, int i4, wr wrVar2) {
        this.a = al9Var;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = wrVar;
        this.f = i3;
        this.g = i4;
        this.h = wrVar2;
    }

    public final qrc a(int i) {
        int i2 = i == this.c ? this.d : 0;
        int i3 = i == this.f ? this.g : Integer.MAX_VALUE;
        return (i2 == 0 && i3 == Integer.MAX_VALUE) ? (qrc) this.b.get(i) : b(i).x(i2, i3);
    }

    public final wr b(int i) {
        if (i == this.c) {
            return this.e;
        }
        int i2 = this.f;
        ArrayList arrayList = this.b;
        al9 al9Var = this.a;
        if (i != i2) {
            qrc qrcVar = (qrc) arrayList.get(i);
            IdentityHashMap identityHashMap = new IdentityHashMap();
            return new wr(qrcVar, identityHashMap, al9Var.o(qrcVar, 0, identityHashMap).length(), 0);
        }
        wr wrVar = this.h;
        if (wrVar != null) {
            return wrVar;
        }
        qrc qrcVar2 = (qrc) arrayList.get(i);
        IdentityHashMap identityHashMap2 = new IdentityHashMap();
        wr wrVar2 = new wr(qrcVar2, identityHashMap2, al9Var.o(qrcVar2, 0, identityHashMap2).length(), 0);
        this.h = wrVar2;
        return wrVar2;
    }
}
