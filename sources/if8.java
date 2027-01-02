// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class if8 extends coa {
    public final nte b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public ln f0;
    public boolean g0;
    public ec6 h0;
    public Layout i0;
    private Path j0;

    public if8(Context context, gf8 gf8Var, nte nteVar, final qjf qjfVar, final sjf sjfVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new w76(this) { // from class: hf8
            public final /* synthetic */ if8 b;

            {
                this.b = this;
            }

            @Override // w76
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = qjfVar;
                if8 if8Var = this.b;
                switch (b2) {
                    case 0:
                        ((qjf) obj).a(clickableSpan, if8Var);
                        break;
                    default:
                        ((sjf) obj).a(clickableSpan, if8Var, new rb8(if8Var, (byte) 9));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new w76(this) { // from class: hf8
            public final /* synthetic */ if8 b;

            {
                this.b = this;
            }

            @Override // w76
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = sjfVar;
                if8 if8Var = this.b;
                switch (b22) {
                    case 0:
                        ((qjf) obj).a(clickableSpan, if8Var);
                        break;
                    default:
                        ((sjf) obj).a(clickableSpan, if8Var, new rb8(if8Var, (byte) 9));
                        break;
                }
            }
        };
        this.b0 = nteVar;
        cfi.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(f2i.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new gl6(gf8Var, (byte) 22));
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
                    ec6 ec6Var = new ec6();
                    this.h0 = ec6Var;
                    ec6Var.l(this.j0);
                    this.h0.j(4.0f);
                    this.h0.g(eve.q1(0.3f, -1), eve.q1(0.1f, -1), eve.q1(0.2f, -1), eve.q1(0.7f, -1));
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.H2, 31);
        }
        if (this.c0 != null && this.d0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.c0.size(); i2++) {
                z29 z29Var = (z29) this.c0.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.d0 ? pm.M(32.0f) : 0;
                getPaint();
                z29Var.a(canvas, width + M3, -1);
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
        this.c0 = d39.g(null, this.c0);
    }

    @Override // coa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        nte nteVar = this.b0;
        if (nteVar != null && nteVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && nteVar.p0 == this) {
                nteVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            this.f0 = pn.update(0, this, this.f0, getLayout());
            this.c0 = d39.g(getLayout(), this.c0);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((c39[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), c39.class)).length > 0;
            this.d0 = z;
            cfi.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override // coa, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = pn.update(0, this, this.f0, getLayout());
        this.c0 = d39.g(getLayout(), this.c0);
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
