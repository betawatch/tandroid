// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class cib extends View {
    public final tg8 a;
    public boolean b;
    public final gn c;
    public final ImageReceiver d;
    public final ImageReceiver e;
    public qm f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;

    public cib(Context context, tg8 tg8Var) {
        super(context);
        this.c = new gn(this);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        this.e = new ImageReceiver(this);
        this.h = true;
        this.a = tg8Var;
        imageReceiver.z1 = true;
        imageReceiver.y = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.e.H();
        this.s = true;
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.e.J();
        this.s = false;
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.o(this);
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
            tg8 tg8Var = this.a;
            if (f < 1.0f) {
                Drawable drawable = tg8Var.o;
                Drawable drawable2 = tg8Var.o;
                drawable.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
                drawable2.setAlpha(xw7.d4);
                drawable2.draw(canvas);
            }
            if (f > 0.0f) {
                Drawable drawable3 = tg8Var.p;
                Drawable drawable4 = tg8Var.p;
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
        qm qmVar = this.f;
        ImageReceiver imageReceiver = this.d;
        ImageReceiver imageReceiver2 = qmVar != null ? qmVar.k : imageReceiver;
        if (this.r) {
            ImageReceiver imageReceiver3 = this.e;
            if (imageReceiver3.m() != null) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                float f2 = measuredWidth / 2.0f;
                float f3 = measuredWidth << 1;
                imageReceiver3.g0(getPaddingLeft() - f2, getPaddingTop() - f2, f3, f3);
                if (imageReceiver3.x() != null && imageReceiver3.x().w()) {
                    this.r = false;
                    imageReceiver.k1 = (byte) 0;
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

    public void setReaction(vf9 vf9Var) {
        String str;
        String str2;
        this.n = vf9Var == null || ((str2 = vf9Var.f) != null && str2.equals("❤"));
        if (vf9Var == null || (str = vf9Var.f) == null || !str.equals("❤")) {
            this.b = false;
        } else {
            this.b = true;
        }
        qm qmVar = this.f;
        if (qmVar != null) {
            qmVar.o(this);
        }
        this.f = null;
        if (vf9Var != null) {
            if (vf9Var.g != 0) {
                qm qmVar2 = new qm(3, znc.t0, vf9Var.g);
                this.f = qmVar2;
                if (this.s) {
                    qmVar2.b(this);
                }
            } else {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(znc.t0).r.get(vf9Var.f);
                if (tL_availableReaction != null) {
                    this.d.b0(gu5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", os3.f(tL_availableReaction.static_icon, p0c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            }
        }
        invalidate();
    }
}
