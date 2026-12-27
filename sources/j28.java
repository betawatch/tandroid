// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j28 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ i28 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ q28 c;

    public j28(q28 q28Var, i28 i28Var, int i) {
        this.c = q28Var;
        this.a = i28Var;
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
