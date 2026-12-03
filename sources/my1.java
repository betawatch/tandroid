// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
