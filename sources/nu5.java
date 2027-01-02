// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nu5 extends mse {
    public final /* synthetic */ ou5 H;
    public final zq3 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu5(ou5 ou5Var, Context context) {
        super(context);
        this.H = ou5Var;
        this.x = new zq3(this, (byte) 23);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zq3 zq3Var = this.x;
        pm.r(zq3Var);
        if (this.y) {
            pm.i3(zq3Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.r(this.x);
    }
}
