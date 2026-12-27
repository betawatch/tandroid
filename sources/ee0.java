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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                ya1 ya1Var = ((fl1) obj).f;
                if (ya1Var != null) {
                    ya1Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                ya1 ya1Var2 = ((cd2) obj).f;
                if (ya1Var2 != null) {
                    ya1Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!tu5.b(this)) {
                    super.invalidate();
                    ((r54) obj).f();
                    break;
                }
                break;
            case 5:
                ya1 ya1Var3 = ((ap5) obj).e;
                if (ya1Var3 != null) {
                    ya1Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                ya1 ya1Var4 = ((jt6) obj).h;
                if (ya1Var4 != null) {
                    ya1Var4.invalidate();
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
                    ((cn8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                rxa rxaVar = (rxa) obj;
                ee0 ee0Var = rxaVar.b;
                float f = ee0Var.getImageReceiver().A() ? 1.0f - ee0Var.getImageReceiver().l1 : 1.0f;
                rxaVar.d.setAlpha(f);
                rxaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                jfe jfeVar = (jfe) obj;
                rb2 rb2Var = jfeVar.a0;
                if (!jfeVar.J) {
                    super.onDraw(canvas);
                    break;
                } else {
                    rb2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    dqb.h(jfeVar.b0, canvas, this.a, rb2Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                i2f i2fVar = (i2f) obj;
                j2f j2fVar = i2fVar.s;
                Object obj2 = i2fVar.h;
                if ((obj2 instanceof g3f) || (obj2 instanceof h3f)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, j2fVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), j2fVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), j2fVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, j2fVar.n);
                }
                if (i2fVar.e) {
                    j2fVar.r.setColor(ord.Z);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, an.M(20.0f), j2fVar.r);
                    Drawable drawable = j2fVar.w;
                    drawable.setBounds(xr1.z(2, measuredWidth, drawable), xr1.y(2, measuredHeight, j2fVar.w), xr1.w(2, measuredWidth, j2fVar.w), xr1.j(2, measuredHeight, j2fVar.w));
                    j2fVar.w.draw(canvas);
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
                if (!((jfe) this.L).a0.a(this, motionEvent)) {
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
                return drawable == ((wp6) this.L).n || super.verifyDrawable(drawable);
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
                ya1 ya1Var = ((fl1) obj).f;
                if (ya1Var != null) {
                    ya1Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                ya1 ya1Var2 = ((cd2) obj).f;
                if (ya1Var2 != null) {
                    ya1Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!tu5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                ya1 ya1Var3 = ((ap5) obj).e;
                if (ya1Var3 != null) {
                    ya1Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                ya1 ya1Var4 = ((jt6) obj).h;
                if (ya1Var4 != null) {
                    ya1Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
