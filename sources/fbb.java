// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class fbb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ bhb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ mj9 d;

    public fbb(mj9 mj9Var, TextView textView, bhb bhbVar, TextView textView2) {
        this.d = mj9Var;
        this.a = textView;
        this.b = bhbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = gl.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        mj9 mj9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(uxe.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(uxe.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            mj9Var.requestLayout();
        }
        mj9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
