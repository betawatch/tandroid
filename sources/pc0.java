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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pc0 extends gf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc0(uw0 uw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = uw0Var;
        this.a = new am(this, this, (byte) 1);
    }

    @Override // gf0
    public final ImageReceiver d() {
        switch (this.H) {
            case 6:
                return new am(this, this, (byte) 4);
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
                ((qc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                e91 e91Var = ((nj1) obj).h;
                if (e91Var != null) {
                    e91Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                e91 e91Var2 = ((za2) obj).f;
                if (e91Var2 != null) {
                    e91Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!an5.b(this)) {
                    super.invalidate();
                    ((c14) obj).f();
                    break;
                }
                break;
            case 5:
                e91 e91Var3 = ((gh5) obj).e;
                if (e91Var3 != null) {
                    e91Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                e91 e91Var4 = ((uk6) obj).h;
                if (e91Var4 != null) {
                    e91Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (!((uw0) obj).w) {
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
                    RectF rectF = ul.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((ad8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                hma hmaVar = (hma) obj;
                pc0 pc0Var = hmaVar.b;
                float f = pc0Var.getImageReceiver().B() ? 1.0f - pc0Var.getImageReceiver().i1 : 1.0f;
                hmaVar.d.setAlpha(f);
                hmaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                ric ricVar = (ric) obj;
                t92 t92Var = ricVar.U;
                if (!ricVar.G) {
                    super.onDraw(canvas);
                    break;
                } else {
                    t92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    meb.h(ricVar.V, canvas, this.a, t92Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                m3d m3dVar = (m3d) obj;
                n3d n3dVar = m3dVar.s;
                Object obj2 = m3dVar.h;
                if ((obj2 instanceof k4d) || (obj2 instanceof l4d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, n3dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), n3dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), n3dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, n3dVar.n);
                }
                if (m3dVar.e) {
                    n3dVar.r.setColor(svb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, ul.M(20.0f), n3dVar.r);
                    Drawable drawable = n3dVar.w;
                    drawable.setBounds(iq1.A(2, measuredWidth, drawable), iq1.z(2, measuredHeight, n3dVar.w), iq1.x(2, measuredWidth, n3dVar.w), iq1.k(2, measuredHeight, n3dVar.w));
                    n3dVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(240.0f), TLObject.FLAG_30));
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
                if (!((ric) this.I).U.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // gf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                return drawable == ((kh6) this.I).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((qc0) this.I).invalidate();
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
                ((qc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                e91 e91Var = ((nj1) obj).h;
                if (e91Var != null) {
                    e91Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                e91 e91Var2 = ((za2) obj).f;
                if (e91Var2 != null) {
                    e91Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!an5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                e91 e91Var3 = ((gh5) obj).e;
                if (e91Var3 != null) {
                    e91Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                e91 e91Var4 = ((uk6) obj).h;
                if (e91Var4 != null) {
                    e91Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
