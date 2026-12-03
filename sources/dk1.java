// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dk1 extends FrameLayout {
    public final pfc a;
    public final rtb b;
    public final int c;
    public final int d;
    public final ge e;
    public final /* synthetic */ fk1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk1(fk1 fk1Var, Activity activity, int i, int i2, int i3, ge geVar, rtb rtbVar) {
        super(activity);
        this.f = fk1Var;
        this.d = i;
        this.c = i2;
        this.b = rtbVar;
        this.e = geVar;
        pfc pfcVar = new pfc(activity, i2, i3, true, new c(this, (byte) 25), new re1((Object) this, (byte) 3), null, rtbVar);
        this.a = pfcVar;
        setClipChildren(false);
        setClipToPadding(false);
        pfcVar.setClipToPadding(false);
        pfcVar.z1(ol.M(12.0f), ol.M(16.0f), false);
        pfcVar.g3.r = false;
        pfcVar.setCaptureSectionsDecoratorAllowed(true);
        pfcVar.setOverScrollMode(0);
        addView(pfcVar, sye.c(-1.0f, -1));
        pfcVar.setOnScrollListener(new ck1(this, geVar, (byte) 0));
        d25 d25Var = fk1Var.x.d1;
        if (d25Var != null) {
            d25Var.b(pfcVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
