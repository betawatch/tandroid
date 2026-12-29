// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pj8 extends FrameLayout {
    public cg0 a;
    public FrameLayout b;
    public ki2 c;
    public TextView d;
    public oj8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(yle.Q9, yle.R9, yle.P9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(bw6 bw6Var) {
        oj8 oj8Var = this.e;
        cg0 cg0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = bw6Var.c;
        int i = bw6Var.C;
        if (str != null) {
            cg0Var.p(str, null, drawable);
            return;
        }
        if (bw6Var.I == null) {
            cg0Var.setImageDrawable(drawable);
            return;
        }
        cg0Var.s(bw6Var.J, bw6Var.K, true);
        if (bw6Var.d()) {
            oj8Var.setVisibility(4);
            setContentDescription(fj6.M0(2131753915, null));
            StringBuilder m = mob.m(i, "thumb://", ":");
            m.append(bw6Var.I);
            cg0Var.p(m.toString(), null, drawable);
            return;
        }
        if (!bw6Var.b) {
            oj8Var.setVisibility(4);
            setContentDescription(fj6.M0(2131753901, null));
            StringBuilder m2 = mob.m(i, "thumb://", ":");
            m2.append(bw6Var.I);
            cg0Var.p(m2.toString(), null, drawable);
            return;
        }
        oj8Var.setVisibility(0);
        this.d.setText(nm.h0(bw6Var.E, false, false));
        setContentDescription(fj6.M0(2131753886, null) + ", " + fj6.z(bw6Var.E));
        cg0Var.p("vthumb://" + i + ":" + bw6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(fw6 fw6Var) {
        cg0 cg0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = fw6Var.M;
        if (photoSize != null) {
            cg0Var.m(au5.i(photoSize, fw6Var.K), null, drawable, fw6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = fw6Var.L;
        if (photoSize2 != null) {
            cg0Var.m(au5.i(photoSize2, fw6Var.K), "80_80", drawable, fw6Var);
            return;
        }
        String str = fw6Var.c;
        if (str != null) {
            cg0Var.p(str, null, drawable);
            return;
        }
        String str2 = fw6Var.D;
        if (str2 != null && str2.length() > 0) {
            cg0Var.p(fw6Var.D, null, drawable);
        } else if (dc7.k3(fw6Var.J)) {
            cg0Var.m(au5.c(pg4.y(fw6Var.J.thumbs, ex7.q5, false, null, false), fw6Var.J), null, drawable, fw6Var);
        } else {
            cg0Var.setImageDrawable(drawable);
        }
    }
}
