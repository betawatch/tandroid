// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rgb extends zb6 {
    public final /* synthetic */ tgb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rgb(tgb tgbVar, Context context, float f) {
        super(context, f);
        this.u0 = tgbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
