// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class be5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ de5 b;

    public be5(de5 de5Var, FrameLayout frameLayout) {
        this.b = de5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        de5 de5Var = this.b;
        gi1 gi1Var = de5Var.D0;
        if (gi1Var == null) {
            gi1Var = (gi1) de5Var.K0(de5Var.d0);
            de5Var.D0 = gi1Var;
        }
        gi1Var.f.setOnClickListener(new gz4(this, (byte) 9));
    }
}
