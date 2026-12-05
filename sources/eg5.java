// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class eg5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ gg5 b;

    public eg5(gg5 gg5Var, FrameLayout frameLayout) {
        this.b = gg5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        gg5 gg5Var = this.b;
        qi1 qi1Var = gg5Var.A0;
        if (qi1Var == null) {
            qi1Var = (qi1) gg5Var.C0(gg5Var.a0);
            gg5Var.A0 = qi1Var;
        }
        qi1Var.f.setOnClickListener(new ve5(this, (byte) 4));
    }
}
