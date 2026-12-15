// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ pva a;
    public final /* synthetic */ cha b;

    public ry1(pva pvaVar, cha chaVar) {
        this.a = pvaVar;
        this.b = chaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        pva pvaVar = this.a;
        pvaVar.post(new ip1(this, pvaVar, this.b, (byte) 7));
    }
}
