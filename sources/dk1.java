// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dk1 extends FrameLayout {
    public final fhc a;
    public final hvb b;
    public final int c;
    public final int d;
    public final he e;
    public final /* synthetic */ fk1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk1(fk1 fk1Var, Activity activity, int i, int i2, int i3, he heVar, hvb hvbVar) {
        super(activity);
        this.f = fk1Var;
        this.d = i;
        this.c = i2;
        this.b = hvbVar;
        this.e = heVar;
        fhc fhcVar = new fhc(activity, i2, i3, true, new c(this, (byte) 25), new se1((Object) this, (byte) 3), null, hvbVar);
        this.a = fhcVar;
        setClipChildren(false);
        setClipToPadding(false);
        fhcVar.setClipToPadding(false);
        fhcVar.y1(pl.M(12.0f), pl.M(16.0f), false);
        fhcVar.g3.r = false;
        fhcVar.setCaptureSectionsDecoratorAllowed(true);
        fhcVar.setOverScrollMode(0);
        addView(fhcVar, j0f.c(-1.0f, -1));
        fhcVar.setOnScrollListener(new ck1(this, heVar, (byte) 0));
        n25 n25Var = fk1Var.x.d1;
        if (n25Var != null) {
            n25Var.b(fhcVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
