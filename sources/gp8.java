// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gp8 extends FrameLayout {
    public vg0 a;
    public FrameLayout b;
    public vk2 c;
    public TextView d;
    public fp8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(fqd.Q9, fqd.R9, fqd.P9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(f17 f17Var) {
        fp8 fp8Var = this.e;
        vg0 vg0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = f17Var.c;
        int i = f17Var.C;
        if (str != null) {
            vg0Var.p(str, null, drawable);
            return;
        }
        if (f17Var.I == null) {
            vg0Var.setImageDrawable(drawable);
            return;
        }
        vg0Var.s(f17Var.J, f17Var.K, true);
        if (f17Var.d()) {
            fp8Var.setVisibility(4);
            setContentDescription(oo6.M0(2131753915, null));
            StringBuilder l = uwb.l(i, "thumb://", ":");
            l.append(f17Var.I);
            vg0Var.p(l.toString(), null, drawable);
            return;
        }
        if (!f17Var.b) {
            fp8Var.setVisibility(4);
            setContentDescription(oo6.M0(2131753901, null));
            StringBuilder l2 = uwb.l(i, "thumb://", ":");
            l2.append(f17Var.I);
            vg0Var.p(l2.toString(), null, drawable);
            return;
        }
        fp8Var.setVisibility(0);
        this.d.setText(an.h0(f17Var.E, false, false));
        setContentDescription(oo6.M0(2131753886, null) + ", " + oo6.z(f17Var.E));
        vg0Var.p("vthumb://" + i + ":" + f17Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(j17 j17Var) {
        vg0 vg0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = j17Var.M;
        if (photoSize != null) {
            vg0Var.m(mz5.i(photoSize, j17Var.K), null, drawable, j17Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = j17Var.L;
        if (photoSize2 != null) {
            vg0Var.m(mz5.i(photoSize2, j17Var.K), "80_80", drawable, j17Var);
            return;
        }
        String str = j17Var.c;
        if (str != null) {
            vg0Var.p(str, null, drawable);
            return;
        }
        String str2 = j17Var.D;
        if (str2 != null && str2.length() > 0) {
            vg0Var.p(j17Var.D, null, drawable);
        } else if (hh7.i3(j17Var.J)) {
            vg0Var.m(mz5.c(gk4.y(j17Var.J.thumbs, q28.q5, false, null, false), j17Var.J), null, drawable, j17Var);
        } else {
            vg0Var.setImageDrawable(drawable);
        }
    }
}
