// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pe8 extends FrameLayout {
    public af0 a;
    public FrameLayout b;
    public di2 c;
    public TextView d;
    public oe8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(xtb.W9, xtb.X9, xtb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(ls6 ls6Var) {
        oe8 oe8Var = this.e;
        af0 af0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = ls6Var.c;
        int i = ls6Var.C;
        if (str != null) {
            af0Var.p(str, null, drawable);
            return;
        }
        if (ls6Var.I == null) {
            af0Var.setImageDrawable(drawable);
            return;
        }
        af0Var.s(ls6Var.J, ls6Var.K, true);
        if (ls6Var.d()) {
            oe8Var.setVisibility(4);
            setContentDescription(pf6.M0(2131753947, null));
            StringBuilder m = dn9.m(i, "thumb://", ":");
            m.append(ls6Var.I);
            af0Var.p(m.toString(), null, drawable);
            return;
        }
        if (!ls6Var.b) {
            oe8Var.setVisibility(4);
            setContentDescription(pf6.M0(2131753933, null));
            StringBuilder m2 = dn9.m(i, "thumb://", ":");
            m2.append(ls6Var.I);
            af0Var.p(m2.toString(), null, drawable);
            return;
        }
        oe8Var.setVisibility(0);
        this.d.setText(ol.h0(ls6Var.E, false, false));
        setContentDescription(pf6.M0(2131753918, null) + ", " + pf6.z(ls6Var.E));
        af0Var.p("vthumb://" + i + ":" + ls6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(ps6 ps6Var) {
        af0 af0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = ps6Var.M;
        if (photoSize != null) {
            af0Var.n(dr5.i(photoSize, ps6Var.K), null, drawable, ps6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = ps6Var.L;
        if (photoSize2 != null) {
            af0Var.n(dr5.i(photoSize2, ps6Var.K), "80_80", drawable, ps6Var);
            return;
        }
        String str = ps6Var.c;
        if (str != null) {
            af0Var.p(str, null, drawable);
            return;
        }
        String str2 = ps6Var.D;
        if (str2 != null && str2.length() > 0) {
            af0Var.p(ps6Var.D, null, drawable);
        } else if (t87.W2(ps6Var.J)) {
            af0Var.n(dr5.c(qe4.x(ps6Var.J.thumbs, es7.q5, false, null, false), ps6Var.J), null, drawable, ps6Var);
        } else {
            af0Var.setImageDrawable(drawable);
        }
    }
}
