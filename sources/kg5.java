// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kg5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ mg5 b;

    public kg5(mg5 mg5Var, FrameLayout frameLayout) {
        this.b = mg5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        mg5 mg5Var = this.b;
        wi1 wi1Var = mg5Var.A0;
        if (wi1Var == null) {
            wi1Var = (wi1) mg5Var.C0(mg5Var.a0);
            mg5Var.A0 = wi1Var;
        }
        wi1Var.f.setOnClickListener(new bf5(this, (byte) 4));
    }
}
