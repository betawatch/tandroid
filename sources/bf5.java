// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class bf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ df5 b;

    public bf5(df5 df5Var, FrameLayout frameLayout) {
        this.b = df5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        df5 df5Var = this.b;
        di1 di1Var = df5Var.A0;
        if (di1Var == null) {
            di1Var = (di1) df5Var.C0(df5Var.a0);
            df5Var.A0 = di1Var;
        }
        di1Var.f.setOnClickListener(new sd5(this, (byte) 4));
    }
}
