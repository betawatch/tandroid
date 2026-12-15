// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class agb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ ulb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ jn9 d;

    public agb(jn9 jn9Var, TextView textView, ulb ulbVar, TextView textView2) {
        this.d = jn9Var;
        this.a = textView;
        this.b = ulbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        jn9 jn9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(x2f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(x2f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            jn9Var.requestLayout();
        }
        jn9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
