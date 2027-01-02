// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s3b extends View {
    public final d98 a;
    public boolean b;
    public final un c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public en f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public s3b(Context context, d98 d98Var) {
        super(context);
        this.c = new un(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = d98Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        en enVar = this.f;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        en enVar = this.f;
        if (enVar != null) {
            enVar.o(this);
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
            d98 d98Var = this.a;
            if (f < 1.0f) {
                Drawable drawable = d98Var.o;
                Drawable drawable2 = d98Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(jq7.d4);
                drawable2.draw(canvas);
            }
            if (f > 0.0f) {
                Drawable drawable3 = d98Var.p;
                Drawable drawable4 = d98Var.p;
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
        en enVar = this.f;
        ImageReceiver imageReceiver = this.d;
        ImageReceiver imageReceiver2 = enVar != null ? enVar.k : imageReceiver;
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

    public void setReaction(a69 a69Var) {
        String str;
        String str2;
        this.n = a69Var == null || ((str2 = a69Var.f) != null && str2.equals("❤"));
        if (a69Var == null || (str = a69Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        en enVar = this.f;
        if (enVar != null) {
            enVar.o(this);
        }
        this.f = null;
        if (a69Var != null) {
            if (a69Var.g != 0) {
                en enVar2 = new en(3, yhf.w0, a69Var.g);
                this.f = enVar2;
                if (this.s) {
                    enVar2.b(this);
                }
            } else {
                tfb tfbVar = (tfb) ut6.e0(yhf.w0).r.get(a69Var.f);
                if (tfbVar != null) {
                    this.d.b0(vo5.b(tfbVar.center_icon), "40_40_lastreactframe", iuh.e(tfbVar.static_icon, eve.U6, 1.0f, null), "webp", tfbVar, 1);
                }
            }
        }
        invalidate();
    }
}
