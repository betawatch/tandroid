// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class acb extends View {
    public final lb8 a;
    public boolean b;
    public final tm c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public dm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public acb(Context context, lb8 lb8Var) {
        super(context);
        this.c = new tm(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = lb8Var;
        imageReceiver.A1 = true;
        imageReceiver.y = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.e.I();
        this.s = true;
        dm dmVar = this.f;
        if (dmVar != null) {
            dmVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.e.K();
        this.s = false;
        dm dmVar = this.f;
        if (dmVar != null) {
            dmVar.o(this);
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
            float e = this.c.e(false, this.b ? 1.0f : 0.0f);
            lb8 lb8Var = this.a;
            if (e < 1.0f) {
                Drawable drawable = lb8Var.o;
                Drawable drawable2 = lb8Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(ds7.d4);
                drawable2.draw(canvas);
            }
            if (e > 0.0f) {
                Drawable drawable3 = lb8Var.p;
                Drawable drawable4 = lb8Var.p;
                drawable3.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable4.setAlpha((int) (e * 255.0f));
                drawable4.draw(canvas);
                return;
            }
            return;
        }
        if (!this.h) {
            return;
        }
        dm dmVar = this.f;
        ImageReceiver imageReceiver = this.d;
        ImageReceiver imageReceiver2 = dmVar != null ? dmVar.k : imageReceiver;
        if (this.r) {
            ImageReceiver imageReceiver3 = this.e;
            if (imageReceiver3.n() != null) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                float f = measuredWidth / 2.0f;
                float f2 = measuredWidth << 1;
                imageReceiver3.i0(getPaddingLeft() - f, getPaddingTop() - f, f2, f2);
                if (imageReceiver3.y() != null && imageReceiver3.y().w()) {
                    this.r = false;
                    imageReceiver.l1 = (byte) 0;
                }
                imageReceiver2 = imageReceiver3;
                if (imageReceiver2 == null) {
                    imageReceiver2.h(canvas, null);
                    return;
                }
                return;
            }
        }
        if (imageReceiver2 != null) {
            imageReceiver2.i0(getPaddingLeft(), getPaddingTop(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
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

    public void setReaction(ea9 ea9Var) {
        String str;
        String str2;
        this.n = ea9Var == null || ((str2 = ea9Var.f) != null && str2.equals("❤"));
        if (ea9Var == null || (str = ea9Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        dm dmVar = this.f;
        if (dmVar != null) {
            dmVar.o(this);
        }
        this.f = null;
        if (ea9Var != null) {
            if (ea9Var.g != 0) {
                dm dmVar2 = new dm(3, xgc.t0, ea9Var.g);
                this.f = dmVar2;
                if (this.s) {
                    dmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(xgc.t0).r.get(ea9Var.f);
                if (tL_availableReaction != null) {
                    this.d.d0(cr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", mr3.f(tL_availableReaction.static_icon, wtb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
