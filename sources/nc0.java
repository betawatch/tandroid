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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class nc0 extends FrameLayout {
    public float E;
    public float F;
    public final /* synthetic */ oc0 G;
    public long a;
    public TLRPC.Document b;
    public final mc0 c;
    public final g35 d;
    public final g35 e;
    public float f;
    public jc0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final mn s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc0(oc0 oc0Var, Activity activity) {
        super(activity);
        this.G = oc0Var;
        this.d = new g35();
        this.e = new g35();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new mn(200L, this, r53.g);
        this.x = -1.0f;
        mc0 mc0Var = new mc0((byte) 0, activity, this);
        this.c = mc0Var;
        mc0Var.getImageReceiver().N(1);
        mc0Var.getImageReceiver().S0 = true;
        setClipChildren(false);
        addView(mc0Var, dve.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float R1 = hm.R1(f3, 0.0f, f5);
        RectF rectF = hm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, R1, R1, paint);
    }

    public final void b(jc0 jc0Var, boolean z) {
        jc0 jc0Var2 = this.h;
        if (jc0Var2 != null) {
            this.e.d(jc0Var2.c, jc0Var2.d, jc0Var2.e, jc0Var2.f);
            this.f = 0.0f;
            this.G.n = true;
        }
        this.h = jc0Var;
        this.n = z;
        op7.e().k(op7.u4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nc0 nc0Var;
        Canvas canvas2;
        this.E = getMeasuredWidth() / 2.0f;
        this.F = getMeasuredHeight() / 2.0f;
        oc0 oc0Var = this.G;
        float measuredWidth = oc0Var.V ? getMeasuredWidth() * 0.3f : hm.L(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        mn mnVar = this.s;
        mnVar.e(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            mnVar.e(true, f2);
        }
        float R1 = hm.R1(measuredWidth, getMeasuredWidth() / 2.0f, mnVar.c);
        this.y = R1;
        this.y = hm.R1(R1, hm.L(21.0f), oc0Var.O);
        this.E = hm.R1(this.E, (getMeasuredWidth() - hm.L(12.0f)) - hm.L(21.0f), oc0Var.O);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((oc0Var.d - oc0Var.c) / 2.0f) * oc0Var.F) + getMeasuredHeight());
        jc0 jc0Var = this.h;
        if (jc0Var != null) {
            int i = jc0Var.c;
            int i2 = jc0Var.d;
            int i3 = jc0Var.e;
            int i4 = jc0Var.f;
            g35 g35Var = this.d;
            g35Var.d(i, i2, i3, i4);
            Paint paint = g35Var.c;
            float f3 = this.E;
            float f4 = this.y;
            float f5 = this.F;
            g35Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.E;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.F;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                g35 g35Var2 = this.e;
                g35Var2.b(f8, f10, f11, f12);
                Paint paint2 = g35Var2.c;
                paint2.setAlpha(op7.d4);
                nc0Var = this;
                nc0Var.a(canvas, this.E, this.F, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (nc0Var.f * 255.0f));
                nc0Var.a(canvas, nc0Var.E, nc0Var.F, measuredWidth, nc0Var.y, paint);
                float f13 = nc0Var.f + 0.064f;
                nc0Var.f = f13;
                if (f13 > 1.0f) {
                    nc0Var.f = 1.0f;
                }
                nc0Var.invalidate();
                canvas2 = canvas;
            } else {
                nc0Var = this;
                paint.setAlpha(op7.d4);
                canvas2 = canvas;
                nc0Var.a(canvas2, nc0Var.E, nc0Var.F, measuredWidth, nc0Var.y, paint);
            }
        } else {
            nc0Var = this;
            canvas2 = canvas;
        }
        float R12 = hm.R1(hm.U1(mnVar.c, oc0Var.V ? (int) ((measuredWidth * 2.0f) * 0.7f) : hm.L(70.0f), (int) (nc0Var.getMeasuredWidth() * 0.7f)), (int) (hm.L(42.0f) * 0.7f), oc0Var.O) / 2.0f;
        mc0 mc0Var = nc0Var.c;
        wm wmVar = mc0Var.e;
        if (wmVar == null) {
            ImageReceiver imageReceiver = mc0Var.a;
            float f14 = nc0Var.E - R12;
            float f15 = nc0Var.F - R12;
            float f16 = R12 * 2.0f;
            imageReceiver.i0(f14, f15, f16, f16);
            mc0Var.a.q0((int) (f16 * 0.13f));
            mc0Var.a.h(canvas2, null);
            return;
        }
        nm nmVar = wmVar.k;
        if (nmVar != null) {
            nmVar.q0((int) (2.0f * R12 * 0.13f));
        }
        wm wmVar2 = mc0Var.e;
        float f17 = nc0Var.E;
        float f18 = nc0Var.F;
        wmVar2.setBounds((int) (f17 - R12), (int) (f18 - R12), (int) (f17 + R12), (int) (f18 + R12));
        mc0Var.e.setColorFilter(nc0Var.r);
        mc0Var.e.draw(canvas2);
    }

    public long getDuration() {
        mc0 mc0Var = this.c;
        ImageReceiver imageReceiver = mc0Var.getImageReceiver();
        wm wmVar = mc0Var.e;
        if (wmVar != null) {
            imageReceiver = wmVar.k;
        }
        if (imageReceiver == null || imageReceiver.y() == null) {
            return 5000L;
        }
        return imageReceiver.y().m();
    }

    public ImageReceiver getImageReceiver() {
        mc0 mc0Var = this.c;
        ImageReceiver imageReceiver = mc0Var.getImageReceiver();
        wm wmVar = mc0Var.e;
        if (wmVar == null) {
            return imageReceiver;
        }
        nm nmVar = wmVar.k;
        wmVar.setColorFilter(this.r);
        return nmVar;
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
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        nm nmVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            mc0 mc0Var = this.c;
            wm wmVar = mc0Var.e;
            if (wmVar != null && (nmVar = wmVar.k) != null) {
                nmVar.w0(false);
            }
            mc0Var.a.w0(false);
        }
        op7.e().k(op7.u4, new Object[0]);
        invalidate();
    }
}
