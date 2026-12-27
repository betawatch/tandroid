// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ppb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ svb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ zv9 d;

    public ppb(zv9 zv9Var, TextView textView, svb svbVar, TextView textView2) {
        this.d = zv9Var;
        this.a = textView;
        this.b = svbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = an.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        zv9 zv9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(tzg.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(tzg.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            zv9Var.requestLayout();
        }
        zv9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
