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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mb0 extends de0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb0(rv0 rv0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = rv0Var;
        this.a = new ml(this, this, (byte) 1);
    }

    @Override // de0
    public final ImageReceiver c() {
        switch (this.H) {
            case 6:
                return new ml(this, this, (byte) 4);
            default:
                return super.c();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate();
                ((nb0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                b81 b81Var = ((ii1) obj).h;
                if (b81Var != null) {
                    b81Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                b81 b81Var2 = ((m92) obj).f;
                if (b81Var2 != null) {
                    b81Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!qj5.b(this)) {
                    super.invalidate();
                    ((dz3) obj).f();
                    break;
                }
                break;
            case 5:
                b81 b81Var3 = ((vd5) obj).e;
                if (b81Var3 != null) {
                    b81Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                b81 b81Var4 = ((hh6) obj).h;
                if (b81Var4 != null) {
                    b81Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (!((rv0) obj).w) {
                    if (this.a.t() != null) {
                        this.a.i0(0.0f, 0.0f, getWidth(), (getWidth() / r2.getIntrinsicWidth()) * r2.getIntrinsicHeight());
                        this.a.h(canvas, null);
                        break;
                    }
                } else {
                    super.onDraw(canvas);
                    break;
                }
                break;
            case 8:
                if (this.a.R0) {
                    RectF rectF = gl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((j88) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                mha mhaVar = (mha) obj;
                mb0 mb0Var = mhaVar.b;
                float f = mb0Var.getImageReceiver().B() ? 1.0f - mb0Var.getImageReceiver().i1 : 1.0f;
                mhaVar.d.setAlpha(f);
                mhaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                mdc mdcVar = (mdc) obj;
                g82 g82Var = mdcVar.U;
                if (!mdcVar.G) {
                    super.onDraw(canvas);
                    break;
                } else {
                    g82Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    i9b.h(mdcVar.V, canvas, this.a, g82Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                yxc yxcVar = (yxc) obj;
                zxc zxcVar = yxcVar.s;
                Object obj2 = yxcVar.h;
                if ((obj2 instanceof uyc) || (obj2 instanceof vyc)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, zxcVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), zxcVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), zxcVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, zxcVar.n);
                }
                if (yxcVar.e) {
                    zxcVar.r.setColor(pqb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, gl.M(20.0f), zxcVar.r);
                    Drawable drawable = zxcVar.w;
                    drawable.setBounds(dp1.A(2, measuredWidth, drawable), dp1.y(2, measuredHeight, zxcVar.w), dp1.w(2, measuredWidth, zxcVar.w), dp1.i(2, measuredHeight, zxcVar.w));
                    zxcVar.w.draw(canvas);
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
        switch (this.H) {
            case 6:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(240.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.H) {
            case 10:
                if (!((mdc) this.I).U.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // de0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                return drawable == ((xd6) this.I).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mb0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((nb0) this.I).invalidate();
                break;
            default:
                super.invalidate(rect);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate(i, i2, i3, i4);
                ((nb0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                b81 b81Var = ((ii1) obj).h;
                if (b81Var != null) {
                    b81Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                b81 b81Var2 = ((m92) obj).f;
                if (b81Var2 != null) {
                    b81Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!qj5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                b81 b81Var3 = ((vd5) obj).e;
                if (b81Var3 != null) {
                    b81Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                b81 b81Var4 = ((hh6) obj).h;
                if (b81Var4 != null) {
                    b81Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
