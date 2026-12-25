// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hm1 extends FrameLayout {
    public final ptc a;
    public final z6c b;
    public final int c;
    public final int d;
    public final cf e;
    public final /* synthetic */ jm1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm1(jm1 jm1Var, Activity activity, int i, int i2, int i3, cf cfVar, z6c z6cVar) {
        super(activity);
        this.f = jm1Var;
        this.d = i;
        this.c = i2;
        this.b = z6cVar;
        this.e = cfVar;
        ptc ptcVar = new ptc(activity, i2, i3, true, new c(this, (byte) 25), new ye1((Object) this, (byte) 5), null, z6cVar);
        this.a = ptcVar;
        setClipChildren(false);
        setClipToPadding(false);
        ptcVar.setClipToPadding(false);
        ptcVar.A1(cn.M(12.0f), cn.M(16.0f), false);
        ptcVar.j3.r = false;
        ptcVar.setCaptureSectionsDecoratorAllowed(true);
        ptcVar.setOverScrollMode(0);
        addView(ptcVar, eff.c(-1.0f, -1));
        ptcVar.setOnScrollListener(new gm1(this, cfVar, (byte) 0));
        ia5 ia5Var = jm1Var.y.g1;
        if (ia5Var != null) {
            ia5Var.b(ptcVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
