// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jm1 extends FrameLayout {
    public final yuc a;
    public final h8c b;
    public final int c;
    public final int d;
    public final cf e;
    public final /* synthetic */ lm1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm1(lm1 lm1Var, Activity activity, int i, int i2, int i3, cf cfVar, h8c h8cVar) {
        super(activity);
        this.f = lm1Var;
        this.d = i;
        this.c = i2;
        this.b = h8cVar;
        this.e = cfVar;
        yuc yucVar = new yuc(activity, i2, i3, true, new c(this, (byte) 25), new af1((Object) this, (byte) 5), null, h8cVar);
        this.a = yucVar;
        setClipChildren(false);
        setClipToPadding(false);
        yucVar.setClipToPadding(false);
        yucVar.A1(cn.M(12.0f), cn.M(16.0f), false);
        yucVar.j3.r = false;
        yucVar.setCaptureSectionsDecoratorAllowed(true);
        yucVar.setOverScrollMode(0);
        addView(yucVar, mgf.c(-1.0f, -1));
        yucVar.setOnScrollListener(new im1(this, cfVar, (byte) 0));
        ka5 ka5Var = lm1Var.y.g1;
        if (ka5Var != null) {
            ka5Var.b(yucVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
