// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
