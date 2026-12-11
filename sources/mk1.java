// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mk1 extends FrameLayout {
    public final whc a;
    public final ewb b;
    public final int c;
    public final int d;
    public final ae e;
    public final /* synthetic */ ok1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk1(ok1 ok1Var, Activity activity, int i, int i2, int i3, ae aeVar, ewb ewbVar) {
        super(activity);
        this.f = ok1Var;
        this.d = i;
        this.c = i2;
        this.b = ewbVar;
        this.e = aeVar;
        whc whcVar = new whc(activity, i2, i3, true, new c(this, (byte) 25), new bf1((Object) this, (byte) 3), null, ewbVar);
        this.a = whcVar;
        setClipChildren(false);
        setClipToPadding(false);
        whcVar.setClipToPadding(false);
        whcVar.z1(am.M(12.0f), am.M(16.0f), false);
        whcVar.h3.r = false;
        whcVar.setCaptureSectionsDecoratorAllowed(true);
        whcVar.setOverScrollMode(0);
        addView(whcVar, b1f.c(-1.0f, -1));
        whcVar.setOnScrollListener(new lk1(this, aeVar, (byte) 0));
        y35 y35Var = ok1Var.y.d1;
        if (y35Var != null) {
            y35Var.b(whcVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
