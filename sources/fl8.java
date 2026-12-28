// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fl8 extends vxa {
    public final lhe b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public jn f0;
    public boolean g0;
    public qh6 h0;
    public Layout i0;
    private Path j0;

    public fl8(Context context, dl8 dl8Var, lhe lheVar, final w7f w7fVar, final y7f y7fVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new jd6(this) { // from class: el8
            public final /* synthetic */ fl8 b;

            {
                this.b = this;
            }

            @Override // jd6
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = w7fVar;
                fl8 fl8Var = this.b;
                switch (b2) {
                    case 0:
                        ((w7f) obj).a(clickableSpan, fl8Var);
                        break;
                    default:
                        ((y7f) obj).a(clickableSpan, fl8Var, new hh8(fl8Var, (byte) 11));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new jd6(this) { // from class: el8
            public final /* synthetic */ fl8 b;

            {
                this.b = this;
            }

            @Override // jd6
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = y7fVar;
                fl8 fl8Var = this.b;
                switch (b22) {
                    case 0:
                        ((w7f) obj).a(clickableSpan, fl8Var);
                        break;
                    default:
                        ((y7f) obj).a(clickableSpan, fl8Var, new hh8(fl8Var, (byte) 11));
                        break;
                }
            }
        };
        this.b0 = lheVar;
        t1i.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(nqh.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new hq6(dl8Var, (byte) 22));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            Layout layout = getLayout();
            Path path = this.j0;
            if (path != null) {
                if (this.i0 != layout) {
                    path.rewind();
                }
                if (this.h0 == null) {
                    qh6 qh6Var = new qh6();
                    this.h0 = qh6Var;
                    qh6Var.m(this.j0);
                    this.h0.k(4.0f);
                    this.h0.h(aje.q1(0.3f, -1), aje.q1(0.1f, -1), aje.q1(0.2f, -1), aje.q1(0.7f, -1));
                    this.h0.setCallback(this);
                }
                this.h0.setBounds(0, 0, getWidth(), getHeight());
                this.h0.draw(canvas);
            } else {
                this.j0 = new Path();
            }
            if (layout != null) {
                float M = nm.M(16.0f);
                float M2 = nm.M(8.0f);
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
                    this.j0.addRect(getPaddingLeft() + lineLeft, getPaddingTop() + f, getPaddingLeft() + lineRight, getPaddingTop() + f3, Path.Direction.CW);
                    i++;
                    f = f3;
                }
            }
            this.i0 = layout;
            if (this.h0 == null) {
            }
            this.h0.setBounds(0, 0, getWidth(), getHeight());
            this.h0.draw(canvas);
        }
        if (this.g0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yv7.H2, 31);
        }
        if (this.c0 != null && this.d0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.c0.size(); i2++) {
                ba9 ba9Var = (ba9) this.c0.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.d0 ? nm.M(32.0f) : 0;
                getPaint();
                ba9Var.a(canvas, width + M3, -1);
            }
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        if (this.g0) {
            canvas.restore();
        }
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        canvas.clipRect(0.0f, getScrollY(), getWidth() - getPaddingRight(), (getScrollY() + getHeight()) - (getPaddingBottom() * 0.75f));
        nn.drawAnimatedEmojis(canvas, getLayout(), this.f0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nn.release(this, this.f0);
        this.c0 = fa9.g(null, this.c0);
    }

    @Override // vxa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        lhe lheVar = this.b0;
        if (lheVar != null && lheVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && lheVar.p0 == this) {
                lheVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            this.f0 = nn.update(0, this, this.f0, getLayout());
            this.c0 = fa9.g(getLayout(), this.c0);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((ea9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), ea9.class)).length > 0;
            this.d0 = z;
            t1i.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override // vxa, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = nn.update(0, this, this.f0, getLayout());
        this.c0 = fa9.g(getLayout(), this.c0);
    }

    public void setLoading(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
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
        return drawable == this.h0 || super.verifyDrawable(drawable);
    }
}
