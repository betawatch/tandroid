// default package

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class gbb implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ TextView a;
    public final /* synthetic */ chb b;
    public final /* synthetic */ TextView c;
    public final /* synthetic */ mj9 d;

    public gbb(mj9 mj9Var, TextView textView, chb chbVar, TextView textView2) {
        this.d = mj9Var;
        this.a = textView;
        this.b = chbVar;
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
            textView.setLayoutParams(vxe.k(0.0f, 13.0f, 0.0f, 0.0f, -2, -2));
            this.c.setLayoutParams(vxe.k(68.0f, 8.0f, 68.0f, 13.0f, -2, -2));
            mj9Var.requestLayout();
        }
        mj9Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
