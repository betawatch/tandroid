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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jc0 extends af0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc0(ow0 ow0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = ow0Var;
        this.a = new ul(this, this, (byte) 1);
    }

    @Override // af0
    public final ImageReceiver c() {
        switch (this.H) {
            case 6:
                return new ul(this, this, (byte) 4);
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
                ((kc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                y81 y81Var = ((hj1) obj).h;
                if (y81Var != null) {
                    y81Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                y81 y81Var2 = ((ua2) obj).f;
                if (y81Var2 != null) {
                    y81Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!mm5.b(this)) {
                    super.invalidate();
                    ((x04) obj).f();
                    break;
                }
                break;
            case 5:
                y81 y81Var3 = ((sg5) obj).e;
                if (y81Var3 != null) {
                    y81Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                y81 y81Var4 = ((ek6) obj).h;
                if (y81Var4 != null) {
                    y81Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (!((ow0) obj).w) {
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
                    RectF rectF = ol.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((lb8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                oka okaVar = (oka) obj;
                jc0 jc0Var = okaVar.b;
                float f = jc0Var.getImageReceiver().B() ? 1.0f - jc0Var.getImageReceiver().i1 : 1.0f;
                okaVar.d.setAlpha(f);
                okaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                vgc vgcVar = (vgc) obj;
                o92 o92Var = vgcVar.U;
                if (!vgcVar.G) {
                    super.onDraw(canvas);
                    break;
                } else {
                    o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ncb.h(vgcVar.V, canvas, this.a, o92Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                p1d p1dVar = (p1d) obj;
                q1d q1dVar = p1dVar.s;
                Object obj2 = p1dVar.h;
                if ((obj2 instanceof o2d) || (obj2 instanceof p2d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, q1dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), q1dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), q1dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, q1dVar.n);
                }
                if (p1dVar.e) {
                    q1dVar.r.setColor(xtb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, ol.M(20.0f), q1dVar.r);
                    Drawable drawable = q1dVar.w;
                    drawable.setBounds(cq1.A(2, measuredWidth, drawable), cq1.y(2, measuredHeight, q1dVar.w), cq1.w(2, measuredWidth, q1dVar.w), cq1.i(2, measuredHeight, q1dVar.w));
                    q1dVar.w.draw(canvas);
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(240.0f), TLObject.FLAG_30));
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
                if (!((vgc) this.I).U.a(this, motionEvent)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // af0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                return drawable == ((ug6) this.I).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((kc0) this.I).invalidate();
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
                ((kc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                y81 y81Var = ((hj1) obj).h;
                if (y81Var != null) {
                    y81Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                y81 y81Var2 = ((ua2) obj).f;
                if (y81Var2 != null) {
                    y81Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!mm5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                y81 y81Var3 = ((sg5) obj).e;
                if (y81Var3 != null) {
                    y81Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                y81 y81Var4 = ((ek6) obj).h;
                if (y81Var4 != null) {
                    y81Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
