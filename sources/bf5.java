// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
