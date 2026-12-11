// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r96 extends fs8 {
    public final /* synthetic */ da6 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r96(da6 da6Var, Context context, ewb ewbVar) {
        super(ewbVar, context, true);
        this.S = da6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S.W1) {
            return;
        }
        super.invalidate();
    }
}
