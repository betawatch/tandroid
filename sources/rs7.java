// default package

import android.app.Activity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rs7 extends obc {
    public final /* synthetic */ ss7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs7(ss7 ss7Var, Activity activity, nvb nvbVar) {
        super(activity, nvbVar);
        this.x = ss7Var;
    }

    @Override // obc, kvb
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(svb.w0(svb.L6, this.x.getResourceProvider()));
    }
}
