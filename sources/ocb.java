// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class ocb extends w61 {
    public final xn0 p0;
    public final RectF q0;
    public byte r0;
    public final fdb s0;
    public final ule t0;
    public int u0;
    public boolean v0;

    public ocb(fdb fdbVar, ContextThemeWrapper contextThemeWrapper, ule uleVar, tn0 tn0Var) {
        super(uleVar, contextThemeWrapper, false);
        this.q0 = new RectF();
        this.u0 = 8;
        this.t0 = uleVar;
        this.s0 = fdbVar;
        this.p0 = new xn0(tn0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(nm.o());
        removeView(this.r);
        setForeground(yle.W(yle.q1(0.08f, -1), 8, 8));
        setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
    }

    @Override // w61, android.view.View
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

    @Override // w61, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.v0) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ((int) this.d.c()), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        cdb[] cdbVarArr;
        fdb fdbVar = this.s0;
        if (!fdbVar.H || (cdbVarArr = fdbVar.L) == null || cdbVarArr.length <= 0) {
            f = 0.0f;
        }
        super.setAlpha(f);
    }

    public void setCancelState(boolean z) {
        this.r0 = (byte) 2;
        i(fj6.M0(2131752532, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.r0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        to2 to2Var = new to2(R.drawable.media_magic_cut, 0);
        to2Var.c(nm.M(22.0f));
        to2Var.r = nm.M(1.0f);
        to2Var.s = nm.M(2.0f);
        to2Var.K = 1.2f;
        spannableStringBuilder.setSpan(to2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131745203, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.r0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        to2 to2Var = new to2(R.drawable.media_button_erase, 0);
        to2Var.c(nm.M(20.0f));
        to2Var.r = nm.M(-3.0f);
        spannableStringBuilder.setSpan(to2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131745201, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.r0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        to2 to2Var = new to2(R.drawable.media_sticker_stroke, 0);
        to2Var.c(nm.M(20.0f));
        to2Var.r = nm.M(-3.0f);
        spannableStringBuilder.setSpan(to2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131745200, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.u0 = i;
        setForeground(yle.W(yle.u0(yle.c6, this.t0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.r0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        to2 to2Var = new to2(R.drawable.media_button_restore, 0);
        to2Var.c(nm.M(20.0f));
        to2Var.r = nm.M(-3.0f);
        spannableStringBuilder.setSpan(to2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131745199, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.r0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.r0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        to2 to2Var = new to2(R.drawable.photo_undo2, 0);
        to2Var.c(nm.M(20.0f));
        to2Var.r = nm.M(-3.0f);
        spannableStringBuilder.setSpan(to2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131745197, null));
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
