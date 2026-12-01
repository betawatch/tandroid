// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hh8 extends rua {
    public final nrb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public cm c0;
    public boolean d0;
    public be6 e0;
    public Layout f0;
    private Path g0;

    public hh8(Context context, fh8 fh8Var, nrb nrbVar, final lhc lhcVar, final nhc nhcVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new s96(this) { // from class: gh8
            public final /* synthetic */ hh8 b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = lhcVar;
                hh8 hh8Var = this.b;
                switch (b2) {
                    case 0:
                        ((lhc) obj).a(clickableSpan, hh8Var);
                        break;
                    default:
                        ((nhc) obj).a(clickableSpan, hh8Var, new a78(hh8Var, (byte) 20));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new s96(this) { // from class: gh8
            public final /* synthetic */ hh8 b;

            {
                this.b = this;
            }

            @Override // s96
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = nhcVar;
                hh8 hh8Var = this.b;
                switch (b22) {
                    case 0:
                        ((lhc) obj).a(clickableSpan, hh8Var);
                        break;
                    default:
                        ((nhc) obj).a(clickableSpan, hh8Var, new a78(hh8Var, (byte) 20));
                        break;
                }
            }
        };
        this.V = nrbVar;
        i8f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(uxe.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new xu7(fh8Var, (byte) 15));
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
                    be6 be6Var = new be6();
                    this.e0 = be6Var;
                    be6Var.l(this.g0);
                    this.e0.j(4.0f);
                    this.e0.g(ctb.p1(0.3f, -1), ctb.p1(0.1f, -1), ctb.p1(0.2f, -1), ctb.p1(0.7f, -1));
                    this.e0.setCallback(this);
                }
                this.e0.setBounds(0, 0, getWidth(), getHeight());
                this.e0.draw(canvas);
            } else {
                this.g0 = new Path();
            }
            if (layout != null) {
                float M = gl.M(16.0f);
                float M2 = gl.M(8.0f);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), nr7.H2, 31);
        }
        if (this.W != null && this.a0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                d69 d69Var = (d69) this.W.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.a0 ? gl.M(32.0f) : 0;
                getPaint();
                d69Var.a(canvas, width + M3, -1);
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
        gm.drawAnimatedEmojis(canvas, getLayout(), this.c0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gm.release(this, this.c0);
        this.W = h69.g(null, this.W);
    }

    @Override // rua, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        nrb nrbVar = this.V;
        if (nrbVar != null && nrbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && nrbVar.p0 == this) {
                nrbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            this.c0 = gm.update(0, this, this.c0, getLayout());
            this.W = h69.g(getLayout(), this.W);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((g69[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), g69.class)).length > 0;
            this.a0 = z;
            i8f.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override // rua, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = gm.update(0, this, this.c0, getLayout());
        this.W = h69.g(getLayout(), this.W);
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
