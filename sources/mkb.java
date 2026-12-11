// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class mkb extends go5 {
    public final /* synthetic */ ukb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkb(ukb ukbVar, Context context) {
        super(context);
        this.a = ukbVar;
    }

    @Override // go5, android.view.View
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
