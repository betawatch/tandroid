// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hb9 extends ao4 {
    public final /* synthetic */ mb9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb9(mb9 mb9Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.V = mb9Var;
    }

    @Override // ao4
    public final int getAdditionalHeight() {
        x87 x87Var;
        mb9 mb9Var = this.V;
        if (mb9Var.I.isEmpty() || (x87Var = mb9Var.K) == null) {
            return 0;
        }
        return am.M(8.0f) + x87Var.getMeasuredHeight();
    }
}
