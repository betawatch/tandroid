// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g02 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ y4b a;
    public final /* synthetic */ fqa b;

    public g02(y4b y4bVar, fqa fqaVar) {
        this.a = y4bVar;
        this.b = fqaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        y4b y4bVar = this.a;
        y4bVar.post(new dr1(this, y4bVar, this.b, (byte) 7));
    }
}
