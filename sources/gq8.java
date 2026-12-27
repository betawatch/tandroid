// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gq8 extends FrameLayout {
    public vg0 a;
    public FrameLayout b;
    public wk2 c;
    public TextView d;
    public fq8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(ord.Q9, ord.R9, ord.P9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(t17 t17Var) {
        fq8 fq8Var = this.e;
        vg0 vg0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = t17Var.c;
        int i = t17Var.C;
        if (str != null) {
            vg0Var.p(str, null, drawable);
            return;
        }
        if (t17Var.I == null) {
            vg0Var.setImageDrawable(drawable);
            return;
        }
        vg0Var.s(t17Var.J, t17Var.K, true);
        if (t17Var.d()) {
            fq8Var.setVisibility(4);
            setContentDescription(qo6.M0(2131753915, null));
            StringBuilder l = ayb.l(i, "thumb://", ":");
            l.append(t17Var.I);
            vg0Var.p(l.toString(), null, drawable);
            return;
        }
        if (!t17Var.b) {
            fq8Var.setVisibility(4);
            setContentDescription(qo6.M0(2131753901, null));
            StringBuilder l2 = ayb.l(i, "thumb://", ":");
            l2.append(t17Var.I);
            vg0Var.p(l2.toString(), null, drawable);
            return;
        }
        fq8Var.setVisibility(0);
        this.d.setText(an.h0(t17Var.E, false, false));
        setContentDescription(qo6.M0(2131753886, null) + ", " + qo6.z(t17Var.E));
        vg0Var.p("vthumb://" + i + ":" + t17Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(x17 x17Var) {
        vg0 vg0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = x17Var.M;
        if (photoSize != null) {
            vg0Var.m(oz5.i(photoSize, x17Var.K), null, drawable, x17Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = x17Var.L;
        if (photoSize2 != null) {
            vg0Var.m(oz5.i(photoSize2, x17Var.K), "80_80", drawable, x17Var);
            return;
        }
        String str = x17Var.c;
        if (str != null) {
            vg0Var.p(str, null, drawable);
            return;
        }
        String str2 = x17Var.D;
        if (str2 != null && str2.length() > 0) {
            vg0Var.p(x17Var.D, null, drawable);
        } else if (vh7.i3(x17Var.J)) {
            vg0Var.m(oz5.c(hk4.y(x17Var.J.thumbs, e38.q5, false, null, false), x17Var.J), null, drawable, x17Var);
        } else {
            vg0Var.setImageDrawable(drawable);
        }
    }
}
