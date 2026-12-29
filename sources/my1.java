// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class my1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ rva a;
    public final /* synthetic */ vha b;

    public my1(rva rvaVar, vha vhaVar) {
        this.a = rvaVar;
        this.b = vhaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        rva rvaVar = this.a;
        rvaVar.post(new ip1(this, rvaVar, this.b, (byte) 8));
    }
}
