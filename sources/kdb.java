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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kdb extends View {
    public final jdb a;
    public float b;
    public float c;
    public Drawable d;

    public kdb(int i, bqd bqdVar, Context context) {
        super(context);
        jdb jdbVar = new jdb(i, bqdVar, this);
        this.a = jdbVar;
        jdbVar.y.setCallback(this);
        q28.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        jdb jdbVar = this.a;
        nn nnVar = jdbVar.e;
        t85 t85Var = jdbVar.j;
        ImageReceiver imageReceiver = jdbVar.d;
        jdbVar.N = false;
        jdbVar.Q = null;
        jdbVar.R = null;
        jdbVar.p = false;
        jdbVar.k = (TL_stars.starGiftAttributeBackdrop) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        jdbVar.l = (TL_stars.starGiftAttributePattern) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = jdbVar.m;
        jdbVar.m = (TL_stars.starGiftAttributeModel) tfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = jdbVar.f;
        jdbVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = jdbVar.l;
        if (stargiftattributepattern != null) {
            nnVar.i(stargiftattributepattern.document, false);
        } else {
            nnVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = jdbVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.M(0);
            imageReceiver.e();
            imageReceiver.L(0);
            xhb.m1(imageReceiver, jdbVar.m.document, q28.u1);
        }
        boolean z2 = tL_starGiftUnique.burned;
        jdbVar.L = z2;
        if (z2) {
            t85Var.f(fqd.u0(fqd.k7, jdbVar.c));
            jdbVar.M = hrd.b;
            t85Var.h(11, oo6.M0(2131749759, null), true);
        } else {
            t85Var.e(jdbVar.k, true, false);
            t85Var.h(11, oo6.M0(2131749760, null), true);
        }
        if (jdbVar.S) {
            imageReceiver.H();
            nnVar.a();
            jdbVar.y.d.H();
        }
        jdbVar.O = w50.z(64.0f, (an.q.y - a.getCurrentActionBarHeight()) - an.m, (int) (an.S1() ? an.S0() * 0.6f : (an.q.x * 0.62f) - an.M(34.0f)));
        if (!an.S1()) {
            jdbVar.O = (int) (jdbVar.O * 1.2f);
        }
        jdbVar.O -= an.M(8.0f);
        jdbVar.m(tL_starGiftUnique, j, tL_textWithEntities, str);
        ag4 ag4Var = jdbVar.T;
        if (z) {
            int round = Math.round(ag4Var.h ? ag4Var.g : ag4Var.f);
            int i = jdbVar.O;
            if (round != i) {
                ag4Var.a(i);
            }
        } else {
            ag4Var.c(jdbVar.O);
        }
        requestLayout();
        invalidate();
    }

    public jdb getLayout() {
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
        jdb jdbVar = this.a;
        this.b = (getWidth() - ((int) jdbVar.T.f)) / 2.0f;
        float M = jdbVar.T.f + an.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.c - an.M(4.0f);
        RectF rectF = an.P;
        rectF.set(width, M2, M + width, jdbVar.P + M2 + an.M(8.0f));
        Rect rect = an.Q;
        rectF.round(rect);
        this.d.setBounds(rect);
        this.d.draw(canvas);
        canvas.save();
        canvas.translate(this.b, this.c);
        jdbVar.b(canvas);
        jdbVar.e(canvas);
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
