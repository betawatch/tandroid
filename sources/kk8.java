// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kk8 extends xxa {
    public final uub V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public wm c0;
    public boolean d0;
    public pg6 e0;
    public Layout f0;
    private Path g0;

    public kk8(Context context, ik8 ik8Var, uub uubVar, final qkc qkcVar, final skc skcVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new gc6(this) { // from class: jk8
            public final /* synthetic */ kk8 b;

            {
                this.b = this;
            }

            @Override // gc6
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = qkcVar;
                kk8 kk8Var = this.b;
                switch (b2) {
                    case 0:
                        ((qkc) obj).a(clickableSpan, kk8Var);
                        break;
                    default:
                        ((skc) obj).a(clickableSpan, kk8Var, new w48(kk8Var, (byte) 29));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new gc6(this) { // from class: jk8
            public final /* synthetic */ kk8 b;

            {
                this.b = this;
            }

            @Override // gc6
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = skcVar;
                kk8 kk8Var = this.b;
                switch (b22) {
                    case 0:
                        ((qkc) obj).a(clickableSpan, kk8Var);
                        break;
                    default:
                        ((skc) obj).a(clickableSpan, kk8Var, new w48(kk8Var, (byte) 29));
                        break;
                }
            }
        };
        this.V = uubVar;
        sbf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(b1f.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new fb7(ik8Var, (byte) 19));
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
                    pg6 pg6Var = new pg6();
                    this.e0 = pg6Var;
                    pg6Var.l(this.g0);
                    this.e0.j(4.0f);
                    this.e0.g(jwb.r1(0.3f, -1), jwb.r1(0.1f, -1), jwb.r1(0.2f, -1), jwb.r1(0.7f, -1));
                    this.e0.setCallback(this);
                }
                this.e0.setBounds(0, 0, getWidth(), getHeight());
                this.e0.draw(canvas);
            } else {
                this.g0 = new Path();
            }
            if (layout != null) {
                float M = am.M(16.0f);
                float M2 = am.M(8.0f);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ru7.H2, 31);
        }
        if (this.W != null && this.a0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                l99 l99Var = (l99) this.W.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.a0 ? am.M(32.0f) : 0;
                getPaint();
                l99Var.a(canvas, width + M3, -1);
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
        an.drawAnimatedEmojis(canvas, getLayout(), this.c0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.release(this, this.c0);
        this.W = p99.g(null, this.W);
    }

    @Override // xxa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        uub uubVar = this.V;
        if (uubVar != null && uubVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && uubVar.p0 == this) {
                uubVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            this.c0 = an.update(0, this, this.c0, getLayout());
            this.W = p99.g(getLayout(), this.W);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((o99[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), o99.class)).length > 0;
            this.a0 = z;
            sbf.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override // xxa, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = an.update(0, this, this.c0, getLayout());
        this.W = p99.g(getLayout(), this.W);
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
