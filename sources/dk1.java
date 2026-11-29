// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dk1 extends FrameLayout {
    public final scc a;
    public final wqb b;
    public final int c;
    public final int d;
    public final ze e;
    public final /* synthetic */ fk1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk1(fk1 fk1Var, Activity activity, int i, int i2, int i3, ze zeVar, wqb wqbVar) {
        super(activity);
        this.f = fk1Var;
        this.d = i;
        this.c = i2;
        this.b = wqbVar;
        this.e = zeVar;
        scc sccVar = new scc(activity, i2, i3, true, new c(this, (byte) 25), new yc1((Object) this, (byte) 5), null, wqbVar);
        this.a = sccVar;
        setClipChildren(false);
        setClipToPadding(false);
        sccVar.setClipToPadding(false);
        sccVar.u1(hm.L(12.0f), hm.L(16.0f), false);
        sccVar.g3.r = false;
        sccVar.setCaptureSectionsDecoratorAllowed(true);
        sccVar.setOverScrollMode(0);
        addView(sccVar, dve.c(-1.0f, -1));
        sccVar.setOnScrollListener(new ck1(this, zeVar, (byte) 0));
        o05 o05Var = fk1Var.x.d1;
        if (o05Var != null) {
            o05Var.b(sccVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
