// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ry1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ nva a;
    public final /* synthetic */ aha b;

    public ry1(nva nvaVar, aha ahaVar) {
        this.a = nvaVar;
        this.b = ahaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        nva nvaVar = this.a;
        nvaVar.post(new ip1(this, nvaVar, this.b, (byte) 7));
    }
}
