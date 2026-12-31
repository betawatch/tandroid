// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class or7 extends uaf {
    public final /* synthetic */ pr7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or7(pr7 pr7Var, Activity activity, wue wueVar) {
        super(activity, wueVar);
        this.x = pr7Var;
    }

    @Override // uaf, tue
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(ave.u0(ave.F6, this.x.getResourceProvider()));
    }
}
