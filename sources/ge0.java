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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ge0 extends yg0 {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge0(ly0 ly0Var, Context context) {
        super(context);
        this.K = (byte) 1;
        this.L = ly0Var;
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
                cb1 cb1Var = ((jl1) obj).f;
                if (cb1Var != null) {
                    cb1Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                cb1 cb1Var2 = ((id2) obj).f;
                if (cb1Var2 != null) {
                    cb1Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!yu5.b(this)) {
                    super.invalidate();
                    ((v54) obj).f();
                    break;
                }
                break;
            case 5:
                cb1 cb1Var3 = ((fp5) obj).e;
                if (cb1Var3 != null) {
                    cb1Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                cb1 cb1Var4 = ((nt6) obj).h;
                if (cb1Var4 != null) {
                    cb1Var4.invalidate();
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
                if (!((ly0) obj).w) {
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
                    ((gm8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                zwa zwaVar = (zwa) obj;
                ge0 ge0Var = zwaVar.b;
                float f = ge0Var.getImageReceiver().A() ? 1.0f - ge0Var.getImageReceiver().l1 : 1.0f;
                zwaVar.d.setAlpha(f);
                zwaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                vuc vucVar = (vuc) obj;
                xb2 xb2Var = vucVar.a0;
                if (!vucVar.J) {
                    super.onDraw(canvas);
                    break;
                } else {
                    xb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    lpb.h(vucVar.b0, canvas, this.a, xb2Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                rhd rhdVar = (rhd) obj;
                shd shdVar = rhdVar.s;
                Object obj2 = rhdVar.h;
                if ((obj2 instanceof qid) || (obj2 instanceof rid)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, shdVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), shdVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), shdVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, shdVar.n);
                }
                if (rhdVar.e) {
                    shdVar.r.setColor(d7c.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, cn.M(20.0f), shdVar.r);
                    Drawable drawable = shdVar.w;
                    drawable.setBounds(bs1.z(2, measuredWidth, drawable), bs1.y(2, measuredHeight, shdVar.w), bs1.w(2, measuredWidth, shdVar.w), bs1.j(2, measuredHeight, shdVar.w));
                    shdVar.w.draw(canvas);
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
                if (!((vuc) this.L).a0.a(this, motionEvent)) {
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
                return drawable == ((aq6) this.L).n || super.verifyDrawable(drawable);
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
                cb1 cb1Var = ((jl1) obj).f;
                if (cb1Var != null) {
                    cb1Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                cb1 cb1Var2 = ((id2) obj).f;
                if (cb1Var2 != null) {
                    cb1Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!yu5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                cb1 cb1Var3 = ((fp5) obj).e;
                if (cb1Var3 != null) {
                    cb1Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                cb1 cb1Var4 = ((nt6) obj).h;
                if (cb1Var4 != null) {
                    cb1Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
