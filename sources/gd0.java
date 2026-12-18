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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gd0 extends xf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd0(nx0 nx0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = nx0Var;
        this.a = new im(this, this, (byte) 1);
    }

    @Override // xf0
    public final ImageReceiver d() {
        switch (this.K) {
            case 6:
                return new im(this, this, (byte) 4);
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
                ((hd0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                ea1 ea1Var = ((mk1) obj).f;
                if (ea1Var != null) {
                    ea1Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                ea1 ea1Var2 = ((ic2) obj).f;
                if (ea1Var2 != null) {
                    ea1Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!vt5.b(this)) {
                    super.invalidate();
                    ((q44) obj).f();
                    break;
                }
                break;
            case 5:
                ea1 ea1Var3 = ((co5) obj).e;
                if (ea1Var3 != null) {
                    ea1Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                ea1 ea1Var4 = ((fs6) obj).h;
                if (ea1Var4 != null) {
                    ea1Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 1:
                if (!((nx0) obj).w) {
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
                    RectF rectF = cm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ul8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                jwa jwaVar = (jwa) obj;
                gd0 gd0Var = jwaVar.b;
                float f = gd0Var.getImageReceiver().A() ? 1.0f - gd0Var.getImageReceiver().l1 : 1.0f;
                jwaVar.d.setAlpha(f);
                jwaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                wtc wtcVar = (wtc) obj;
                ya2 ya2Var = wtcVar.a0;
                if (!wtcVar.J) {
                    super.onDraw(canvas);
                    break;
                } else {
                    ya2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    mob.h(wtcVar.b0, canvas, this.a, ya2Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                mgd mgdVar = (mgd) obj;
                ngd ngdVar = mgdVar.s;
                Object obj2 = mgdVar.h;
                if ((obj2 instanceof lhd) || (obj2 instanceof mhd)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, ngdVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), ngdVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), ngdVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, ngdVar.n);
                }
                if (mgdVar.e) {
                    ngdVar.r.setColor(j6c.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, cm.M(20.0f), ngdVar.r);
                    Drawable drawable = ngdVar.w;
                    drawable.setBounds(fr1.z(2, measuredWidth, drawable), fr1.y(2, measuredHeight, ngdVar.w), fr1.w(2, measuredWidth, ngdVar.w), fr1.j(2, measuredHeight, ngdVar.w));
                    ngdVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(240.0f), TLObject.FLAG_30));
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
                if (!((wtc) this.L).a0.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // xf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.K) {
            case 6:
                return drawable == ((uo6) this.L).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gd0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((hd0) this.L).invalidate();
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
                ((hd0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                ea1 ea1Var = ((mk1) obj).f;
                if (ea1Var != null) {
                    ea1Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                ea1 ea1Var2 = ((ic2) obj).f;
                if (ea1Var2 != null) {
                    ea1Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!vt5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                ea1 ea1Var3 = ((co5) obj).e;
                if (ea1Var3 != null) {
                    ea1Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                ea1 ea1Var4 = ((fs6) obj).h;
                if (ea1Var4 != null) {
                    ea1Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
