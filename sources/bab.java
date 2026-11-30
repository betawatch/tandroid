// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class bab implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ xfb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ ii9 d;

    public bab(ii9 ii9Var, TextView textView, xfb xfbVar, TextView textView2) {
        this.d = ii9Var;
        this.a = textView;
        this.b = xfbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = hl.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        ii9 ii9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(rwe.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(rwe.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            ii9Var.requestLayout();
        }
        ii9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
