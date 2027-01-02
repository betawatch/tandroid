// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uj1 extends FrameLayout {
    public final ogf a;
    public final ave b;
    public final int c;
    public final int d;
    public final ze e;
    public final /* synthetic */ wj1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj1(wj1 wj1Var, Activity activity, int i, int i2, int i3, ze zeVar, ave aveVar) {
        super(activity);
        this.f = wj1Var;
        this.d = i;
        this.c = i2;
        this.b = aveVar;
        this.e = zeVar;
        ogf ogfVar = new ogf(activity, i2, i3, true, new d(this, (byte) 25), new rc1((Object) this, (byte) 5), null, aveVar);
        this.a = ogfVar;
        setClipChildren(false);
        setClipToPadding(false);
        ogfVar.setClipToPadding(false);
        ogfVar.A1(pm.M(12.0f), pm.M(16.0f), false);
        ogfVar.j3.r = false;
        ogfVar.setCaptureSectionsDecoratorAllowed(true);
        ogfVar.setOverScrollMode(0);
        addView(ogfVar, f2i.c(-1.0f, -1));
        ogfVar.setOnScrollListener(new tj1(this, zeVar, (byte) 0));
        n15 n15Var = wj1Var.y.g1;
        if (n15Var != null) {
            n15Var.b(ogfVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
