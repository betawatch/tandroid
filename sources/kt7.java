// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kt7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ jt7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rt7 c;

    public kt7(rt7 rt7Var, jt7 jt7Var, int i) {
        this.c = rt7Var;
        this.a = jt7Var;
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
