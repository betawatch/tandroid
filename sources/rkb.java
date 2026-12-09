// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class rkb extends ho5 {
    public final /* synthetic */ zkb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rkb(zkb zkbVar, Context context) {
        super(context);
        this.a = zkbVar;
    }

    @Override // ho5, android.view.View
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
