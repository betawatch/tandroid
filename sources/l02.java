// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l02 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ g4b a;
    public final /* synthetic */ npa b;

    public l02(g4b g4bVar, npa npaVar) {
        this.a = g4bVar;
        this.b = npaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        g4b g4bVar = this.a;
        g4bVar.post(new hr1(this, g4bVar, this.b, (byte) 7));
    }
}
