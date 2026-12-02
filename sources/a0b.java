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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class a0b extends View {
    public final zza a;
    public final atb b;
    public float c;
    public float d;
    public Drawable e;

    public a0b(int i, atb atbVar, Context context) {
        super(context);
        this.b = atbVar;
        zza zzaVar = new zza(i, atbVar, this);
        this.a = zzaVar;
        zzaVar.y.setCallback(this);
        or7.i(this);
    }

    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, String str, boolean z) {
        zza zzaVar = this.a;
        tl tlVar = zzaVar.e;
        j05 j05Var = zzaVar.j;
        ImageReceiver imageReceiver = zzaVar.d;
        zzaVar.N = false;
        zzaVar.Q = null;
        zzaVar.R = null;
        zzaVar.p = false;
        zzaVar.k = (TL_stars.starGiftAttributeBackdrop) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        zzaVar.l = (TL_stars.starGiftAttributePattern) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeModel stargiftattributemodel = zzaVar.m;
        zzaVar.m = (TL_stars.starGiftAttributeModel) j2b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        Paint paint = zzaVar.f;
        zzaVar.h = null;
        paint.setShader(null);
        TL_stars.starGiftAttributePattern stargiftattributepattern = zzaVar.l;
        if (stargiftattributepattern != null) {
            tlVar.i(stargiftattributepattern.document, false);
        } else {
            tlVar.g(null, false);
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel2 = zzaVar.m;
        if (stargiftattributemodel2 != null && (stargiftattributemodel == null || stargiftattributemodel.document.id != stargiftattributemodel2.document.id)) {
            imageReceiver.N(0);
            imageReceiver.e();
            imageReceiver.M(0);
            m4b.e1(imageReceiver, zzaVar.m.document, or7.u1);
        }
        boolean z2 = tL_starGiftUnique.burned;
        zzaVar.L = z2;
        if (z2) {
            j05Var.f(etb.v0(etb.q7, zzaVar.c));
            zzaVar.M = cub.b;
            j05Var.h(11, ue6.M0(2131749831, null), true);
        } else {
            j05Var.e(zzaVar.k, true, false);
            j05Var.h(11, ue6.M0(2131749832, null), true);
        }
        if (zzaVar.S) {
            imageReceiver.I();
            tlVar.a();
            zzaVar.y.d.I();
        }
        zzaVar.O = m00.y(64.0f, (gl.q.y - a.getCurrentActionBarHeight()) - gl.m, (int) (gl.P1() ? gl.Q0() * 0.6f : (gl.q.x * 0.62f) - gl.M(34.0f)));
        if (!gl.P1()) {
            zzaVar.O = (int) (zzaVar.O * 1.2f);
        }
        zzaVar.O -= gl.M(8.0f);
        zzaVar.h(tL_starGiftUnique, j, tL_textWithEntities, str);
        z94 z94Var = zzaVar.T;
        if (z) {
            int round = Math.round(z94Var.h ? z94Var.g : z94Var.f);
            int i = zzaVar.O;
            if (round != i) {
                z94Var.a(i);
            }
        } else {
            z94Var.c(zzaVar.O);
        }
        requestLayout();
        invalidate();
    }

    public zza getLayout() {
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
        zza zzaVar = this.a;
        zzaVar.S = false;
        zzaVar.d.K();
        zzaVar.e.b();
        wy4 wy4Var = zzaVar.y;
        wy4Var.d.K();
        gm.release((View) null, wy4Var.q);
        wy4Var.q = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int height = getParent() instanceof View ? ((View) getParent()).getHeight() : 0;
        atb atbVar = this.b;
        if (atbVar != null) {
            atbVar.c(0.0f, getY(), getMeasuredWidth(), height);
        } else {
            etb.q(0.0f, getY(), getMeasuredWidth(), height);
        }
        zza zzaVar = this.a;
        this.c = (getWidth() - ((int) zzaVar.T.f)) / 2.0f;
        float M = zzaVar.T.f + gl.M(8.0f);
        float width = (getWidth() - M) / 2.0f;
        float M2 = this.d - gl.M(4.0f);
        RectF rectF = gl.P;
        rectF.set(width, M2, M + width, zzaVar.P + M2 + gl.M(8.0f));
        Rect rect = gl.Q;
        rectF.round(rect);
        this.e.setBounds(rect);
        this.e.draw(canvas);
        canvas.save();
        canvas.translate(this.c, this.d);
        zzaVar.b(canvas);
        zzaVar.c(canvas);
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
