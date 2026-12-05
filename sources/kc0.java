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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                z81 z81Var = ((hj1) obj).h;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                super.invalidate();
                break;
            case 3:
                z81 z81Var2 = ((ua2) obj).f;
                if (z81Var2 != null) {
                    z81Var2.invalidate();
                }
                super.invalidate();
                break;
            case 4:
                if (!um5.b(this)) {
                    super.invalidate();
                    ((y04) obj).f();
                    break;
                }
                break;
            case 5:
                z81 z81Var3 = ((ah5) obj).e;
                if (z81Var3 != null) {
                    z81Var3.invalidate();
                }
                super.invalidate();
                break;
            case 7:
                z81 z81Var4 = ((pk6) obj).h;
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
                    ((tc8) obj).a(1.0f, canvas, rectF, true);
                }
                super.onDraw(canvas);
                break;
            case 9:
                vla vlaVar = (vla) obj;
                kc0 kc0Var = vlaVar.b;
                float f = kc0Var.getImageReceiver().B() ? 1.0f - kc0Var.getImageReceiver().i1 : 1.0f;
                vlaVar.d.setAlpha(f);
                vlaVar.a.setAlpha(f);
                super.onDraw(canvas);
                break;
            case 10:
                kic kicVar = (kic) obj;
                o92 o92Var = kicVar.U;
                if (!kicVar.G) {
                    super.onDraw(canvas);
                    break;
                } else {
                    o92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    deb.h(kicVar.V, canvas, this.a, o92Var);
                    break;
                }
            case 11:
                super.onDraw(canvas);
                f3d f3dVar = (f3d) obj;
                g3d g3dVar = f3dVar.s;
                Object obj2 = f3dVar.h;
                if ((obj2 instanceof d4d) || (obj2 instanceof e4d)) {
                    canvas.drawLine(1.0f, 0.0f, getMeasuredWidth() - 1, 0.0f, g3dVar.n);
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getMeasuredHeight(), g3dVar.n);
                    canvas.drawLine(getMeasuredWidth() - 1, 0.0f, getMeasuredWidth() - 1, getMeasuredHeight(), g3dVar.n);
                    canvas.drawLine(1.0f, getMeasuredHeight() - 1, getMeasuredWidth() - 1, getMeasuredHeight() - 1, g3dVar.n);
                }
                if (f3dVar.e) {
                    g3dVar.r.setColor(lvb.b0);
                    int measuredWidth = getMeasuredWidth() / 2;
                    int measuredHeight = getMeasuredHeight() / 2;
                    canvas.drawCircle(measuredWidth, measuredHeight, pl.M(20.0f), g3dVar.r);
                    Drawable drawable = g3dVar.w;
                    drawable.setBounds(cq1.A(2, measuredWidth, drawable), cq1.z(2, measuredHeight, g3dVar.w), cq1.x(2, measuredWidth, g3dVar.w), cq1.j(2, measuredHeight, g3dVar.w));
                    g3dVar.w.draw(canvas);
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
                if (!((kic) this.I).U.a(this, motionEvent)) {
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
                return drawable == ((fh6) this.I).n || super.verifyDrawable(drawable);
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
                z81 z81Var = ((hj1) obj).h;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 3:
                z81 z81Var2 = ((ua2) obj).f;
                if (z81Var2 != null) {
                    z81Var2.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 4:
                if (!um5.b(this)) {
                    super.invalidate(i, i2, i3, i4);
                    break;
                }
                break;
            case 5:
                z81 z81Var3 = ((ah5) obj).e;
                if (z81Var3 != null) {
                    z81Var3.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
            case 7:
                z81 z81Var4 = ((pk6) obj).h;
                if (z81Var4 != null) {
                    z81Var4.invalidate();
                }
                super.invalidate(i, i2, i3, i4);
                break;
        }
    }
}
