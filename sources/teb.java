// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class teb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ nkb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ nm9 d;

    public teb(nm9 nm9Var, TextView textView, nkb nkbVar, TextView textView2) {
        this.d = nm9Var;
        this.a = textView;
        this.b = nkbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        nm9 nm9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(k1f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(k1f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            nm9Var.requestLayout();
        }
        nm9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
