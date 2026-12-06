// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qy1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ lta a;
    public final /* synthetic */ efa b;

    public qy1(lta ltaVar, efa efaVar) {
        this.a = ltaVar;
        this.b = efaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        lta ltaVar = this.a;
        ltaVar.post(new to1(this, ltaVar, this.b, (byte) 10));
    }
}
