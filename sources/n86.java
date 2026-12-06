// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n86 extends kr8 {
    public final /* synthetic */ z86 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n86(z86 z86Var, Context context, nvb nvbVar) {
        super(nvbVar, context, true);
        this.S = z86Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
