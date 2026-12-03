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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s0b extends View {
    public final r0b a;
    public final rtb b;
    public float c;
    public float d;
    public Drawable e;

    public s0b(int i, rtb rtbVar, Context context) {
        super(context);
        this.b = rtbVar;
        r0b r0bVar = new r0b(i, rtbVar, this);
        this.a = r0bVar;
        r0bVar.y.setCallback(this);
        ds7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        r0b r0bVar = this.a;
        bm bmVar = r0bVar.e;
        d15 d15Var = r0bVar.j;
        ImageReceiver imageReceiver = r0bVar.d;
        r0bVar.N = false;
        r0bVar.Q = null;
        r0bVar.R = null;
        r0bVar.p = false;
        r0bVar.k = (TL_stars.starGiftAttributeBackdrop) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        r0bVar.l = (TL_stars.starGiftAttributePattern) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = r0bVar.m;
        r0bVar.m = (TL_stars.starGiftAttributeModel) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = r0bVar.f;
        r0bVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = r0bVar.l;
        if (stargiftattributepattern != null) {
            bmVar.i(stargiftattributepattern.document, false);
        } else {
            bmVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = r0bVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            e5b.e1(imageReceiver, r0bVar.m.document, ds7.u1);
        }
        boolean z2 = tL_starGiftUnique.burned;
        r0bVar.L = z2;
        if (z2) {
            d15Var.f(wtb.v0(wtb.q7, r0bVar.c));
            r0bVar.M = uub.b;
            d15Var.h(11, of6.M0(2131749831, null), true);
        } else {
            d15Var.e(r0bVar.k, true, false);
            d15Var.h(11, of6.M0(2131749832, null), true);
        }
        if (r0bVar.S) {
            imageReceiver.I();
            bmVar.a();
            r0bVar.y.d.I();
        }
        r0bVar.O = z00.y(64.0f, (ol.q.y - a.getCurrentActionBarHeight()) - ol.m, (int) (ol.P1() ? ol.Q0() * 0.6f : (ol.q.x * 0.62f) - ol.M(34.0f)));
        if (!ol.P1()) {
            r0bVar.O = (int) (r0bVar.O * 1.2f);
        }
        r0bVar.O -= ol.M(8.0f);
        r0bVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        ta4 ta4Var = r0bVar.T;
        if (z) {
            int round = Math.round(ta4Var.h ? ta4Var.g : ta4Var.f);
            int i = r0bVar.O;
            if (round != i) {
                ta4Var.a(i);
            }
        } else {
            ta4Var.c(r0bVar.O);
        }
        requestLayout();
        invalidate();
    }

    public r0b getLayout() {
        return this.a;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r0b r0bVar = this.a;
        r0bVar.S = false;
        r0bVar.d.K();
        r0bVar.e.b();
        qz4 qz4Var = r0bVar.y;
        qz4Var.d.K();
        om.release((View) null, qz4Var.q);
        qz4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int height = getParent() instanceof View ? ((View) getParent()).getHeight() : 0;
        rtb rtbVar = this.b;
        if (rtbVar != null) {
            rtbVar.c(0.0f, getY(), getMeasuredWidth(), height);
        } else {
            wtb.q(0.0f, getY(), getMeasuredWidth(), height);
        }
        r0b r0bVar = this.a;
        this.c = (getWidth() - ((int) r0bVar.T.f)) / 2.0f;
        float M = r0bVar.T.f + ol.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - ol.M(4.0f);
        RectF rectF = ol.P;
        rectF.set(width, M2, M + width, r0bVar.P + M2 + ol.M(8.0f));
        Rect rect = ol.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        r0bVar.b(canvas);
        r0bVar.c(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = (int) this.a.T.f;
        this.c = (size - i3) / 2.0f;
        float paddingTop = getPaddingTop();
        this.d = paddingTop;
        setMeasuredDimension(size, getPaddingBottom() + ((int) paddingTop) + r4.P);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.e(this.c, this.d, motionEvent);
    }

    public void setLayoutBackground(Drawable drawable) {
        this.e = drawable;
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a.y;
    }
}
