// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dgb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ bmb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ mn9 d;

    public dgb(mn9 mn9Var, TextView textView, bmb bmbVar, TextView textView2) {
        this.d = mn9Var;
        this.a = textView;
        this.b = bmbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        mn9 mn9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(h3f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(h3f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            mn9Var.requestLayout();
        }
        mn9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
