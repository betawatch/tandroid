// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ou1 extends FrameLayout {
    public final ave a;
    public nu1 b;
    public mx2 c;
    public boolean d;

    public ou1(Context context, ave aveVar) {
        super(context);
        this.a = aveVar;
    }

    public final void a(int i, boolean z) {
        if (this.c == null) {
            mx2 mx2Var = new mx2(getContext(), this.a);
            this.c = mx2Var;
            mx2Var.setReverse(this.d);
            addView(this.c, f2i.e(-1, 28, 48));
        }
        this.c.a.c(i, z);
    }

    public final void b(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.e(z, z2);
    }

    public final void c(boolean z, boolean z2) {
        nu1 nu1Var = this.b;
        if (nu1Var.d == null) {
            if (!z) {
                return;
            }
            qh2 qh2Var = new qh2(pm.M(18.0f), pm.M(1.7f), -9079435);
            nu1Var.e = qh2Var;
            qh2Var.f = 90.0f;
            ImageView imageView = new ImageView(nu1Var.getContext());
            nu1Var.d = imageView;
            imageView.setBackground(nu1Var.e);
            nu1Var.d.setVisibility(8);
            nu1Var.addView(nu1Var.d, f2i.e(46, 46, 17));
        }
        wn0 wn0Var = nu1Var.a;
        if (!wn0Var.f && wn0Var.e == 0.0f) {
            nu1Var.e.c = -1L;
        }
        wn0Var.a(z, z2);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        b(z, false);
    }
}
