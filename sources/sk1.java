// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class sk1 extends FrameLayout {
    public final t4f a;
    public final wie b;
    public final int c;
    public final int d;
    public final xe e;
    public final /* synthetic */ uk1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk1(uk1 uk1Var, Activity activity, int i, int i2, int i3, xe xeVar, wie wieVar) {
        super(activity);
        this.f = uk1Var;
        this.d = i;
        this.c = i2;
        this.b = wieVar;
        this.e = xeVar;
        t4f t4fVar = new t4f(activity, i2, i3, true, new d(this, (byte) 25), new ld1((Object) this, (byte) 5), null, wieVar);
        this.a = t4fVar;
        setClipChildren(false);
        setClipToPadding(false);
        t4fVar.setClipToPadding(false);
        t4fVar.A1(nm.M(12.0f), nm.M(16.0f), false);
        t4fVar.j3.r = false;
        t4fVar.setCaptureSectionsDecoratorAllowed(true);
        t4fVar.setOverScrollMode(0);
        addView(t4fVar, nqh.c(-1.0f, -1));
        t4fVar.setOnScrollListener(new rk1(this, xeVar, (byte) 0));
        c65 c65Var = uk1Var.y.g1;
        if (c65Var != null) {
            c65Var.b(t4fVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
