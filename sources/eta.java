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
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eta extends View {
    public final dta a;
    public float b;
    public float c;
    public Drawable d;

    public eta(int i, ave aveVar, Context context) {
        super(context);
        dta dtaVar = new dta(i, aveVar, this);
        this.a = dtaVar;
        dtaVar.y.setCallback(this);
        jq7.i(this);
    }

    public final void a(kxc kxcVar, long j, h1d h1dVar, String str, boolean z) {
        dta dtaVar = this.a;
        cn cnVar = dtaVar.e;
        e05 e05Var = dtaVar.j;
        ImageReceiver imageReceiver = dtaVar.d;
        dtaVar.N = false;
        dtaVar.Q = null;
        dtaVar.R = null;
        dtaVar.p = false;
        dtaVar.k = (qwc) nva.i(kxcVar.attributes, qwc.class);
        dtaVar.l = (wwc) nva.i(kxcVar.attributes, wwc.class);
        swc swcVar = dtaVar.m;
        dtaVar.m = (swc) nva.i(kxcVar.attributes, swc.class);
        Paint paint = dtaVar.f;
        dtaVar.h = null;
        paint.setShader(null);
        wwc wwcVar = dtaVar.l;
        if (wwcVar != null) {
            cnVar.h(wwcVar.document, false);
        } else {
            cnVar.i(null, false);
        }
        swc swcVar2 = dtaVar.m;
        if (swcVar2 != null && (swcVar == null || swcVar.document.id != swcVar2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            oxa.m1(imageReceiver, dtaVar.m.document, jq7.u1);
        }
        boolean z2 = kxcVar.burned;
        dtaVar.L = z2;
        if (z2) {
            e05Var.f(eve.u0(eve.k7, dtaVar.c));
            dtaVar.M = fwe.b;
            e05Var.h(11, md6.M0(2131749759, null), true);
        } else {
            e05Var.e(dtaVar.k, true, false);
            e05Var.h(11, md6.M0(2131749760, null), true);
        }
        if (dtaVar.S) {
            imageReceiver.H();
            cnVar.a();
            dtaVar.y.d.H();
        }
        dtaVar.O = b50.z(64.0f, (pm.q.y - a.getCurrentActionBarHeight()) - pm.m, (int) (pm.S1() ? pm.S0() * 0.6f : (pm.q.x * 0.62f) - pm.M(34.0f)));
        if (!pm.S1()) {
            dtaVar.O = (int) (dtaVar.O * 1.2f);
        }
        dtaVar.O -= pm.M(8.0f);
        dtaVar.m(kxcVar, j, h1dVar, str);
        t84 t84Var = dtaVar.T;
        if (z) {
            int round = Math.round(t84Var.h ? t84Var.g : t84Var.f);
            int i = dtaVar.O;
            if (round != i) {
                t84Var.a(i);
            }
        } else {
            t84Var.c(dtaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public dta getLayout() {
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
        dta dtaVar = this.a;
        this.b = (getWidth() - ((int) dtaVar.T.f)) / 2.0f;
        float M = dtaVar.T.f + pm.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - pm.M(4.0f);
        RectF rectF = pm.P;
        rectF.set(width, M2, M + width, dtaVar.P + M2 + pm.M(8.0f));
        Rect rect = pm.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        dtaVar.b(canvas);
        dtaVar.e(canvas);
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
