// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class my1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ mra a;
    public final /* synthetic */ mda b;

    public my1(mra mraVar, mda mdaVar) {
        this.a = mraVar;
        this.b = mdaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        mra mraVar = this.a;
        mraVar.post(new ko1(this, mraVar, this.b, (byte) 10));
    }
}
