// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mx1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ ioa a;
    public final /* synthetic */ naa b;

    public mx1(ioa ioaVar, naa naaVar) {
        this.a = ioaVar;
        this.b = naaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        ioa ioaVar = this.a;
        ioaVar.post(new qn1(this, ioaVar, this.b, (byte) 10));
    }
}
