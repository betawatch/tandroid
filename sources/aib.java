// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class aib implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ eob b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ lp9 d;

    public aib(lp9 lp9Var, TextView textView, eob eobVar, TextView textView2) {
        this.d = lp9Var;
        this.a = textView;
        this.b = eobVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        lp9 lp9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(n6f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(n6f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            lp9Var.requestLayout();
        }
        lp9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
