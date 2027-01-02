// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ai6 implements View.OnAttachStateChangeListener {
    public boolean b;
    public final /* synthetic */ bi6 d;
    public long a = System.currentTimeMillis();
    public final zh6 c = new zh6(this, (byte) 0);

    public ai6(bi6 bi6Var) {
        this.d = bi6Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.b = true;
        view.post(this.c);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.b = false;
        view.removeCallbacks(this.c);
    }
}
