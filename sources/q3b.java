// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q3b implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ k9b b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ ef9 d;

    public q3b(ef9 ef9Var, TextView textView, k9b k9bVar, TextView textView2) {
        this.d = ef9Var;
        this.a = textView;
        this.b = k9bVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = pm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        ef9 ef9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(f2i.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(f2i.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            ef9Var.requestLayout();
        }
        ef9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
