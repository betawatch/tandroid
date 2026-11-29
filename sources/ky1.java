// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ky1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ qoa a;
    public final /* synthetic */ taa b;

    public ky1(qoa qoaVar, taa taaVar) {
        this.a = qoaVar;
        this.b = taaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        qoa qoaVar = this.a;
        qoaVar.post(new oo1(this, qoaVar, this.b, (byte) 10));
    }
}
