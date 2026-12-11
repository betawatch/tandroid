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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uc0 extends lf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc0(zw0 zw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = zw0Var;
        this.a = new gm(this, this, (byte) 1);
    }

    @Override // lf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 6:
                return new gm(this, this, (byte) 4);
            default:
                return super.d();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                super.invalidate();
                ((vc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                k91 k91Var = ((pj1) obj).f;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                k91 k91Var2 = ((cb2) obj).f;
                if (k91Var2 != null) {
                    k91Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!do5.b(this)) {
                    super.invalidate();
                    ((f14) obj).f();
                    break;
                }
                break;
            case 5:
                k91 k91Var3 = ((ji5) obj).e;
                if (k91Var3 != null) {
                    k91Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                k91 k91Var4 = ((zl6) obj).h;
                if (k91Var4 != null) {
                    k91Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (!((zw0) obj).w) {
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
                    RectF rectF = am.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((wd8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                wma wmaVar = (wma) obj;
                uc0 uc0Var = wmaVar.b;
                float f = uc0Var.getImageReceiver().B() ? 1.0f - uc0Var.getImageReceiver().i1 : 1.0f;
                wmaVar.d.setAlpha(f);
                wmaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                ajc ajcVar = (ajc) obj;
                v92 v92Var = ajcVar.U;
                if (!ajcVar.G) {
                    super.onDraw(canvas);
                    break;
                } else {
                    v92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    cfb.h(ajcVar.V, canvas, this.a, v92Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                x3d x3dVar = (x3d) obj;
                y3d y3dVar = x3dVar.s;
                Object obj2 = x3dVar.h;
                if ((obj2 instanceof w4d) || (obj2 instanceof x4d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, y3dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), y3dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), y3dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, y3dVar.n);
                }
                if (x3dVar.e) {
                    y3dVar.r.setColor(jwb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, am.M(20.0f), y3dVar.r);
                    Drawable drawable = y3dVar.w;
                    drawable.setBounds(kq1.A(2, measuredWidth, drawable), kq1.z(2, measuredHeight, y3dVar.w), kq1.x(2, measuredWidth, y3dVar.w), kq1.k(2, measuredHeight, y3dVar.w));
                    y3dVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(240.0f), TLObject.FLAG_30));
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
                if (!((ajc) this.I).U.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // lf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                return drawable == ((oi6) this.I).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((vc0) this.I).invalidate();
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
                ((vc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                k91 k91Var = ((pj1) obj).f;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                k91 k91Var2 = ((cb2) obj).f;
                if (k91Var2 != null) {
                    k91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!do5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                k91 k91Var3 = ((ji5) obj).e;
                if (k91Var3 != null) {
                    k91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                k91 k91Var4 = ((zl6) obj).h;
                if (k91Var4 != null) {
                    k91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
