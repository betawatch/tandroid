// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class jw1 extends FrameLayout {
    public final iw1 a;
    public final qo5 b;
    public View c;
    public int d;
    public boolean e;

    public jw1(Context context, qo5 qo5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = qo5Var;
        iw1 iw1Var = new iw1(this, bundle);
        this.a = iw1Var;
        iw1Var.ob = true;
    }

    public void a() {
        int i;
        iw1 iw1Var = this.a;
        if (iw1Var.onFragmentCreate()) {
            this.c = iw1Var.fragmentView;
            iw1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = iw1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    iw1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            wr1 wr1Var = iw1Var.A0;
            if (wr1Var != null && (i = this.d) != 0) {
                wr1Var.setPadding(0, i, 0, 0);
            }
            iw1Var.Ga();
            addView(this.c, sye.c(-1.0f, -1));
            if (this.e) {
                iw1Var.onResume();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setTopPadding(int i) {
        this.d = i;
    }

    public void b(boolean z) {
    }
}
