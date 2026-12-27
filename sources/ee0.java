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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ee0 extends vg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee0(hy0 hy0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = hy0Var;
        this.a = new gn(this, this, (byte) 1);
    }

    @Override // vg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 6:
                return new gn(this, this, (byte) 3);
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
                ((fe0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                xa1 xa1Var = ((el1) obj).f;
                if (xa1Var != null) {
                    xa1Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                xa1 xa1Var2 = ((bd2) obj).f;
                if (xa1Var2 != null) {
                    xa1Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!ru5.b(this)) {
                    super.invalidate();
                    ((q54) obj).f();
                    break;
                }
                break;
            case 5:
                xa1 xa1Var3 = ((yo5) obj).e;
                if (xa1Var3 != null) {
                    xa1Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                xa1 xa1Var4 = ((ht6) obj).h;
                if (xa1Var4 != null) {
                    xa1Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 1:
                if (!((hy0) obj).w) {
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
                    RectF rectF = an.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((cm8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                rwa rwaVar = (rwa) obj;
                ee0 ee0Var = rwaVar.b;
                float f = ee0Var.getImageReceiver().A() ? 1.0f - ee0Var.getImageReceiver().l1 : 1.0f;
                rwaVar.d.setAlpha(f);
                rwaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                xde xdeVar = (xde) obj;
                qb2 qb2Var = xdeVar.a0;
                if (!xdeVar.J) {
                    super.onDraw(canvas);
                    break;
                } else {
                    qb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    epb.h(xdeVar.b0, canvas, this.a, qb2Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                t0f t0fVar = (t0f) obj;
                u0f u0fVar = t0fVar.s;
                Object obj2 = t0fVar.h;
                if ((obj2 instanceof r1f) || (obj2 instanceof s1f)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, u0fVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), u0fVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), u0fVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, u0fVar.n);
                }
                if (t0fVar.e) {
                    u0fVar.r.setColor(fqd.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, an.M(20.0f), u0fVar.r);
                    Drawable drawable = u0fVar.w;
                    drawable.setBounds(wr1.z(2, measuredWidth, drawable), wr1.y(2, measuredHeight, u0fVar.w), wr1.w(2, measuredWidth, u0fVar.w), wr1.j(2, measuredHeight, u0fVar.w));
                    u0fVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(240.0f), TLObject.FLAG_30));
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
                if (!((xde) this.L).a0.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // vg0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.K) {
            case 6:
                return drawable == ((up6) this.L).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ee0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((fe0) this.L).invalidate();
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
                ((fe0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                xa1 xa1Var = ((el1) obj).f;
                if (xa1Var != null) {
                    xa1Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                xa1 xa1Var2 = ((bd2) obj).f;
                if (xa1Var2 != null) {
                    xa1Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!ru5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                xa1 xa1Var3 = ((yo5) obj).e;
                if (xa1Var3 != null) {
                    xa1Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                xa1 xa1Var4 = ((ht6) obj).h;
                if (xa1Var4 != null) {
                    xa1Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
