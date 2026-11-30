// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dg8 extends nta {
    public final hqb V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public dm c0;
    public boolean d0;
    public dd6 e0;
    public Layout f0;
    private Path g0;

    public dg8(Context context, bg8 bg8Var, hqb hqbVar, final ggc ggcVar, final igc igcVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new u86(this) { // from class: cg8
            public final /* synthetic */ dg8 b;

            {
                this.b = this;
            }

            @Override // u86
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = ggcVar;
                dg8 dg8Var = this.b;
                switch (b2) {
                    case 0:
                        ((ggc) obj).a(clickableSpan, dg8Var);
                        break;
                    default:
                        ((igc) obj).a(clickableSpan, dg8Var, new a68(dg8Var, (byte) 19));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new u86(this) { // from class: cg8
            public final /* synthetic */ dg8 b;

            {
                this.b = this;
            }

            @Override // u86
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = igcVar;
                dg8 dg8Var = this.b;
                switch (b22) {
                    case 0:
                        ((ggc) obj).a(clickableSpan, dg8Var);
                        break;
                    default:
                        ((igc) obj).a(clickableSpan, dg8Var, new a68(dg8Var, (byte) 19));
                        break;
                }
            }
        };
        this.V = hqbVar;
        d7f.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(rwe.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new tt7(bg8Var, (byte) 15));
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
                    dd6 dd6Var = new dd6();
                    this.e0 = dd6Var;
                    dd6Var.l(this.g0);
                    this.e0.j(4.0f);
                    this.e0.g(xrb.p1(0.3f, -1), xrb.p1(0.1f, -1), xrb.p1(0.2f, -1), xrb.p1(0.7f, -1));
                    this.e0.setCallback(this);
                }
                this.e0.setBounds(0, 0, getWidth(), getHeight());
                this.e0.draw(canvas);
            } else {
                this.g0 = new Path();
            }
            if (layout != null) {
                float M = hl.M(16.0f);
                float M2 = hl.M(8.0f);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), lq7.H2, 31);
        }
        if (this.W != null && this.a0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                b59 b59Var = (b59) this.W.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.a0 ? hl.M(32.0f) : 0;
                getPaint();
                b59Var.a(canvas, width + M3, -1);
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
        hm.drawAnimatedEmojis(canvas, getLayout(), this.c0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm.release(this, this.c0);
        this.W = f59.g(null, this.W);
    }

    @Override // nta, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        hqb hqbVar = this.V;
        if (hqbVar != null && hqbVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && hqbVar.p0 == this) {
                hqbVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            this.c0 = hm.update(0, this, this.c0, getLayout());
            this.W = f59.g(getLayout(), this.W);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((e59[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), e59.class)).length > 0;
            this.a0 = z;
            d7f.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override // nta, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = hm.update(0, this, this.c0, getLayout());
        this.W = f59.g(getLayout(), this.W);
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
