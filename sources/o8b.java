// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class o8b extends a61 {
    public final um0 m0;
    public final RectF n0;
    public byte o0;
    public final e9b p0;
    public final rtb q0;
    public int r0;
    public boolean s0;

    public o8b(e9b e9bVar, ContextThemeWrapper contextThemeWrapper, rtb rtbVar, qm0 qm0Var) {
        super(rtbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = rtbVar;
        this.p0 = e9bVar;
        this.m0 = new um0(qm0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(ol.o());
        removeView(this.r);
        setForeground(wtb.Y(wtb.p1(0.08f, -1), 8, 8));
        setPadding(ol.M(24.0f), 0, ol.M(24.0f), 0);
    }

    @Override // a61, android.view.View
    public void onDraw(Canvas canvas) {
        boolean z = this.i0;
        RectF rectF = this.n0;
        if (z) {
            float c = this.d.c() + getPaddingLeft() + getPaddingRight();
            rectF.set((getMeasuredWidth() - c) / 2.0f, 0.0f, (getMeasuredWidth() + c) / 2.0f, getMeasuredHeight());
        } else {
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        super.onDraw(canvas);
    }

    @Override // a61, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s0) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ((int) this.d.c()), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        b9b[] b9bVarArr;
        e9b e9bVar = this.p0;
        if (!e9bVar.E || (b9bVarArr = e9bVar.I) == null || b9bVarArr.length <= 0) {
            f = 0.0f;
        }
        super.setAlpha(f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(of6.M0(2131752562, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mo2 mo2Var = new mo2(R.drawable.media_magic_cut, 0);
        mo2Var.c(ol.M(22.0f));
        mo2Var.r = ol.M(1.0f);
        mo2Var.s = ol.M(2.0f);
        mo2Var.H = 1.2f;
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131745395, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mo2 mo2Var = new mo2(R.drawable.media_button_erase, 0);
        mo2Var.c(ol.M(20.0f));
        mo2Var.r = ol.M(-3.0f);
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131745393, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mo2 mo2Var = new mo2(R.drawable.media_sticker_stroke, 0);
        mo2Var.c(ol.M(20.0f));
        mo2Var.r = ol.M(-3.0f);
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131745392, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(wtb.Y(wtb.v0(wtb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mo2 mo2Var = new mo2(R.drawable.media_button_restore, 0);
        mo2Var.c(ol.M(20.0f));
        mo2Var.r = ol.M(-3.0f);
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131745391, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        mo2 mo2Var = new mo2(R.drawable.photo_undo2, 0);
        mo2Var.c(ol.M(20.0f));
        mo2Var.r = ol.M(-3.0f);
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131745389, null));
        i(spannableStringBuilder, z, true);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setVisibility(8);
        } else {
            super.setVisibility(i);
        }
    }
}
