// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ jva a;
    public final /* synthetic */ wga b;

    public ry1(jva jvaVar, wga wgaVar) {
        this.a = jvaVar;
        this.b = wgaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        jva jvaVar = this.a;
        jvaVar.post(new ip1(this, jvaVar, this.b, (byte) 7));
    }
}
