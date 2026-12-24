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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ge0 extends yg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge0(my0 my0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = my0Var;
        this.a = new in(this, this, (byte) 1);
    }

    @Override // yg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 6:
                return new in(this, this, (byte) 3);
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
                ((he0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                eb1 eb1Var = ((ll1) obj).f;
                if (eb1Var != null) {
                    eb1Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                eb1 eb1Var2 = ((jd2) obj).f;
                if (eb1Var2 != null) {
                    eb1Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!cv5.b(this)) {
                    super.invalidate();
                    ((x54) obj).f();
                    break;
                }
                break;
            case 5:
                eb1 eb1Var3 = ((jp5) obj).e;
                if (eb1Var3 != null) {
                    eb1Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                eb1 eb1Var4 = ((qt6) obj).h;
                if (eb1Var4 != null) {
                    eb1Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 1:
                if (!((my0) obj).w) {
                    if (this.a.s() != null) {
                        this.a.h0(0.0f, 0.0f, getWidth(), (getWidth() / r2.getIntrinsicWidth()) * r2.getIntrinsicHeight());
                        this.a.g(canvas);
                        break;
                    }
                } else {
                    super.onDraw(canvas);
                    break;
                }
                break;
            case 8:
                if (this.a.U0) {
                    RectF rectF = cn.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((gn8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                aya ayaVar = (aya) obj;
                ge0 ge0Var = ayaVar.b;
                float f = ge0Var.getImageReceiver().A() ? 1.0f - ge0Var.getImageReceiver().l1 : 1.0f;
                ayaVar.d.setAlpha(f);
                ayaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                ewc ewcVar = (ewc) obj;
                zb2 zb2Var = ewcVar.a0;
                if (!ewcVar.J) {
                    super.onDraw(canvas);
                    break;
                } else {
                    zb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    kqb.h(ewcVar.b0, canvas, this.a, zb2Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                bjd bjdVar = (bjd) obj;
                cjd cjdVar = bjdVar.s;
                Object obj2 = bjdVar.h;
                if ((obj2 instanceof zjd) || (obj2 instanceof akd)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, cjdVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), cjdVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), cjdVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, cjdVar.n);
                }
                if (bjdVar.e) {
                    cjdVar.r.setColor(l8c.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, cn.M(20.0f), cjdVar.r);
                    Drawable drawable = cjdVar.w;
                    drawable.setBounds(ds1.z(2, measuredWidth, drawable), ds1.y(2, measuredHeight, cjdVar.w), ds1.w(2, measuredWidth, cjdVar.w), ds1.j(2, measuredHeight, cjdVar.w));
                    cjdVar.w.draw(canvas);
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
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(240.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.K) {
            case 10:
                if (!((ewc) this.L).a0.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // yg0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.K) {
            case 6:
                return drawable == ((dq6) this.L).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ge0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((he0) this.L).invalidate();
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
                ((he0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                eb1 eb1Var = ((ll1) obj).f;
                if (eb1Var != null) {
                    eb1Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                eb1 eb1Var2 = ((jd2) obj).f;
                if (eb1Var2 != null) {
                    eb1Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!cv5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                eb1 eb1Var3 = ((jp5) obj).e;
                if (eb1Var3 != null) {
                    eb1Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                eb1 eb1Var4 = ((qt6) obj).h;
                if (eb1Var4 != null) {
                    eb1Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
