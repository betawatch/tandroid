// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ly1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ lra a;
    public final /* synthetic */ lda b;

    public ly1(lra lraVar, lda ldaVar) {
        this.a = lraVar;
        this.b = ldaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        lra lraVar = this.a;
        lraVar.post(new po1(this, lraVar, this.b, (byte) 10));
    }
}
