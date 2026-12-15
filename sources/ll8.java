// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ll8 extends hza {
    public final hwb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public xm c0;
    public boolean d0;
    public lh6 e0;
    public Layout f0;
    private Path g0;

    public ll8(Context context, jl8 jl8Var, hwb hwbVar, final jmc jmcVar, final lmc lmcVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new cd6(this) { // from class: kl8
            public final /* synthetic */ ll8 b;

            {
                this.b = this;
            }

            @Override // cd6
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = jmcVar;
                ll8 ll8Var = this.b;
                switch (b2) {
                    case 0:
                        ((jmc) obj).a(clickableSpan, ll8Var);
                        break;
                    default:
                        ((lmc) obj).a(clickableSpan, ll8Var, new dl8(ll8Var, (byte) 1));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new cd6(this) { // from class: kl8
            public final /* synthetic */ ll8 b;

            {
                this.b = this;
            }

            @Override // cd6
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = lmcVar;
                ll8 ll8Var = this.b;
                switch (b22) {
                    case 0:
                        ((jmc) obj).a(clickableSpan, ll8Var);
                        break;
                    default:
                        ((lmc) obj).a(clickableSpan, ll8Var, new dl8(ll8Var, (byte) 1));
                        break;
                }
            }
        };
        this.V = hwbVar;
        mdf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(x2f.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new zb7(jl8Var, (byte) 19));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            Layout layout = getLayout();
            Path path = this.g0;
            if (path != null) {
                if (this.f0 != layout) {
                    path.rewind();
                }
                if (this.e0 == null) {
                    lh6 lh6Var = new lh6();
                    this.e0 = lh6Var;
                    lh6Var.m(this.g0);
                    this.e0.k(4.0f);
                    this.e0.h(vxb.p1(0.3f, -1), vxb.p1(0.1f, -1), vxb.p1(0.2f, -1), vxb.p1(0.7f, -1));
                    this.e0.setCallback(this);
                }
                this.e0.setBounds(0, 0, getWidth(), getHeight());
                this.e0.draw(canvas);
            } else {
                this.g0 = new Path();
            }
            if (layout != null) {
                float M = bm.M(16.0f);
                float M2 = bm.M(8.0f);
                float f = 0.0f;
                int i = 0;
                while (i < layout.getLineCount()) {
                    float f2 = M / 3.0f;
                    float lineLeft = layout.getLineLeft(i) - f2;
                    float lineRight = layout.getLineRight(i) + f2;
                    if (i == 0) {
                        f = layout.getLineTop(i) - (M2 / 3.0f);
                    }
                    float lineBottom = layout.getLineBottom(i);
                    float f3 = i >= layout.getLineCount() + (-1) ? (M2 / 3.0f) + lineBottom : lineBottom;
                    this.g0.addRect(getPaddingLeft() + lineLeft, getPaddingTop() + f, getPaddingLeft() + lineRight, getPaddingTop() + f3, Path.Direction.CW);
                    i++;
                    f = f3;
                }
            }
            this.f0 = layout;
            if (this.e0 == null) {
            }
            this.e0.setBounds(0, 0, getWidth(), getHeight());
            this.e0.draw(canvas);
        }
        if (this.d0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ov7.H2, 31);
        }
        if (this.W != null && this.a0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                ma9 ma9Var = (ma9) this.W.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.a0 ? bm.M(32.0f) : 0;
                getPaint();
                ma9Var.a(canvas, width + M3, -1);
            }
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (this.d0) {
            canvas.restore();
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        canvas.clipRect(0.0f, getScrollY(), getWidth() - getPaddingRight(), (getScrollY() + getHeight()) - (getPaddingBottom() * 0.75f));
        bn.drawAnimatedEmojis(canvas, getLayout(), this.c0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bn.release(this, this.c0);
        this.W = qa9.g(null, this.W);
    }

    @Override // hza, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        hwb hwbVar = this.V;
        if (hwbVar != null && hwbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && hwbVar.p0 == this) {
                hwbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            this.c0 = bn.update(0, this, this.c0, getLayout());
            this.W = qa9.g(getLayout(), this.W);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((pa9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), pa9.class)).length > 0;
            this.a0 = z;
            mdf.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override // hza, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = bn.update(0, this, this.c0, getLayout());
        this.W = qa9.g(getLayout(), this.W);
    }

    public void setLoading(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        invalidate();
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean z2 = z != isPressed();
        super.setPressed(z);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.e0 || super.verifyDrawable(drawable);
    }
}
