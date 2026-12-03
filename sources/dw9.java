// default package

import android.view.Surface;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dw9 implements ax9 {
    public final /* synthetic */ ow9 a;

    public dw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // ax9
    public final void a(int i, int i2) {
        pl.e3(new vt(this, i / i2, (byte) 4));
    }

    @Override // ax9
    public final boolean b() {
        return true;
    }

    @Override // ax9
    public final Surface getSurface() {
        return this.a.r0;
    }
}
