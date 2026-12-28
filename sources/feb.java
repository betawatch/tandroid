// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class feb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ ekb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ tm9 d;

    public feb(tm9 tm9Var, TextView textView, ekb ekbVar, TextView textView2) {
        this.d = tm9Var;
        this.a = textView;
        this.b = ekbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = nm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        tm9 tm9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(nqh.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(nqh.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            tm9Var.requestLayout();
        }
        tm9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
