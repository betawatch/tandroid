// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ts8 extends f8b {
    public final o5c b0;
    public ArrayList c0;
    public boolean d0;
    public Layout e0;
    public yn f0;
    public boolean g0;
    public ao6 h0;
    public Layout i0;
    private Path j0;

    public ts8(Context context, rs8 rs8Var, o5c o5cVar, final vwc vwcVar, final xwc xwcVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.J = new sj6(this) { // from class: ss8
            public final /* synthetic */ ts8 b;

            {
                this.b = this;
            }

            @Override // sj6
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = vwcVar;
                ts8 ts8Var = this.b;
                switch (b2) {
                    case 0:
                        ((vwc) obj).a(clickableSpan, ts8Var);
                        break;
                    default:
                        ((xwc) obj).a(clickableSpan, ts8Var, new uo8(ts8Var, (byte) 11));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new sj6(this) { // from class: ss8
            public final /* synthetic */ ts8 b;

            {
                this.b = this;
            }

            @Override // sj6
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = xwcVar;
                ts8 ts8Var = this.b;
                switch (b22) {
                    case 0:
                        ((vwc) obj).a(clickableSpan, ts8Var);
                        break;
                    default:
                        ((xwc) obj).a(clickableSpan, ts8Var, new uo8(ts8Var, (byte) 11));
                        break;
                }
            }
        };
        this.b0 = o5cVar;
        cqf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(eff.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new tw6(rs8Var, (byte) 22));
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
                    ao6 ao6Var = new ao6();
                    this.h0 = ao6Var;
                    ao6Var.m(this.j0);
                    this.h0.k(4.0f);
                    this.h0.h(d7c.q1(0.3f, -1), d7c.q1(0.1f, -1), d7c.q1(0.2f, -1), d7c.q1(0.7f, -1));
                    this.h0.setCallback(this);
                }
                this.h0.setBounds(0, 0, getWidth(), getHeight());
                this.h0.draw(canvas);
            } else {
                this.j0 = new Path();
            }
            if (layout != null) {
                float M = cn.M(16.0f);
                float M2 = cn.M(8.0f);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v28.H2, 31);
        }
        if (this.c0 != null && this.d0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.c0.size(); i2++) {
                hi9 hi9Var = (hi9) this.c0.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.d0 ? cn.M(32.0f) : 0;
                getPaint();
                hi9Var.a(canvas, width + M3, -1);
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
        co.drawAnimatedEmojis(canvas, getLayout(), this.f0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        co.release(this, this.f0);
        this.c0 = li9.g(null, this.c0);
    }

    @Override // f8b, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        o5c o5cVar = this.b0;
        if (o5cVar != null && o5cVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && o5cVar.p0 == this) {
                o5cVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.e0 != getLayout()) {
            this.f0 = co.update(0, this, this.f0, getLayout());
            this.c0 = li9.g(getLayout(), this.c0);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((ki9[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), ki9.class)).length > 0;
            this.d0 = z;
            cqf.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.e0 = getLayout();
        }
    }

    @Override // f8b, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.f0 = co.update(0, this, this.f0, getLayout());
        this.c0 = li9.g(getLayout(), this.c0);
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
