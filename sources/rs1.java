// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rs1 extends kf8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ku1 c;

    public rs1(ku1 ku1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = ku1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Nb(i2, arrayList, z, z2);
    }

    @Override // kf8, qf8
    public final boolean T() {
        return false;
    }

    @Override // kf8, qf8
    public final xo5 k(int i) {
        return null;
    }

    @Override // kf8, qf8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // kf8, qf8
    public final int D(int i, bmf bmfVar) {
        return i;
    }
}
