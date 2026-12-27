// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ux1 extends FrameLayout {
    public final bqd a;
    public tx1 b;
    public t23 c;
    public boolean d;

    public ux1(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            t23 t23Var = new t23(getContext(), this.a);
            this.c = t23Var;
            t23Var.setReverse(this.d);
            addView(this.c, hyg.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        tx1 tx1Var = this.b;
        if (tx1Var.d == null) {
            if (!z) {
                return;
            }
            km2 km2Var = new km2(an.M(18.0f), an.M(1.7f), -9079435);
            tx1Var.e = km2Var;
            km2Var.f = 90.0f;
            ImageView imageView = new ImageView(tx1Var.getContext());
            tx1Var.d = imageView;
            imageView.setBackground(tx1Var.e);
            tx1Var.d.setVisibility(8);
            tx1Var.addView(tx1Var.d, hyg.e(46, 46, 17));
        }
        bp0 bp0Var = tx1Var.a;
        if (!bp0Var.f && bp0Var.e == 0.0f) {
            tx1Var.e.c = -1L;
        }
        bp0Var.a(z, z2);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
