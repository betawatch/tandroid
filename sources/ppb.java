// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ppb extends t44 {
    public Runnable A0;
    public boolean B0;
    public String C0;
    public final npb s0;
    public fkb t0;
    public int u0;
    public int v0;
    public int w0;
    public zy7 x0;
    public int y0;
    public int z0;

    public ppb(Context context, PointF pointF, int i, CharSequence charSequence, fkb fkbVar, int i2) {
        super(context, pointF);
        this.x0 = zy7.e;
        this.v0 = i;
        npb npbVar = new npb(this, context);
        this.s0 = npbVar;
        lq7.i(npbVar);
        npbVar.setGravity(19);
        npbVar.setBackgroundColor(0);
        npbVar.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
        npbVar.setClickable(false);
        npbVar.setEnabled(false);
        npbVar.setCursorColor(-1);
        npbVar.setTextSize(0, this.v0);
        npbVar.setCursorSize(hl.M(this.v0 * 0.4f));
        npbVar.setText(charSequence);
        t();
        npbVar.setTextColor(fkbVar.a);
        npbVar.setTypeface(null, 1);
        npbVar.setHorizontallyScrolling(false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            npbVar.setImeOptions(285212672);
        } else {
            npbVar.setImeOptions(TLObject.FLAG_28);
        }
        npbVar.setFocusableInTouchMode(true);
        npbVar.setInputType(TLObject.FLAG_14);
        npbVar.setSingleLine(false);
        addView(npbVar, rwe.e(-2, -2, 51));
        if (i3 >= 29) {
            npbVar.setBreakStrategy(0);
        } else {
            npbVar.setBreakStrategy(0);
        }
        setSwatch(fkbVar);
        setType(i2);
        k();
        npbVar.addTextChangedListener(new zx1((View) this, (byte) 3));
    }

    @Override // t44
    public final s44 a() {
        return new opb(this, getContext());
    }

    public int getAlign() {
        return this.w0;
    }

    public int getBaseFontSize() {
        return this.v0;
    }

    public wu3 getEditText() {
        return this.s0;
    }

    public View getFocusedView() {
        return this.s0;
    }

    public Paint.FontMetricsInt getFontMetricsInt() {
        return this.s0.getPaint().getFontMetricsInt();
    }

    public float getFontSize() {
        return this.s0.getTextSize();
    }

    @Override // t44
    public o99 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new o99();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (hl.M(64.0f) / scaleX) + (getScale() * getSelectionWidth());
        float M2 = (hl.M(52.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = jl9.e(M, 2.0f, getPositionX(), scaleX);
        float positionY = getPositionY();
        npb npbVar = this.s0;
        return new o99(e, (positionY - (((M2 - npbVar.getExtendedPaddingTop()) - hl.O(4.0f)) / 2.0f)) * scaleX, ((M * scaleX) + e) - e, (M2 - npbVar.getExtendedPaddingBottom()) * scaleX);
    }

    public float getSelectionWidth() {
        return getMeasuredWidth();
    }

    @Override // t44
    public float getStickyPaddingBottom() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.bottom;
    }

    @Override // t44
    public float getStickyPaddingLeft() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.left;
    }

    @Override // t44
    public float getStickyPaddingRight() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.right;
    }

    @Override // t44
    public float getStickyPaddingTop() {
        RectF rectF = this.s0.X1;
        if (rectF == null) {
            return 0.0f;
        }
        return rectF.top;
    }

    public fkb getSwatch() {
        return this.t0;
    }

    public CharSequence getText() {
        return this.s0.getText();
    }

    public int getTextSize() {
        return (int) this.s0.getTextSize();
    }

    public int getType() {
        return this.u0;
    }

    public zy7 getTypeface() {
        return this.x0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public void q() {
        npb npbVar = this.s0;
        npbVar.setEnabled(true);
        npbVar.setClickable(true);
        npbVar.requestFocus();
        npbVar.setSelection(npbVar.getText().length());
        hl.e3(new qbb(this, (byte) 17), 300L);
    }

    public void r() {
        npb npbVar = this.s0;
        npbVar.clearFocus();
        npbVar.setEnabled(false);
        npbVar.setClickable(false);
        m();
    }

    public void s() {
        npb npbVar = this.s0;
        npbVar.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        int i = this.t0.a;
        int i2 = this.u0;
        if (i2 == 0) {
            npbVar.setFrameColor(i);
            i = hl.B(this.t0.a) >= 0.721f ? -16777216 : -1;
        } else if (i2 == 1) {
            npbVar.setFrameColor(hl.B(i) >= 0.25f ? -1728053248 : -1711276033);
        } else if (i2 == 2) {
            npbVar.setFrameColor(hl.B(i) >= 0.25f ? -16777216 : -1);
        } else {
            npbVar.setFrameColor(0);
        }
        npbVar.setTextColor(i);
        npbVar.setCursorColor(i);
        npbVar.setHandlesColor(i);
        npbVar.setHighlightColor(xrb.p1(0.4f, i));
    }

    public void setAlign(int i) {
        this.w0 = i;
    }

    public void setBaseFontSize(int i) {
        this.v0 = i;
        float f = i;
        npb npbVar = this.s0;
        npbVar.setTextSize(0, f);
        npbVar.setCursorSize(hl.M(f * 0.4f));
        if (npbVar.getText() != null) {
            Editable text = npbVar.getText();
            yv3[] yv3VarArr = (yv3[]) text.getSpans(0, text.length(), yv3.class);
            for (int i2 = 0; i2 < yv3VarArr.length; i2++) {
                yv3 yv3Var = yv3VarArr[i2];
                Paint.FontMetricsInt fontMetricsInt = getFontMetricsInt();
                yv3Var.a = fontMetricsInt;
                if (fontMetricsInt != null) {
                    int abs = Math.abs(yv3Var.a.ascent) + Math.abs(fontMetricsInt.descent);
                    yv3Var.c = abs;
                    if (abs == 0) {
                        yv3Var.c = hl.M(20.0f);
                    }
                }
                yv3VarArr[i2].b = 0.85f;
            }
            for (hm hmVar : (hm[]) text.getSpans(0, text.length(), hm.class)) {
                hmVar.replaceFontMetrics(getFontMetricsInt());
            }
            npbVar.q();
        }
    }

    public void setMaxWidth(int i) {
        this.s0.setMaxWidth(i);
    }

    public void setSwatch(fkb fkbVar) {
        this.t0 = new fkb(fkbVar.b, fkbVar.c, fkbVar.a);
        s();
    }

    public void setText(CharSequence charSequence) {
        this.s0.setText(charSequence);
        t();
    }

    public void setType(int i) {
        this.u0 = i;
        s();
    }

    public void setTypeface(String str) {
        Iterator it = zy7.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zy7 zy7Var = (zy7) it.next();
            if (zy7Var.a.equals(str)) {
                setTypeface(zy7Var);
                str = null;
                break;
            }
        }
        this.C0 = str;
        m();
    }

    public void t() {
        npb npbVar = this.s0;
        if (npbVar.getText().length() > 0) {
            npbVar.setHint((CharSequence) null);
        } else {
            npbVar.setHint(xd6.M0(2131743838, null));
            npbVar.setHintTextColor(1627389951);
        }
    }

    public void setTypeface(zy7 zy7Var) {
        this.x0 = zy7Var;
        if (zy7Var != null) {
            this.s0.setTypeface(zy7Var.b());
        }
        m();
    }

    public ppb(Context context, ppb ppbVar, PointF pointF) {
        this(context, pointF, ppbVar.v0, ppbVar.getText(), ppbVar.getSwatch(), ppbVar.u0);
        setRotation(ppbVar.getRotation());
        setScale(ppbVar.getScale());
        setTypeface(ppbVar.getTypeface());
        setAlign(ppbVar.getAlign());
        int align = getAlign();
        int i = 2;
        this.s0.setGravity(align != 1 ? align != 2 ? 19 : 21 : 17);
        int align2 = getAlign();
        if (align2 != 1) {
            boolean z = xd6.a0;
            if (align2 == 2 ? !z : z) {
                i = 3;
            }
        } else {
            i = 4;
        }
        this.s0.setTextAlignment(i);
    }
}
