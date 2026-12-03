// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pe8 extends FrameLayout {
    public bf0 a;
    public FrameLayout b;
    public ei2 c;
    public TextView d;
    public oe8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(wtb.W9, wtb.X9, wtb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(ms6 ms6Var) {
        oe8 oe8Var = this.e;
        bf0 bf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = ms6Var.c;
        int i = ms6Var.C;
        if (str != null) {
            bf0Var.p(str, null, drawable);
            return;
        }
        if (ms6Var.I == null) {
            bf0Var.setImageDrawable(drawable);
            return;
        }
        bf0Var.s(ms6Var.J, ms6Var.K, true);
        if (ms6Var.d()) {
            oe8Var.setVisibility(4);
            setContentDescription(qf6.M0(2131753947, null));
            StringBuilder l = ep9.l(i, "thumb://", ":");
            l.append(ms6Var.I);
            bf0Var.p(l.toString(), null, drawable);
            return;
        }
        if (!ms6Var.b) {
            oe8Var.setVisibility(4);
            setContentDescription(qf6.M0(2131753933, null));
            StringBuilder l2 = ep9.l(i, "thumb://", ":");
            l2.append(ms6Var.I);
            bf0Var.p(l2.toString(), null, drawable);
            return;
        }
        oe8Var.setVisibility(0);
        this.d.setText(pl.h0(ms6Var.E, false, false));
        setContentDescription(qf6.M0(2131753918, null) + ", " + qf6.z(ms6Var.E));
        bf0Var.p("vthumb://" + i + ":" + ms6Var.I, null, drawable);
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(qs6 qs6Var) {
        bf0 bf0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = qs6Var.M;
        if (photoSize != null) {
            bf0Var.n(er5.i(photoSize, qs6Var.K), null, drawable, qs6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = qs6Var.L;
        if (photoSize2 != null) {
            bf0Var.n(er5.i(photoSize2, qs6Var.K), "80_80", drawable, qs6Var);
            return;
        }
        String str = qs6Var.c;
        if (str != null) {
            bf0Var.p(str, null, drawable);
            return;
        }
        String str2 = qs6Var.D;
        if (str2 != null && str2.length() > 0) {
            bf0Var.p(qs6Var.D, null, drawable);
        } else if (u87.X2(qs6Var.J)) {
            bf0Var.n(er5.c(qe4.x(qs6Var.J.thumbs, es7.q5, false, null, false), qs6Var.J), null, drawable, qs6Var);
        } else {
            bf0Var.setImageDrawable(drawable);
        }
    }
}
