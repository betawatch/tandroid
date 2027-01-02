// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bc8 extends FrameLayout {
    public vf0 a;
    public FrameLayout b;
    public cg2 c;
    public TextView d;
    public ac8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(eve.Q9, eve.R9, eve.P9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(vp6 vp6Var) {
        ac8 ac8Var = this.e;
        vf0 vf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = vp6Var.c;
        int i = vp6Var.C;
        if (str != null) {
            vf0Var.p(str, null, drawable);
            return;
        }
        if (vp6Var.I == null) {
            vf0Var.setImageDrawable(drawable);
            return;
        }
        vf0Var.s(vp6Var.J, vp6Var.K, true);
        if (vp6Var.d()) {
            ac8Var.setVisibility(4);
            setContentDescription(md6.M0(2131753915, null));
            StringBuilder m = dja.m(i, "thumb://", ":");
            m.append(vp6Var.I);
            vf0Var.p(m.toString(), null, drawable);
            return;
        }
        if (!vp6Var.b) {
            ac8Var.setVisibility(4);
            setContentDescription(md6.M0(2131753901, null));
            StringBuilder m2 = dja.m(i, "thumb://", ":");
            m2.append(vp6Var.I);
            vf0Var.p(m2.toString(), null, drawable);
            return;
        }
        ac8Var.setVisibility(0);
        this.d.setText(pm.h0(vp6Var.E, false, false));
        setContentDescription(md6.M0(2131753886, null) + ", " + md6.z(vp6Var.E));
        vf0Var.p("vthumb://" + i + ":" + vp6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(zp6 zp6Var) {
        vf0 vf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        qnc qncVar = zp6Var.M;
        if (qncVar != null) {
            vf0Var.m(vo5.h(qncVar, zp6Var.K), null, drawable, zp6Var);
            return;
        }
        qnc qncVar2 = zp6Var.L;
        if (qncVar2 != null) {
            vf0Var.m(vo5.h(qncVar2, zp6Var.K), "80_80", drawable, zp6Var);
            return;
        }
        String str = zp6Var.c;
        if (str != null) {
            vf0Var.p(str, null, drawable);
            return;
        }
        String str2 = zp6Var.D;
        if (str2 != null && str2.length() > 0) {
            vf0Var.p(zp6Var.D, null, drawable);
        } else if (n57.k3(zp6Var.J)) {
            vf0Var.m(vo5.c(sc4.y(zp6Var.J.thumbs, jq7.q5, false, null, false), zp6Var.J), null, drawable, zp6Var);
        } else {
            vf0Var.setImageDrawable(drawable);
        }
    }
}
