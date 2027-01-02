// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class su1 extends FrameLayout {
    public final bh1 a;
    public final hm5 b;
    public View c;
    public int d;
    public boolean e;

    public su1(Context context, hm5 hm5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = hm5Var;
        bh1 bh1Var = new bh1(this, bundle);
        this.a = bh1Var;
        bh1Var.yb = true;
    }

    public void a() {
        int i;
        bh1 bh1Var = this.a;
        if (bh1Var.onFragmentCreate()) {
            this.c = bh1Var.fragmentView;
            bh1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = bh1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    bh1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            cr1 cr1Var = bh1Var.E0;
            if (cr1Var != null && (i = this.d) != 0) {
                cr1Var.setPadding(0, i, 0, 0);
            }
            bh1Var.Ra();
            addView(this.c, f2i.c(-1.0f, -1));
            if (this.e) {
                bh1Var.onResume();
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
