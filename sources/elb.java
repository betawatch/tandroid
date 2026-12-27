// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class elb extends y71 {
    public final to0 p0;
    public final RectF q0;
    public byte r0;
    public final vlb s0;
    public final bqd t0;
    public int u0;
    public boolean v0;

    public elb(vlb vlbVar, ContextThemeWrapper contextThemeWrapper, bqd bqdVar, po0 po0Var) {
        super(bqdVar, contextThemeWrapper, false);
        this.q0 = new RectF();
        this.u0 = 8;
        this.t0 = bqdVar;
        this.s0 = vlbVar;
        this.p0 = new to0(po0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(an.o());
        removeView(this.r);
        setForeground(fqd.W(fqd.q1(0.08f, -1), 8, 8));
        setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
    }

    @Override // y71, android.view.View
    public void onDraw(Canvas canvas) {
        boolean z = this.l0;
        RectF rectF = this.q0;
        if (z) {
            float c = this.d.c() + getPaddingLeft() + getPaddingRight();
            rectF.set((getMeasuredWidth() - c) / 2.0f, 0.0f, (getMeasuredWidth() + c) / 2.0f, getMeasuredHeight());
        } else {
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        super.onDraw(canvas);
    }

    @Override // y71, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.v0) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ((int) this.d.c()), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        slb[] slbVarArr;
        vlb vlbVar = this.s0;
        if (!vlbVar.H || (slbVarArr = vlbVar.L) == null || slbVarArr.length <= 0) {
            f = 0.0f;
        }
        super.setAlpha(f);
    }

    public void setCancelState(boolean z) {
        this.r0 = (byte) 2;
        i(oo6.M0(2131752532, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.r0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gr2 gr2Var = new gr2(R.drawable.media_magic_cut, 0);
        gr2Var.c(an.M(22.0f));
        gr2Var.r = an.M(1.0f);
        gr2Var.s = an.M(2.0f);
        gr2Var.K = 1.2f;
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.M0(2131745236, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.r0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gr2 gr2Var = new gr2(R.drawable.media_button_erase, 0);
        gr2Var.c(an.M(20.0f));
        gr2Var.r = an.M(-3.0f);
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.M0(2131745234, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.r0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gr2 gr2Var = new gr2(R.drawable.media_sticker_stroke, 0);
        gr2Var.c(an.M(20.0f));
        gr2Var.r = an.M(-3.0f);
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.M0(2131745233, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.u0 = i;
        setForeground(fqd.W(fqd.u0(fqd.c6, this.t0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.r0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gr2 gr2Var = new gr2(R.drawable.media_button_restore, 0);
        gr2Var.c(an.M(20.0f));
        gr2Var.r = an.M(-3.0f);
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.M0(2131745232, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.r0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.r0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        gr2 gr2Var = new gr2(R.drawable.photo_undo2, 0);
        gr2Var.c(an.M(20.0f));
        gr2Var.r = an.M(-3.0f);
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) oo6.M0(2131745230, null));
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
