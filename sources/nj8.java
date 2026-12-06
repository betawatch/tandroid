// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nj8 extends hxa {
    public final cub V;
    public ArrayList W;
    public boolean a0;
    public Layout b0;
    public qm c0;
    public boolean d0;
    public lf6 e0;
    public Layout f0;
    private Path g0;

    public nj8(Context context, lj8 lj8Var, cub cubVar, final fkc fkcVar, final hkc hkcVar) {
        super(context);
        final byte b = 0;
        setClearLinkOnLongPress(false);
        setDisablePaddingsOffsetY(false);
        this.G = new cb6(this) { // from class: mj8
            public final /* synthetic */ nj8 b;

            {
                this.b = this;
            }

            @Override // cb6
            public final void a(ClickableSpan clickableSpan) {
                byte b2 = b;
                Object obj = fkcVar;
                nj8 nj8Var = this.b;
                switch (b2) {
                    case 0:
                        ((fkc) obj).a(clickableSpan, nj8Var);
                        break;
                    default:
                        ((hkc) obj).a(clickableSpan, nj8Var, new k58(nj8Var, (byte) 27));
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new cb6(this) { // from class: mj8
            public final /* synthetic */ nj8 b;

            {
                this.b = this;
            }

            @Override // cb6
            public final void a(ClickableSpan clickableSpan) {
                byte b22 = b2;
                Object obj = hkcVar;
                nj8 nj8Var = this.b;
                switch (b22) {
                    case 0:
                        ((fkc) obj).a(clickableSpan, nj8Var);
                        break;
                    default:
                        ((hkc) obj).a(clickableSpan, nj8Var, new k58(nj8Var, (byte) 27));
                        break;
                }
            }
        };
        this.V = cubVar;
        gbf.a(this, 16.0f, 8.0f, 16.0f, 8.0f);
        setLinkTextColor(-8796932);
        setTextColor(-1);
        setHighlightColor(872415231);
        setGravity(n0f.y() | 16);
        setTextSize(1, 16.0f);
        setOnClickListener(new os7(lj8Var, (byte) 16));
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
                    lf6 lf6Var = new lf6();
                    this.e0 = lf6Var;
                    lf6Var.l(this.g0);
                    this.e0.j(4.0f);
                    this.e0.g(svb.r1(0.3f, -1), svb.r1(0.1f, -1), svb.r1(0.2f, -1), svb.r1(0.7f, -1));
                    this.e0.setCallback(this);
                }
                this.e0.setBounds(0, 0, getWidth(), getHeight());
                this.e0.draw(canvas);
            } else {
                this.g0 = new Path();
            }
            if (layout != null) {
                float M = ul.M(16.0f);
                float M2 = ul.M(8.0f);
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
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.H2, 31);
        }
        if (this.W != null && this.a0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                p89 p89Var = (p89) this.W.get(i2);
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                int M3 = this.a0 ? ul.M(32.0f) : 0;
                getPaint();
                p89Var.a(canvas, width + M3, -1);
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
        um.drawAnimatedEmojis(canvas, getLayout(), this.c0, 0.0f, this.b, 0.0f, 0.0f, 0.0f, 1.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        um.release(this, this.c0);
        this.W = t89.g(null, this.W);
    }

    @Override // hxa, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        cub cubVar = this.V;
        if (cubVar != null && cubVar.w()) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            if (getStaticTextLayout() != null && cubVar.p0 == this) {
                cubVar.V(canvas);
            }
            canvas.restore();
        }
        super.onDraw(canvas);
        if (this.b0 != getLayout()) {
            this.c0 = um.update(0, this, this.c0, getLayout());
            this.W = t89.g(getLayout(), this.W);
            boolean z = getLayout() != null && (getLayout().getText() instanceof Spanned) && ((s89[]) ((Spanned) getLayout().getText()).getSpans(0, getLayout().getText().length(), s89.class)).length > 0;
            this.a0 = z;
            gbf.a(this, 16.0f, 8.0f, (z ? 32 : 0) + 16, 8.0f);
            this.b0 = getLayout();
        }
    }

    @Override // hxa, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.c0 = um.update(0, this, this.c0, getLayout());
        this.W = t89.g(getLayout(), this.W);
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
