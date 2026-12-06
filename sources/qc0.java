// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class qc0 extends FrameLayout {
    public float E;
    public float F;
    public final /* synthetic */ rc0 G;
    public long a;
    public TLRPC.Document b;
    public final pc0 c;
    public final n55 d;
    public final n55 e;
    public float f;
    public mc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final zm s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc0(rc0 rc0Var, Activity activity) {
        super(activity);
        this.G = rc0Var;
        this.d = new n55();
        this.e = new n55();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new zm(200L, this, n63.g);
        this.x = -1.0f;
        pc0 pc0Var = new pc0((byte) 0, activity, this);
        this.c = pc0Var;
        pc0Var.getImageReceiver().N(1);
        pc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(pc0Var, n0f.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float T1 = ul.T1(f3, 0.0f, f5);
        RectF rectF = ul.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, T1, T1, paint);
    }

    public final void b(mc0 mc0Var, boolean z) {
        mc0 mc0Var2 = this.h;
        if (mc0Var2 != null) {
            this.e.d(mc0Var2.c, mc0Var2.d, mc0Var2.e, mc0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = mc0Var;
        this.n = z;
        yt7.e().k(yt7.w4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qc0 qc0Var;
        Canvas canvas2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        rc0 rc0Var = this.G;
        float measuredWidth = rc0Var.V ? getMeasuredWidth() * 0.3f : ul.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        zm zmVar = this.s;
        zmVar.e(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            zmVar.e(true, f2);
        }
        float T1 = ul.T1(measuredWidth, getMeasuredWidth() / 2.0f, zmVar.c);
        this.y = T1;
        this.y = ul.T1(T1, ul.M(21.0f), rc0Var.O);
        this.E = ul.T1(this.E, (getMeasuredWidth() - ul.M(12.0f)) - ul.M(21.0f), rc0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((rc0Var.d - rc0Var.c) / 2.0f) * rc0Var.F) + getMeasuredHeight());
        mc0 mc0Var = this.h;
        if (mc0Var != null) {
            int i = mc0Var.c;
            int i2 = mc0Var.d;
            int i3 = mc0Var.e;
            int i4 = mc0Var.f;
            n55 n55Var = this.d;
            n55Var.d(i, i2, i3, i4);
            Paint paint = n55Var.c;
            float f3 = this.E;
            float f4 = this.y;
            float f5 = this.F;
            n55Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.E;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.F;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                n55 n55Var2 = this.e;
                n55Var2.b(f8, f10, f11, f12);
                Paint paint2 = n55Var2.c;
                paint2.setAlpha(yt7.d4);
                qc0Var = this;
                qc0Var.a(canvas, this.E, this.F, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (qc0Var.f * 255.0f));
                qc0Var.a(canvas, qc0Var.E, qc0Var.F, measuredWidth, qc0Var.y, paint);
                float f13 = qc0Var.f + 0.064f;
                qc0Var.f = f13;
                if (f13 > 1.0f) {
                    qc0Var.f = 1.0f;
                }
                qc0Var.invalidate();
                canvas2 = canvas;
            } else {
                qc0Var = this;
                paint.setAlpha(yt7.d4);
                canvas2 = canvas;
                qc0Var.a(canvas2, qc0Var.E, qc0Var.F, measuredWidth, qc0Var.y, paint);
            }
        } else {
            qc0Var = this;
            canvas2 = canvas;
        }
        float T12 = ul.T1(ul.W1(zmVar.c, rc0Var.V ? (int) ((measuredWidth * 2.0f) * 0.7f) : ul.M(70.0f), (int) (qc0Var.getMeasuredWidth() * 0.7f)), (int) (ul.M(42.0f) * 0.7f), rc0Var.O) / 2.0f;
        pc0 pc0Var = qc0Var.c;
        jm jmVar = pc0Var.e;
        if (jmVar == null) {
            ImageReceiver imageReceiver = pc0Var.a;
            float f14 = qc0Var.E - T12;
            float f15 = qc0Var.F - T12;
            float f16 = T12 * 2.0f;
            imageReceiver.i0(f14, f15, f16, f16);
            pc0Var.a.q0((int) (f16 * 0.13f));
            pc0Var.a.h(canvas2, null);
            return;
        }
        am amVar = jmVar.k;
        if (amVar != null) {
            amVar.q0((int) (2.0f * T12 * 0.13f));
        }
        jm jmVar2 = pc0Var.e;
        float f17 = qc0Var.E;
        float f18 = qc0Var.F;
        jmVar2.setBounds((int) (f17 - T12), (int) (f18 - T12), (int) (f17 + T12), (int) (f18 + T12));
        pc0Var.e.setColorFilter(qc0Var.r);
        pc0Var.e.draw(canvas2);
    }

    public long getDuration() {
        pc0 pc0Var = this.c;
        ImageReceiver imageReceiver = pc0Var.getImageReceiver();
        jm jmVar = pc0Var.e;
        if (jmVar != null) {
            imageReceiver = jmVar.k;
        }
        if (imageReceiver == null || imageReceiver.y() == null) {
            return 5000L;
        }
        return imageReceiver.y().n();
    }

    public ImageReceiver getImageReceiver() {
        pc0 pc0Var = this.c;
        ImageReceiver imageReceiver = pc0Var.getImageReceiver();
        jm jmVar = pc0Var.e;
        if (jmVar == null) {
            return imageReceiver;
        }
        am amVar = jmVar.k;
        jmVar.setColorFilter(this.r);
        return amVar;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.G.fragmentView.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.G.V) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        am amVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            pc0 pc0Var = this.c;
            jm jmVar = pc0Var.e;
            if (jmVar != null && (amVar = jmVar.k) != null) {
                amVar.w0(false);
            }
            pc0Var.a.w0(false);
        }
        yt7.e().k(yt7.w4, new Object[0]);
        invalidate();
    }
}
