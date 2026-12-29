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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class od0 extends cg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od0(hx0 hx0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = hx0Var;
        this.a = new tm(this, this, (byte) 1);
    }

    @Override // cg0
    public final ImageReceiver d() {
        switch (this.K) {
            case 6:
                return new tm(this, this, (byte) 3);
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
                ((pd0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                u91 u91Var = ((vj1) obj).f;
                if (u91Var != null) {
                    u91Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                u91 u91Var2 = ((bb2) obj).f;
                if (u91Var2 != null) {
                    u91Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!gp5.b(this)) {
                    super.invalidate();
                    ((o24) obj).f();
                    break;
                }
                break;
            case 5:
                u91 u91Var3 = ((pj5) obj).e;
                if (u91Var3 != null) {
                    u91Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                u91 u91Var4 = ((xn6) obj).h;
                if (u91Var4 != null) {
                    u91Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 1:
                if (!((hx0) obj).w) {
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
            case 8:
                if (this.a.U0) {
                    RectF rectF = nm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((qg8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                cpa cpaVar = (cpa) obj;
                od0 od0Var = cpaVar.b;
                float f = od0Var.getImageReceiver().A() ? 1.0f - od0Var.getImageReceiver().l1 : 1.0f;
                cpaVar.d.setAlpha(f);
                cpaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                q9f q9fVar = (q9f) obj;
                r92 r92Var = q9fVar.a0;
                if (!q9fVar.J) {
                    super.onDraw(canvas);
                    break;
                } else {
                    r92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    mgb.h(q9fVar.b0, canvas, this.a, r92Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                nwf nwfVar = (nwf) obj;
                owf owfVar = nwfVar.s;
                Object obj2 = nwfVar.h;
                if ((obj2 instanceof mxf) || (obj2 instanceof nxf)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, owfVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), owfVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), owfVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, owfVar.n);
                }
                if (nwfVar.e) {
                    owfVar.r.setColor(yle.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, nm.M(20.0f), owfVar.r);
                    Drawable drawable = owfVar.w;
                    drawable.setBounds(oq1.z(2, measuredWidth, drawable), oq1.y(2, measuredHeight, owfVar.w), oq1.w(2, measuredWidth, owfVar.w), oq1.j(2, measuredHeight, owfVar.w));
                    owfVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(240.0f), TLObject.FLAG_30));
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
                if (!((q9f) this.L).a0.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // cg0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.K) {
            case 6:
                return drawable == ((kk6) this.L).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ od0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((pd0) this.L).invalidate();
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
                ((pd0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                u91 u91Var = ((vj1) obj).f;
                if (u91Var != null) {
                    u91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                u91 u91Var2 = ((bb2) obj).f;
                if (u91Var2 != null) {
                    u91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!gp5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                u91 u91Var3 = ((pj5) obj).e;
                if (u91Var3 != null) {
                    u91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                u91 u91Var4 = ((xn6) obj).h;
                if (u91Var4 != null) {
                    u91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
