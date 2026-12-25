// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o28 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ n28 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ v28 c;

    public o28(v28 v28Var, n28 n28Var, int i) {
        this.c = v28Var;
        this.a = n28Var;
        this.b = i;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.c.a(this.a, this.b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.c.n(this.a, this.b);
    }
}
