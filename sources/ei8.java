// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ei8 extends FrameLayout {
    public mf0 a;
    public FrameLayout b;
    public yi2 c;
    public TextView d;
    public di8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(cyb.Q9, cyb.R9, cyb.P9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(tu6 tu6Var) {
        di8 di8Var = this.e;
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = tu6Var.c;
        int i = tu6Var.C;
        if (str != null) {
            mf0Var.p(str, null, drawable);
            return;
        }
        if (tu6Var.I == null) {
            mf0Var.setImageDrawable(drawable);
            return;
        }
        mf0Var.s(tu6Var.J, tu6Var.K, true);
        if (tu6Var.d()) {
            di8Var.setVisibility(4);
            setContentDescription(hi6.M0(2131753947, null));
            StringBuilder l = ps9.l(i, "thumb://", ":");
            l.append(tu6Var.I);
            mf0Var.p(l.toString(), null, drawable);
            return;
        }
        if (!tu6Var.b) {
            di8Var.setVisibility(4);
            setContentDescription(hi6.M0(2131753933, null));
            StringBuilder l2 = ps9.l(i, "thumb://", ":");
            l2.append(tu6Var.I);
            mf0Var.p(l2.toString(), null, drawable);
            return;
        }
        di8Var.setVisibility(0);
        this.d.setText(bm.h0(tu6Var.E, false, false));
        setContentDescription(hi6.M0(2131753918, null) + ", " + hi6.z(tu6Var.E));
        mf0Var.p("vthumb://" + i + ":" + tu6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(xu6 xu6Var) {
        mf0 mf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = xu6Var.M;
        if (photoSize != null) {
            mf0Var.n(st5.i(photoSize, xu6Var.K), null, drawable, xu6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = xu6Var.L;
        if (photoSize2 != null) {
            mf0Var.n(st5.i(photoSize2, xu6Var.K), "80_80", drawable, xu6Var);
            return;
        }
        String str = xu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, drawable);
            return;
        }
        String str2 = xu6Var.D;
        if (str2 != null && str2.length() > 0) {
            mf0Var.p(xu6Var.D, null, drawable);
        } else if (ab7.Y2(xu6Var.J)) {
            mf0Var.n(st5.c(wf4.x(xu6Var.J.thumbs, rv7.q5, false, null, false), xu6Var.J), null, drawable, xu6Var);
        } else {
            mf0Var.setImageDrawable(drawable);
        }
    }
}
