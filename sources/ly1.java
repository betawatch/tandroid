// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ly1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ xta a;
    public final /* synthetic */ cga b;

    public ly1(xta xtaVar, cga cgaVar) {
        this.a = xtaVar;
        this.b = cgaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        xta xtaVar = this.a;
        xtaVar.post(new up1(this, xtaVar, this.b, (byte) 7));
    }
}
