// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rob extends View {
    public final dm8 a;
    public boolean b;
    public final go c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public pn f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public rob(Context context, dm8 dm8Var) {
        super(context);
        this.c = new go(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = dm8Var;
        imageReceiver.C1 = true;
        imageReceiver.y = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        pn pnVar = this.f;
        if (pnVar != null) {
            pnVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        pn pnVar = this.f;
        if (pnVar != null) {
            pnVar.o(this);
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
            dm8 dm8Var = this.a;
            if (f < 1.0f) {
                Drawable drawable = dm8Var.o;
                Drawable drawable2 = dm8Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(q28.d4);
                drawable2.draw(canvas);
            }
            if (f > 0.0f) {
                Drawable drawable3 = dm8Var.p;
                Drawable drawable4 = dm8Var.p;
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
        pn pnVar = this.f;
        ImageReceiver imageReceiver = this.d;
        ImageReceiver imageReceiver2 = pnVar != null ? pnVar.k : imageReceiver;
        if (this.r) {
            ImageReceiver imageReceiver3 = this.e;
            if (imageReceiver3.m() != null) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                float f2 = measuredWidth / 2.0f;
                float f3 = measuredWidth << 1;
                imageReceiver3.h0(getPaddingLeft() - f2, getPaddingTop() - f2, f3, f3);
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
            imageReceiver2.h0(getPaddingLeft(), getPaddingTop(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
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

    public void setReaction(kl9 kl9Var) {
        String str;
        String str2;
        this.n = kl9Var == null || ((str2 = kl9Var.f) != null && str2.equals("❤"));
        if (kl9Var == null || (str = kl9Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        pn pnVar = this.f;
        if (pnVar != null) {
            pnVar.o(this);
        }
        this.f = null;
        if (kl9Var != null) {
            if (kl9Var.g != 0) {
                pn pnVar2 = new pn(3, aee.w0, kl9Var.g);
                this.f = pnVar2;
                if (this.s) {
                    pnVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(aee.w0).r.get(kl9Var.f);
                if (tL_availableReaction != null) {
                    this.d.c0(mz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", aw3.f(tL_availableReaction.static_icon, fqd.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
