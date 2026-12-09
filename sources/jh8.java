// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jh8 extends FrameLayout {
    public lf0 a;
    public FrameLayout b;
    public mi2 c;
    public TextView d;
    public ih8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(nwb.W9, nwb.X9, nwb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(hu6 hu6Var) {
        ih8 ih8Var = this.e;
        lf0 lf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = hu6Var.c;
        int i = hu6Var.C;
        if (str != null) {
            lf0Var.p(str, null, drawable);
            return;
        }
        if (hu6Var.I == null) {
            lf0Var.setImageDrawable(drawable);
            return;
        }
        lf0Var.s(hu6Var.J, hu6Var.K, true);
        if (hu6Var.d()) {
            ih8Var.setVisibility(4);
            setContentDescription(kh6.M0(2131753947, null));
            StringBuilder m = op9.m(i, "thumb://", ":");
            m.append(hu6Var.I);
            lf0Var.p(m.toString(), null, drawable);
            return;
        }
        if (!hu6Var.b) {
            ih8Var.setVisibility(4);
            setContentDescription(kh6.M0(2131753933, null));
            StringBuilder m2 = op9.m(i, "thumb://", ":");
            m2.append(hu6Var.I);
            lf0Var.p(m2.toString(), null, drawable);
            return;
        }
        ih8Var.setVisibility(0);
        this.d.setText(bm.h0(hu6Var.E, false, false));
        setContentDescription(kh6.M0(2131753918, null) + ", " + kh6.z(hu6Var.E));
        lf0Var.p("vthumb://" + i + ":" + hu6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(lu6 lu6Var) {
        lf0 lf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = lu6Var.M;
        if (photoSize != null) {
            lf0Var.n(ws5.i(photoSize, lu6Var.K), null, drawable, lu6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = lu6Var.L;
        if (photoSize2 != null) {
            lf0Var.n(ws5.i(photoSize2, lu6Var.K), "80_80", drawable, lu6Var);
            return;
        }
        String str = lu6Var.c;
        if (str != null) {
            lf0Var.p(str, null, drawable);
            return;
        }
        String str2 = lu6Var.D;
        if (str2 != null && str2.length() > 0) {
            lf0Var.p(lu6Var.D, null, drawable);
        } else if (pa7.X2(lu6Var.J)) {
            lf0Var.n(ws5.c(hf4.x(lu6Var.J.thumbs, dv7.q5, false, null, false), lu6Var.J), null, drawable, lu6Var);
        } else {
            lf0Var.setImageDrawable(drawable);
        }
    }
}
