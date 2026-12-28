// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ikb extends hp5 {
    public final /* synthetic */ qkb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ikb(qkb qkbVar, Context context) {
        super(context);
        this.a = qkbVar;
    }

    @Override // hp5, android.view.View
    public final void invalidate() {
        super.invalidate();
        d50 d50Var = this.a.J0;
        if (d50Var != null) {
            d50Var.m();
        }
    }
}
