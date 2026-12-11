// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class oeb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ ikb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ fm9 d;

    public oeb(fm9 fm9Var, TextView textView, ikb ikbVar, TextView textView2) {
        this.d = fm9Var;
        this.a = textView;
        this.b = ikbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = am.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        fm9 fm9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(b1f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(b1f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            fm9Var.requestLayout();
        }
        fm9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
