// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class at1 extends ei8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ wu1 c;

    public at1(wu1 wu1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = wu1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // ei8, ki8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Nb(i2, arrayList, z, z2);
    }

    @Override // ei8, ki8
    public final boolean T() {
        return false;
    }

    @Override // ei8, ki8
    public final vq5 k(int i) {
        return null;
    }

    @Override // ei8, ki8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // ei8, ki8
    public final int D(int i, bmf bmfVar) {
        return i;
    }
}
