// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ci8 extends ysa {
    public final jte b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public ln f0;
    public boolean g0;
    public ge6 h0;
    public Layout i0;
    private Path j0;

    public ci8(Context context, ai8 ai8Var, jte jteVar, final rjf rjfVar, final tjf tjfVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new z96(this) { // from class: bi8
            public final /* synthetic */ ci8 b;

            {
                this.b = this;
            }

            @Override // z96
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = rjfVar;
                ci8 ci8Var = this.b;
                switch (b2) {
                    case 0:
                        ((rjf) obj).a(clickableSpan, ci8Var);
                        break;
                    default:
                        ((tjf) obj).a(clickableSpan, ci8Var, new ke8(ci8Var, (byte) 10));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new z96(this) { // from class: bi8
            public final /* synthetic */ ci8 b;

            {
                this.b = this;
            }

            @Override // z96
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = tjfVar;
                ci8 ci8Var = this.b;
                switch (b22) {
                    case 0:
                        ((rjf) obj).a(clickableSpan, ci8Var);
                        break;
                    default:
                        ((tjf) obj).a(clickableSpan, ci8Var, new ke8(ci8Var, (byte) 10));
                        break;
                }
            }
        };
        this.b0 = jteVar;
        mei.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(g2i.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new ln6(ai8Var, (byte) 22));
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
                    ge6 ge6Var = new ge6();
                    this.h0 = ge6Var;
                    ge6Var.l(this.j0);
                    this.h0.j(4.0f);
                    this.h0.g(ave.q1(0.3f, -1), ave.q1(0.1f, -1), ave.q1(0.2f, -1), ave.q1(0.7f, -1));
                    this.h0.setCallback(this);
                }
                this.h0.setBounds(0, 0, getWidth(), getHeight());
                this.h0.draw(canvas);
            } else {
                this.j0 = new Path();
            }
            if (layout != null) {
                float M = pm.M(16.0f);
                float M2 = pm.M(8.0f);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ws7.H2, 31);
        }
        if (this.c0 != null && this.d0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.c0.size(); i2++) {
                m69 m69Var = (m69) this.c0.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.d0 ? pm.M(32.0f) : 0;
                getPaint();
                m69Var.a(canvas, width + M3, -1);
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
        pn.drawAnimatedEmojis(canvas, getLayout(), this.f0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn.release(this, this.f0);
        this.c0 = q69.g(null, this.c0);
    }

    @Override // ysa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        jte jteVar = this.b0;
        if (jteVar != null && jteVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && jteVar.p0 == this) {
                jteVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            this.f0 = pn.update(0, this, this.f0, getLayout());
            this.c0 = q69.g(getLayout(), this.c0);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((p69[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), p69.class)).length > 0;
            this.d0 = z;
            mei.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override // ysa, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = pn.update(0, this, this.f0, getLayout());
        this.c0 = q69.g(getLayout(), this.c0);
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
