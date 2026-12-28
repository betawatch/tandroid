// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class heb extends View {
    public final ze8 a;
    public boolean b;
    public final sn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public cn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public heb(Context context, ze8 ze8Var) {
        super(context);
        this.c = new sn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = ze8Var;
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
            ze8 ze8Var = this.a;
            if (f < 1.0f) {
                Drawable drawable = ze8Var.o;
                Drawable drawable2 = ze8Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(yv7.d4);
                drawable2.draw(canvas);
            }
            if (f > 0.0f) {
                Drawable drawable3 = ze8Var.p;
                Drawable drawable4 = ze8Var.p;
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

    public void setReaction(id9 id9Var) {
        String str;
        String str2;
        this.n = id9Var == null || ((str2 = id9Var.f) != null && str2.equals("❤"));
        if (id9Var == null || (str = id9Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        cn cnVar = this.f;
        if (cnVar != null) {
            cnVar.o(this);
        }
        this.f = null;
        if (id9Var != null) {
            if (id9Var.g != 0) {
                cn cnVar2 = new cn(3, b6f.w0, id9Var.g);
                this.f = cnVar2;
                if (this.s) {
                    cnVar2.b(this);
                }
            } else {
                dqb dqbVar = (dqb) sy6.e0(b6f.w0).r.get(id9Var.f);
                if (dqbVar != null) {
                    this.d.b0(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", at3.f(dqbVar.static_icon, aje.U6, 1.0f, null), "webp", dqbVar, 1);
                }
            }
        }
        invalidate();
    }
}
