// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class egb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ emb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ nn9 d;

    public egb(nn9 nn9Var, TextView textView, emb embVar, TextView textView2) {
        this.d = nn9Var;
        this.a = textView;
        this.b = embVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        nn9 nn9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(j3f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(j3f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            nn9Var.requestLayout();
        }
        nn9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
