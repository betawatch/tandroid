// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ggb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ gmb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ pn9 d;

    public ggb(pn9 pn9Var, TextView textView, gmb gmbVar, TextView textView2) {
        this.d = pn9Var;
        this.a = textView;
        this.b = gmbVar;
        this.c = textView2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        TextView textView = this.a;
        textView.getLocationOnScreen(iArr);
        int M = bm.M(24.0f) + iArr[1];
        int measuredHeight = this.b.getMeasuredHeight();
        pn9 pn9Var = this.d;
        if (M > measuredHeight) {
            textView.setLayoutParams(l3f.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(l3f.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            pn9Var.requestLayout();
        }
        pn9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
