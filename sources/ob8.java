// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ob8 extends FrameLayout {
    public de0 a;
    public FrameLayout b;
    public xg2 c;
    public TextView d;
    public nb8 e;
    public int f;
    public int h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.b(pqb.W9, pqb.X9, pqb.V9);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.f + this.h, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.f, TLObject.FLAG_30));
    }

    public void setImage(rp6 rp6Var) {
        nb8 nb8Var = this.e;
        de0 de0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        String str = rp6Var.c;
        int i = rp6Var.C;
        String str2 = rp6Var.I;
        if (str != null) {
            de0Var.p(str, null, drawable);
            return;
        }
        if (str2 == null) {
            de0Var.setImageDrawable(drawable);
            return;
        }
        de0Var.s(rp6Var.J, rp6Var.K, true);
        if (rp6Var.d()) {
            nb8Var.setVisibility(4);
            setContentDescription(sc6.M0(2131753947, null));
            de0Var.p(a2f.d("thumb://", i, ":", str2), null, drawable);
        } else {
            if (!rp6Var.b) {
                nb8Var.setVisibility(4);
                setContentDescription(sc6.M0(2131753933, null));
                de0Var.p(a2f.d("thumb://", i, ":", str2), null, drawable);
                return;
            }
            nb8Var.setVisibility(0);
            this.d.setText(gl.h0(rp6Var.E, false, false));
            setContentDescription(sc6.M0(2131753918, null) + ", " + sc6.z(rp6Var.E));
            StringBuilder sb = new StringBuilder("vthumb://");
            sb.append(i);
            de0Var.p(b00.k(sb, ":", str2), null, drawable);
        }
    }

    public void setNum(int i) {
        this.c.setNum(i);
    }

    public void setImage(vp6 vp6Var) {
        de0 de0Var = this.a;
        Drawable drawable = getResources().getDrawable(R.drawable.nophotos);
        TLRPC.PhotoSize photoSize = vp6Var.M;
        if (photoSize != null) {
            de0Var.n(io5.i(photoSize, vp6Var.K), null, drawable, vp6Var);
            return;
        }
        TLRPC.PhotoSize photoSize2 = vp6Var.L;
        if (photoSize2 != null) {
            de0Var.n(io5.i(photoSize2, vp6Var.K), "80_80", drawable, vp6Var);
            return;
        }
        String str = vp6Var.c;
        if (str != null) {
            de0Var.p(str, null, drawable);
            return;
        }
        String str2 = vp6Var.D;
        if (str2 != null && str2.length() > 0) {
            de0Var.p(vp6Var.D, null, drawable);
        } else if (y57.W2(vp6Var.J)) {
            de0Var.n(io5.c(tc4.x(vp6Var.J.thumbs, ep7.q5, false, null, false), vp6Var.J), null, drawable, vp6Var);
        } else {
            de0Var.setImageDrawable(drawable);
        }
    }
}
