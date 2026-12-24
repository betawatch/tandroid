// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ky1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ oxa a;
    public final /* synthetic */ yia b;

    public ky1(oxa oxaVar, yia yiaVar) {
        this.a = oxaVar;
        this.b = yiaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        oxa oxaVar = this.a;
        oxaVar.post(new op1(this, oxaVar, this.b, (byte) 7));
    }
}
