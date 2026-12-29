// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bgb extends View {
    public final rg8 a;
    public boolean b;
    public final sn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public cn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public bgb(Context context, rg8 rg8Var) {
        super(context);
        this.c = new sn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = rg8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        cn cnVar = this.f;
        if (cnVar != null) {
            cnVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        cn cnVar = this.f;
        if (cnVar != null) {
            cnVar.o(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        if (this.n) {
            float f = this.c.f(false, this.b ? 1.0f : 0.0f);
            rg8 rg8Var = this.a;
            if (f < 1.0f) {
                Drawable drawable = rg8Var.o;
                Drawable drawable2 = rg8Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(ex7.d4);
                drawable2.draw(canvas);
            }
            if (f > 0.0f) {
                Drawable drawable3 = rg8Var.p;
                Drawable drawable4 = rg8Var.p;
                drawable3.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable4.setAlpha((int) (f * 255.0f));
                drawable4.draw(canvas);
                return;
            }
            return;
        }
        if (!this.h) {
            return;
        }
        cn cnVar = this.f;
        ImageReceiver imageReceiver = this.d;
        ImageReceiver imageReceiver2 = cnVar != null ? cnVar.k : imageReceiver;
        if (this.r) {
            ImageReceiver imageReceiver3 = this.e;
            if (imageReceiver3.m() != null) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                float f2 = measuredWidth / 2.0f;
                float f3 = measuredWidth << 1;
                imageReceiver3.g0(getPaddingLeft() - f2, getPaddingTop() - f2, f3, f3);
                if (imageReceiver3.x() != null && imageReceiver3.x().w()) {
                    this.r = false;
                    imageReceiver.n1 = (byte) 0;
                }
                imageReceiver2 = imageReceiver3;
                if (imageReceiver2 == null) {
                    imageReceiver2.g(canvas);
                    return;
                }
                return;
            }
        }
        if (imageReceiver2 != null) {
            imageReceiver2.g0(getPaddingLeft(), getPaddingTop(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        }
        if (imageReceiver2 == null) {
        }
    }

    public void setAllowDrawReaction(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        invalidate();
    }

    public void setReaction(af9 af9Var) {
        String str;
        String str2;
        this.n = af9Var == null || ((str2 = af9Var.f) != null && str2.equals("❤"));
        if (af9Var == null || (str = af9Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        cn cnVar = this.f;
        if (cnVar != null) {
            cnVar.o(this);
        }
        this.f = null;
        if (af9Var != null) {
            if (af9Var.g != 0) {
                cn cnVar2 = new cn(3, t9f.w0, af9Var.g);
                this.f = cnVar2;
                if (this.s) {
                    cnVar2.b(this);
                }
            } else {
                lsb lsbVar = (lsb) zz6.e0(t9f.w0).r.get(af9Var.f);
                if (lsbVar != null) {
                    this.d.b0(au5.b(lsbVar.center_icon), "40_40_lastreactframe", bt3.f(lsbVar.static_icon, yle.U6, 1.0f, null), "webp", lsbVar, 1);
                }
            }
        }
        invalidate();
    }
}
