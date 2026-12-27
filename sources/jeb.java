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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jeb extends View {
    public final ieb a;
    public float b;
    public float c;
    public Drawable d;

    public jeb(int i, krd krdVar, Context context) {
        super(context);
        ieb iebVar = new ieb(i, krdVar, this);
        this.a = iebVar;
        iebVar.y.setCallback(this);
        e38.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        ieb iebVar = this.a;
        nn nnVar = iebVar.e;
        u85 u85Var = iebVar.j;
        ImageReceiver imageReceiver = iebVar.d;
        iebVar.N = false;
        iebVar.Q = null;
        iebVar.R = null;
        iebVar.p = false;
        iebVar.k = (TL_stars.starGiftAttributeBackdrop) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        iebVar.l = (TL_stars.starGiftAttributePattern) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = iebVar.m;
        iebVar.m = (TL_stars.starGiftAttributeModel) sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = iebVar.f;
        iebVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = iebVar.l;
        if (stargiftattributepattern != null) {
            nnVar.i(stargiftattributepattern.document, false);
        } else {
            nnVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = iebVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            wib.m1(imageReceiver, iebVar.m.document, e38.u1);
        }
        boolean z2 = tL_starGiftUnique.burned;
        iebVar.L = z2;
        if (z2) {
            u85Var.f(ord.u0(ord.k7, iebVar.c));
            iebVar.M = qsd.b;
            u85Var.h(11, qo6.M0(2131749759, null), true);
        } else {
            u85Var.e(iebVar.k, true, false);
            u85Var.h(11, qo6.M0(2131749760, null), true);
        }
        if (iebVar.S) {
            imageReceiver.H();
            nnVar.a();
            iebVar.y.d.H();
        }
        iebVar.O = w50.z(64.0f, (an.q.y - a.getCurrentActionBarHeight()) - an.m, (int) (an.S1() ? an.S0() * 0.6f : (an.q.x * 0.62f) - an.M(34.0f)));
        if (!an.S1()) {
            iebVar.O = (int) (iebVar.O * 1.2f);
        }
        iebVar.O -= an.M(8.0f);
        iebVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        bg4 bg4Var = iebVar.T;
        if (z) {
            int round = Math.round(bg4Var.h ? bg4Var.g : bg4Var.f);
            int i = iebVar.O;
            if (round != i) {
                bg4Var.a(i);
            }
        } else {
            bg4Var.c(iebVar.O);
        }
        requestLayout();
        invalidate();
    }

    public ieb getLayout() {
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
        ieb iebVar = this.a;
        this.b = (getWidth() - ((int) iebVar.T.f)) / 2.0f;
        float M = iebVar.T.f + an.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - an.M(4.0f);
        RectF rectF = an.P;
        rectF.set(width, M2, M + width, iebVar.P + M2 + an.M(8.0f));
        Rect rect = an.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        iebVar.b(canvas);
        iebVar.e(canvas);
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
