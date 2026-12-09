// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ly3 extends erc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ mz3 c;

    public ly3(mz3 mz3Var, boolean z, Context context) {
        this.c = mz3Var;
        this.a = z;
        this.b = context;
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
        wy3 wy3Var = (wy3) view;
        if (this.a) {
            i = 1;
        }
        wy3Var.a(i);
    }

    @Override // erc
    public final View d(int i) {
        Context context = this.b;
        mz3 mz3Var = this.c;
        return i == 1 ? new vy3(mz3Var, context) : new bz3(mz3Var, context);
    }

    @Override // erc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // erc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
