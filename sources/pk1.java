// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pk1 extends FrameLayout {
    public final pjc a;
    public final rxb b;
    public final int c;
    public final int d;
    public final be e;
    public final /* synthetic */ rk1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk1(rk1 rk1Var, Activity activity, int i, int i2, int i3, be beVar, rxb rxbVar) {
        super(activity);
        this.f = rk1Var;
        this.d = i;
        this.c = i2;
        this.b = rxbVar;
        this.e = beVar;
        pjc pjcVar = new pjc(activity, i2, i3, true, new c(this, (byte) 25), new ff1((Object) this, (byte) 3), null, rxbVar);
        this.a = pjcVar;
        setClipChildren(false);
        setClipToPadding(false);
        pjcVar.setClipToPadding(false);
        pjcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
        pjcVar.h3.r = false;
        pjcVar.setCaptureSectionsDecoratorAllowed(true);
        pjcVar.setOverScrollMode(0);
        addView(pjcVar, x2f.c(-1.0f, -1));
        pjcVar.setOnScrollListener(new ok1(this, beVar, (byte) 0));
        j45 j45Var = rk1Var.y.d1;
        if (j45Var != null) {
            j45Var.b(pjcVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
