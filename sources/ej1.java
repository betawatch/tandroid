// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ej1 extends FrameLayout {
    public final odc a;
    public final trb b;
    public final int c;
    public final int d;
    public final zd e;
    public final /* synthetic */ gj1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej1(gj1 gj1Var, Activity activity, int i, int i2, int i3, zd zdVar, trb trbVar) {
        super(activity);
        this.f = gj1Var;
        this.d = i;
        this.c = i2;
        this.b = trbVar;
        this.e = zdVar;
        odc odcVar = new odc(activity, i2, i3, true, new c(this, (byte) 25), new ce1((Object) this, (byte) 2), null, trbVar);
        this.a = odcVar;
        setClipChildren(false);
        setClipToPadding(false);
        odcVar.setClipToPadding(false);
        odcVar.v1(hl.M(12.0f), hl.M(16.0f), false);
        odcVar.g3.r = false;
        odcVar.setCaptureSectionsDecoratorAllowed(true);
        odcVar.setOverScrollMode(0);
        addView(odcVar, rwe.c(-1.0f, -1));
        odcVar.setOnScrollListener(new dj1(this, zdVar, (byte) 0));
        n05 n05Var = gj1Var.x.d1;
        if (n05Var != null) {
            n05Var.b(odcVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
