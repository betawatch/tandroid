// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cq7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ bq7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ jq7 c;

    public cq7(jq7 jq7Var, bq7 bq7Var, int i) {
        this.c = jq7Var;
        this.a = bq7Var;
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
