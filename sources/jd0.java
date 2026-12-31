// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jd0 extends wf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd0(ww0 ww0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = ww0Var;
        this.a = new vm(this, this, (byte) 1);
    }

    @Override // wf0
    public final ImageReceiver d() {
        switch (this.K) {
            case 7:
                return new vm(this, this, (byte) 3);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 0:
                super.invalidate();
                ((kd0) obj).invalidate();
                break;
            case 1:
            case 5:
            case 7:
            default:
                super.invalidate();
                break;
            case 2:
                i91 i91Var = ((ej1) obj).f;
                if (i91Var != null) {
                    i91Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                i91 i91Var2 = ((u92) obj).f;
                if (i91Var2 != null) {
                    i91Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!cm5.b(this)) {
                    super.invalidate();
                    ((u04) obj).f();
                    break;
                }
                break;
            case 6:
                i91 i91Var3 = ((qg5) obj).e;
                if (i91Var3 != null) {
                    i91Var3.invalidate();
                }
                super.invalidate();
                break;
            case 8:
                i91 i91Var4 = ((gk6) obj).h;
                if (i91Var4 != null) {
                    i91Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // wf0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 1:
                if (!((ww0) obj).w) {
                    if (this.a.s() != null) {
                        this.a.g0(0.0f, 0.0f, getWidth(), (getWidth() / r2.getIntrinsicWidth()) * r2.getIntrinsicHeight());
                        this.a.g(canvas);
                        break;
                    }
                } else {
                    super.onDraw(canvas);
                    break;
                }
                break;
            case 5:
                super.onDraw(canvas);
                u34 u34Var = (u34) obj;
                w34 w34Var = u34Var.d;
                boolean z = u34Var.c;
                if (!z) {
                    if (cw6.e0(w34Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((szc) getTag()).set.id)) && w34Var.w1 != null) {
                        canvas.drawCircle(canvas.getWidth() - pm.M(8.0f), pm.M(14.0f), pm.M(3.0f), w34Var.w1);
                        break;
                    }
                }
                break;
            case 9:
                if (this.a.U0) {
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ub8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 10:
                qia qiaVar = (qia) obj;
                jd0 jd0Var = qiaVar.b;
                float f = jd0Var.getImageReceiver().A() ? 1.0f - jd0Var.getImageReceiver().l1 : 1.0f;
                qiaVar.d.setAlpha(f);
                qiaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 11:
                whf whfVar = (whf) obj;
                k82 k82Var = whfVar.a0;
                if (!whfVar.J) {
                    super.onDraw(canvas);
                    break;
                } else {
                    k82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    h9b.h(whfVar.b0, canvas, this.a, k82Var);
                    break;
                }
            case 12:
                super.onDraw(canvas);
                h4g h4gVar = (h4g) obj;
                i4g i4gVar = h4gVar.s;
                Object obj2 = h4gVar.h;
                if ((obj2 instanceof g5g) || (obj2 instanceof h5g)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, i4gVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), i4gVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), i4gVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, i4gVar.n);
                }
                if (h4gVar.e) {
                    i4gVar.r.setColor(ave.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, pm.M(20.0f), i4gVar.r);
                    Drawable drawable = i4gVar.w;
                    drawable.setBounds(vp1.z(2, measuredWidth, drawable), vp1.y(2, measuredHeight, i4gVar.w), vp1.w(2, measuredWidth, i4gVar.w), vp1.j(2, measuredHeight, i4gVar.w));
                    i4gVar.w.draw(canvas);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.K) {
            case 7:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(240.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.K) {
            case 11:
                if (!((whf) this.L).a0.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // wf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.K) {
            case 7:
                return drawable == ((ug6) this.L).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((kd0) this.L).invalidate();
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((kd0) obj).invalidate();
                break;
            case 1:
            case 5:
            case 7:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                i91 i91Var = ((ej1) obj).f;
                if (i91Var != null) {
                    i91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                i91 i91Var2 = ((u92) obj).f;
                if (i91Var2 != null) {
                    i91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!cm5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 6:
                i91 i91Var3 = ((qg5) obj).e;
                if (i91Var3 != null) {
                    i91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 8:
                i91 i91Var4 = ((gk6) obj).h;
                if (i91Var4 != null) {
                    i91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
