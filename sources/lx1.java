// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lx1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ apa a;
    public final /* synthetic */ oba b;

    public lx1(apa apaVar, oba obaVar) {
        this.a = apaVar;
        this.b = obaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        apa apaVar = this.a;
        apaVar.post(new qo1(this, apaVar, this.b, (byte) 8));
    }
}
