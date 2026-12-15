// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ mva a;
    public final /* synthetic */ zga b;

    public ry1(mva mvaVar, zga zgaVar) {
        this.a = mvaVar;
        this.b = zgaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        mva mvaVar = this.a;
        mvaVar.post(new ip1(this, mvaVar, this.b, (byte) 7));
    }
}
