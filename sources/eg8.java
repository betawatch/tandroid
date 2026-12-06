// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class eg8 extends FrameLayout {
    public gf0 a;
    public FrameLayout b;
    public ii2 c;
    public TextView d;
    public dg8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(svb.W9, svb.X9, svb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(ct6 ct6Var) {
        dg8 dg8Var = this.e;
        gf0 gf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = ct6Var.c;
        int i = ct6Var.C;
        if (str != null) {
            gf0Var.p(str, null, drawable);
            return;
        }
        if (ct6Var.I == null) {
            gf0Var.setImageDrawable(drawable);
            return;
        }
        gf0Var.s(ct6Var.J, ct6Var.K, true);
        if (ct6Var.d()) {
            dg8Var.setVisibility(4);
            setContentDescription(fg6.M0(2131753947, null));
            StringBuilder m = to9.m(i, "thumb://", ":");
            m.append(ct6Var.I);
            gf0Var.p(m.toString(), null, drawable);
            return;
        }
        if (!ct6Var.b) {
            dg8Var.setVisibility(4);
            setContentDescription(fg6.M0(2131753933, null));
            StringBuilder m2 = to9.m(i, "thumb://", ":");
            m2.append(ct6Var.I);
            gf0Var.p(m2.toString(), null, drawable);
            return;
        }
        dg8Var.setVisibility(0);
        this.d.setText(ul.h0(ct6Var.E, false, false));
        setContentDescription(fg6.M0(2131753918, null) + ", " + fg6.z(ct6Var.E));
        gf0Var.p("vthumb://" + i + ":" + ct6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(gt6 gt6Var) {
        gf0 gf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = gt6Var.M;
        if (photoSize != null) {
            gf0Var.n(sr5.i(photoSize, gt6Var.K), null, drawable, gt6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = gt6Var.L;
        if (photoSize2 != null) {
            gf0Var.n(sr5.i(photoSize2, gt6Var.K), "80_80", drawable, gt6Var);
            return;
        }
        String str = gt6Var.c;
        if (str != null) {
            gf0Var.p(str, null, drawable);
            return;
        }
        String str2 = gt6Var.D;
        if (str2 != null && str2.length() > 0) {
            gf0Var.p(gt6Var.D, null, drawable);
        } else if (k97.X2(gt6Var.J)) {
            gf0Var.n(sr5.c(df4.x(gt6Var.J.thumbs, yt7.q5, false, null, false), gt6Var.J), null, drawable, gt6Var);
        } else {
            gf0Var.setImageDrawable(drawable);
        }
    }
}
