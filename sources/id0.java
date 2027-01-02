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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class id0 extends vf0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id0(sw0 sw0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = sw0Var;
        this.a = new vm(this, this, (byte) 1);
    }

    @Override // vf0
    public final ImageReceiver d() {
        switch (this.K) {
            case 6:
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
                ((jd0) obj).invalidate();
                break;
            case 1:
            case 4:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                c91 c91Var = ((xi1) obj).f;
                if (c91Var != null) {
                    c91Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                c91 c91Var2 = ((b92) obj).f;
                if (c91Var2 != null) {
                    c91Var2.invalidate();
                }
                super.invalidate();
                break;
            case 5:
                c91 c91Var3 = ((ue5) obj).e;
                if (c91Var3 != null) {
                    c91Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                c91 c91Var4 = ((bi6) obj).h;
                if (c91Var4 != null) {
                    c91Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // vf0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.K;
        Object obj = this.L;
        switch (b) {
            case 1:
                if (!((sw0) obj).w) {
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
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            default:
                super.onDraw(canvas);
                break;
            case 4:
                super.onDraw(canvas);
                b24 b24Var = (b24) obj;
                d24 d24Var = b24Var.d;
                boolean z = b24Var.c;
                if (!z) {
                    if (ut6.e0(d24Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((vzc) getTag()).set.id)) && d24Var.w1 != null) {
                        canvas.drawCircle(canvas.getWidth() - pm.M(8.0f), pm.M(14.0f), pm.M(3.0f), d24Var.w1);
                        break;
                    }
                }
                break;
            case 8:
                if (this.a.U0) {
                    RectF rectF = pm.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((c98) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                aea aeaVar = (aea) obj;
                id0 id0Var = aeaVar.b;
                float f = id0Var.getImageReceiver().A() ? 1.0f - id0Var.getImageReceiver().l1 : 1.0f;
                aeaVar.d.setAlpha(f);
                aeaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                vhf vhfVar = (vhf) obj;
                t72 t72Var = vhfVar.a0;
                if (!vhfVar.J) {
                    super.onDraw(canvas);
                    break;
                } else {
                    t72Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    c4b.h(vhfVar.b0, canvas, this.a, t72Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                e4g e4gVar = (e4g) obj;
                f4g f4gVar = e4gVar.s;
                Object obj2 = e4gVar.h;
                if ((obj2 instanceof b5g) || (obj2 instanceof c5g)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, f4gVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), f4gVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), f4gVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, f4gVar.n);
                }
                if (e4gVar.e) {
                    f4gVar.r.setColor(eve.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, pm.M(20.0f), f4gVar.r);
                    Drawable drawable = f4gVar.w;
                    drawable.setBounds(op1.z(2, measuredWidth, drawable), op1.y(2, measuredHeight, f4gVar.w), op1.w(2, measuredWidth, f4gVar.w), op1.j(2, measuredHeight, f4gVar.w));
                    f4gVar.w.draw(canvas);
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.K) {
            case 6:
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
            case 10:
                if (!((vhf) this.L).a0.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // vf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.K) {
            case 6:
                return drawable == ((pe6) this.L).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ id0(byte b, Context context, Object obj) {
        super(context);
        this.K = b;
        this.L = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.K) {
            case 0:
                super.invalidate(rect);
                ((jd0) this.L).invalidate();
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
                ((jd0) obj).invalidate();
                break;
            case 1:
            case 4:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                c91 c91Var = ((xi1) obj).f;
                if (c91Var != null) {
                    c91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                c91 c91Var2 = ((b92) obj).f;
                if (c91Var2 != null) {
                    c91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 5:
                c91 c91Var3 = ((ue5) obj).e;
                if (c91Var3 != null) {
                    c91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                c91 c91Var4 = ((bi6) obj).h;
                if (c91Var4 != null) {
                    c91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
