// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cm1 extends FrameLayout {
    public final qce a;
    public final bqd b;
    public final int c;
    public final int d;
    public final bf e;
    public final /* synthetic */ em1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm1(em1 em1Var, Activity activity, int i, int i2, int i3, bf bfVar, bqd bqdVar) {
        super(activity);
        this.f = em1Var;
        this.d = i;
        this.c = i2;
        this.b = bqdVar;
        this.e = bfVar;
        qce qceVar = new qce(activity, i2, i3, true, new d(this, (byte) 25), new te1((Object) this, (byte) 5), null, bqdVar);
        this.a = qceVar;
        setClipChildren(false);
        setClipToPadding(false);
        qceVar.setClipToPadding(false);
        qceVar.A1(an.M(12.0f), an.M(16.0f), false);
        qceVar.j3.r = false;
        qceVar.setCaptureSectionsDecoratorAllowed(true);
        qceVar.setOverScrollMode(0);
        addView(qceVar, hyg.c(-1.0f, -1));
        qceVar.setOnScrollListener(new bm1(this, bfVar, (byte) 0));
        da5 da5Var = em1Var.y.g1;
        if (da5Var != null) {
            da5Var.b(qceVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.j3.O(false);
    }
}
