// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mx1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ ppa a;
    public final /* synthetic */ tba b;

    public mx1(ppa ppaVar, tba tbaVar) {
        this.a = ppaVar;
        this.b = tbaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        ppa ppaVar = this.a;
        ppaVar.post(new qn1(this, ppaVar, this.b, (byte) 10));
    }
}
