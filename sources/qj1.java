// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qj1 extends FrameLayout {
    public final vec a;
    public final atb b;
    public final int c;
    public final int d;
    public final yd e;
    public final /* synthetic */ sj1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj1(sj1 sj1Var, Activity activity, int i, int i2, int i3, yd ydVar, atb atbVar) {
        super(activity);
        this.f = sj1Var;
        this.d = i;
        this.c = i2;
        this.b = atbVar;
        this.e = ydVar;
        vec vecVar = new vec(activity, i2, i3, true, new c(this, (byte) 25), new fe1((Object) this, (byte) 3), null, atbVar);
        this.a = vecVar;
        setClipChildren(false);
        setClipToPadding(false);
        vecVar.setClipToPadding(false);
        vecVar.y1(gl.M(12.0f), gl.M(16.0f), false);
        vecVar.g3.r = false;
        vecVar.setCaptureSectionsDecoratorAllowed(true);
        vecVar.setOverScrollMode(0);
        addView(vecVar, vxe.c(-1.0f, -1));
        vecVar.setOnScrollListener(new pj1(this, ydVar, (byte) 0));
        j15 j15Var = sj1Var.x.d1;
        if (j15Var != null) {
            j15Var.b(vecVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.g3.O(false);
    }
}
