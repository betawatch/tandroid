// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ps7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ os7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ws7 c;

    public ps7(ws7 ws7Var, os7 os7Var, int i) {
        this.c = ws7Var;
        this.a = os7Var;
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
