// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class csb extends hj6 {
    public final /* synthetic */ esb x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csb(esb esbVar, Context context, float f) {
        super(context, f);
        this.x0 = esbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
