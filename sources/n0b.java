// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class n0b extends e61 {
    public final on0 p0;
    public final RectF q0;
    public byte r0;
    public final e1b s0;
    public final ave t0;
    public int u0;
    public boolean v0;

    public n0b(e1b e1bVar, ContextThemeWrapper contextThemeWrapper, ave aveVar, kn0 kn0Var) {
        super(aveVar, contextThemeWrapper, false);
        this.q0 = new RectF();
        this.u0 = 8;
        this.t0 = aveVar;
        this.s0 = e1bVar;
        this.p0 = new on0(kn0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(pm.o());
        removeView(this.r);
        setForeground(eve.W(eve.q1(0.08f, -1), 8, 8));
        setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
    }

    @Override // e61, android.view.View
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

    @Override // e61, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.v0) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ((int) this.d.c()), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        b1b[] b1bVarArr;
        e1b e1bVar = this.s0;
        if (!e1bVar.H || (b1bVarArr = e1bVar.L) == null || b1bVarArr.length <= 0) {
            f = 0.0f;
        }
        super.setAlpha(f);
    }

    public void setCancelState(boolean z) {
        this.r0 = (byte) 2;
        i(md6.M0(2131752532, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.r0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        jm2 jm2Var = new jm2(R.drawable.media_magic_cut, 0);
        jm2Var.c(pm.M(22.0f));
        jm2Var.r = pm.M(1.0f);
        jm2Var.s = pm.M(2.0f);
        jm2Var.K = 1.2f;
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131745203, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.r0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        jm2 jm2Var = new jm2(R.drawable.media_button_erase, 0);
        jm2Var.c(pm.M(20.0f));
        jm2Var.r = pm.M(-3.0f);
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131745201, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.r0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        jm2 jm2Var = new jm2(R.drawable.media_sticker_stroke, 0);
        jm2Var.c(pm.M(20.0f));
        jm2Var.r = pm.M(-3.0f);
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131745200, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.u0 = i;
        setForeground(eve.W(eve.u0(eve.c6, this.t0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.r0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        jm2 jm2Var = new jm2(R.drawable.media_button_restore, 0);
        jm2Var.c(pm.M(20.0f));
        jm2Var.r = pm.M(-3.0f);
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131745199, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.r0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.r0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        jm2 jm2Var = new jm2(R.drawable.photo_undo2, 0);
        jm2Var.c(pm.M(20.0f));
        jm2Var.r = pm.M(-3.0f);
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) md6.M0(2131745197, null));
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
