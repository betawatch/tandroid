// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pk1 extends FrameLayout {
    public final yjc a;
    public final ayb b;
    public final int c;
    public final int d;
    public final be e;
    public final /* synthetic */ rk1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk1(rk1 rk1Var, Activity activity, int i, int i2, int i3, be beVar, ayb aybVar) {
        super(activity);
        this.f = rk1Var;
        this.d = i;
        this.c = i2;
        this.b = aybVar;
        this.e = beVar;
        yjc yjcVar = new yjc(activity, i2, i3, true, new c(this, (byte) 25), new ff1((Object) this, (byte) 3), null, aybVar);
        this.a = yjcVar;
        setClipChildren(false);
        setClipToPadding(false);
        yjcVar.setClipToPadding(false);
        yjcVar.z1(bm.M(12.0f), bm.M(16.0f), false);
        yjcVar.h3.r = false;
        yjcVar.setCaptureSectionsDecoratorAllowed(true);
        yjcVar.setOverScrollMode(0);
        addView(yjcVar, j3f.c(-1.0f, -1));
        yjcVar.setOnScrollListener(new ok1(this, beVar, (byte) 0));
        m45 m45Var = rk1Var.y.d1;
        if (m45Var != null) {
            m45Var.b(yjcVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h3.O(false);
    }
}
