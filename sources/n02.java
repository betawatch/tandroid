// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n02 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ g5b a;
    public final /* synthetic */ nqa b;

    public n02(g5b g5bVar, nqa nqaVar) {
        this.a = g5bVar;
        this.b = nqaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        g5b g5bVar = this.a;
        g5bVar.post(new jr1(this, g5bVar, this.b, (byte) 7));
    }
}
