// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jt1 extends kh8 {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ov1 c;

    public jt1(ov1 ov1Var, ArrayList arrayList, boolean[] zArr) {
        this.c = ov1Var;
        this.a = arrayList;
        this.b = zArr;
    }

    @Override // kh8, qh8
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!this.b[size]) {
                arrayList.remove(size);
            }
        }
        this.c.Bb(i2, arrayList, z, z2);
    }

    @Override // kh8, qh8
    public final boolean T() {
        return false;
    }

    @Override // kh8, qh8
    public final mq5 k(int i) {
        return null;
    }

    @Override // kh8, qh8
    public final boolean w(int i) {
        return this.b[i];
    }

    @Override // kh8, qh8
    public final int D(int i, sjc sjcVar) {
        return i;
    }
}
