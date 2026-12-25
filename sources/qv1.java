// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qv1 extends ws8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ wx1 c;

    public qv1(wx1 wx1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = wx1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Kb(i2, arrayList, z, z2);
    }

    @Override // ws8, ct8
    public final boolean T() {
        return false;
    }

    @Override // ws8, ct8
    public final vz5 k(int i) {
        return null;
    }

    @Override // ws8, ct8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // ws8, ct8
    public final int D(int i, bzc bzcVar) {
        return i;
    }
}
