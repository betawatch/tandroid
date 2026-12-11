// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ bua a;
    public final /* synthetic */ rfa b;

    public ry1(bua buaVar, rfa rfaVar) {
        this.a = buaVar;
        this.b = rfaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        bua buaVar = this.a;
        buaVar.post(new wo1(this, buaVar, this.b, (byte) 9));
    }
}
