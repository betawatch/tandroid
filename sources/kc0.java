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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kc0 extends bf0 {
    public final /* synthetic */ byte H;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc0(pw0 pw0Var, Context context) {
        super(context);
        this.H = (byte) 1;
        this.I = pw0Var;
        this.a = new vl(this, this, (byte) 1);
    }

    @Override // bf0
    public final ImageReceiver c() {
        switch (this.H) {
            case 6:
                return new vl(this, this, (byte) 4);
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
                ((lc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate();
                break;
            case 2:
                z81 z81Var = ((ij1) obj).h;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                z81 z81Var2 = ((va2) obj).f;
                if (z81Var2 != null) {
                    z81Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!nm5.b(this)) {
                    super.invalidate();
                    ((y04) obj).f();
                    break;
                }
                break;
            case 5:
                z81 z81Var3 = ((tg5) obj).e;
                if (z81Var3 != null) {
                    z81Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                z81 z81Var4 = ((fk6) obj).h;
                if (z81Var4 != null) {
                    z81Var4.invalidate();
                }
                super.invalidate();
                break;
        }
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 1:
                if (!((pw0) obj).w) {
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
                    RectF rectF = pl.P;
                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ((lb8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                oka okaVar = (oka) obj;
                kc0 kc0Var = okaVar.b;
                float f = kc0Var.getImageReceiver().B() ? 1.0f - kc0Var.getImageReceiver().i1 : 1.0f;
                okaVar.d.setAlpha(f);
                okaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                vgc vgcVar = (vgc) obj;
                p92 p92Var = vgcVar.U;
                if (!vgcVar.G) {
                    super.onDraw(canvas);
                    break;
                } else {
                    p92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    ocb.h(vgcVar.V, canvas, this.a, p92Var);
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
                    q1dVar.r.setColor(wtb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, pl.M(20.0f), q1dVar.r);
                    Drawable drawable = q1dVar.w;
                    drawable.setBounds(dq1.A(2, measuredWidth, drawable), dq1.y(2, measuredHeight, q1dVar.w), dq1.w(2, measuredWidth, q1dVar.w), dq1.j(2, measuredHeight, q1dVar.w));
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
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(240.0f), TLObject.FLAG_30));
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

    @Override // bf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.H) {
            case 6:
                return drawable == ((vg6) this.I).n || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kc0(byte b, Context context, Object obj) {
        super(context);
        this.H = b;
        this.I = obj;
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        switch (this.H) {
            case 0:
                super.invalidate(rect);
                ((lc0) this.I).invalidate();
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
                ((lc0) obj).invalidate();
                break;
            case 1:
            case 6:
            default:
                super.invalidate(i, i2, i3, i4);
                break;
            case 2:
                z81 z81Var = ((ij1) obj).h;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                z81 z81Var2 = ((va2) obj).f;
                if (z81Var2 != null) {
                    z81Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!nm5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                z81 z81Var3 = ((tg5) obj).e;
                if (z81Var3 != null) {
                    z81Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                z81 z81Var4 = ((fk6) obj).h;
                if (z81Var4 != null) {
                    z81Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
