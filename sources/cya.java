// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cya extends View {
    public final bya a;
    public float b;
    public float c;
    public Drawable d;

    public cya(int i, wue wueVar, Context context) {
        super(context);
        bya byaVar = new bya(i, wueVar, this);
        this.a = byaVar;
        byaVar.y.setCallback(this);
        ws7.i(this);
    }

    public final void a(nxc nxcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        bya byaVar = this.a;
        cn cnVar = byaVar.e;
        a25 a25Var = byaVar.j;
        ImageReceiver imageReceiver = byaVar.d;
        byaVar.N = false;
        byaVar.Q = null;
        byaVar.R = null;
        byaVar.p = false;
        byaVar.k = (twc) l0b.i(nxcVar.attributes, twc.class);
        byaVar.l = (zwc) l0b.i(nxcVar.attributes, zwc.class);
        vwc vwcVar = byaVar.m;
        byaVar.m = (vwc) l0b.i(nxcVar.attributes, vwc.class);
        Paint paint = byaVar.f;
        byaVar.h = null;
        paint.setShader(null);
        zwc zwcVar = byaVar.l;
        if (zwcVar != null) {
            cnVar.i(zwcVar.document, false);
        } else {
            cnVar.g(null, false);
        }
        vwc vwcVar2 = byaVar.m;
        if (vwcVar2 != null && (vwcVar == null || vwcVar.document.id != vwcVar2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            n2b.n1(imageReceiver, byaVar.m.document, ws7.u1);
        }
        boolean z2 = nxcVar.burned;
        byaVar.L = z2;
        if (z2) {
            a25Var.f(ave.u0(ave.k7, byaVar.c));
            byaVar.M = bwe.b;
            a25Var.h(11, rf6.M0(2131749759, null), true);
        } else {
            a25Var.e(byaVar.k, true, false);
            a25Var.h(11, rf6.M0(2131749760, null), true);
        }
        if (byaVar.S) {
            imageReceiver.H();
            cnVar.a();
            byaVar.y.d.H();
        }
        byaVar.O = c50.z(64.0f, (pm.q.y - a.getCurrentActionBarHeight()) - pm.m, (int) (pm.S1() ? pm.S0() * 0.6f : (pm.q.x * 0.62f) - pm.M(34.0f)));
        if (!pm.S1()) {
            byaVar.O = (int) (byaVar.O * 1.2f);
        }
        byaVar.O -= pm.M(8.0f);
        byaVar.m(nxcVar, j, tL_textWithEntities, str);
        la4 la4Var = byaVar.T;
        if (z) {
            int round = Math.round(la4Var.h ? la4Var.g : la4Var.f);
            int i = byaVar.O;
            if (round != i) {
                la4Var.a(i);
            }
        } else {
            la4Var.c(byaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public bya getLayout() {
        return this.a;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.h();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.c();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        bya byaVar = this.a;
        this.b = (getWidth() - ((int) byaVar.T.f)) / 2.0f;
        float M = byaVar.T.f + pm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - pm.M(4.0f);
        RectF rectF = pm.P;
        rectF.set(width, M2, M + width, byaVar.P + M2 + pm.M(8.0f));
        Rect rect = pm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        byaVar.b(canvas);
        byaVar.e(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = (int) this.a.T.f;
        this.b = (size - i3) / 2.0f;
        float paddingTop = getPaddingTop();
        this.c = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + r4.P);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.g(this.b, this.c, motionEvent);
    }

    public void setLayoutBackground(Drawable drawable) {
        this.d = drawable;
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a.y;
    }
}
