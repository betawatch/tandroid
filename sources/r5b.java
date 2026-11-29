// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class r5b extends c61 {
    public final xm0 m0;
    public final RectF n0;
    public byte o0;
    public final h6b p0;
    public final wqb q0;
    public int r0;
    public boolean s0;

    public r5b(h6b h6bVar, ContextThemeWrapper contextThemeWrapper, wqb wqbVar, tm0 tm0Var) {
        super(wqbVar, contextThemeWrapper, false);
        this.n0 = new RectF();
        this.r0 = 8;
        this.q0 = wqbVar;
        this.p0 = h6bVar;
        this.m0 = new xm0(tm0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(hm.o());
        removeView(this.r);
        setForeground(brb.Y(brb.p1(0.08f, -1), 8, 8));
        setPadding(hm.L(24.0f), 0, hm.L(24.0f), 0);
    }

    @Override // c61, android.view.View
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

    @Override // c61, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.s0) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ((int) this.d.c()), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        e6b[] e6bVarArr;
        h6b h6bVar = this.p0;
        if (!h6bVar.E || (e6bVarArr = h6bVar.I) == null || e6bVarArr.length <= 0) {
            f = 0.0f;
        }
        super.setAlpha(f);
    }

    public void setCancelState(boolean z) {
        this.o0 = (byte) 2;
        i(nd6.M0(2131752538, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.o0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        do2 do2Var = new do2(R.drawable.media_magic_cut, 0);
        do2Var.c(hm.L(22.0f));
        do2Var.r = hm.L(1.0f);
        do2Var.s = hm.L(2.0f);
        do2Var.H = 1.2f;
        spannableStringBuilder.setSpan(do2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131745376, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.o0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        do2 do2Var = new do2(R.drawable.media_button_erase, 0);
        do2Var.c(hm.L(20.0f));
        do2Var.r = hm.L(-3.0f);
        spannableStringBuilder.setSpan(do2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131745374, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.o0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        do2 do2Var = new do2(R.drawable.media_sticker_stroke, 0);
        do2Var.c(hm.L(20.0f));
        do2Var.r = hm.L(-3.0f);
        spannableStringBuilder.setSpan(do2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131745373, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.r0 = i;
        setForeground(brb.Y(brb.v0(brb.i6, this.q0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.o0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        do2 do2Var = new do2(R.drawable.media_button_restore, 0);
        do2Var.c(hm.L(20.0f));
        do2Var.r = hm.L(-3.0f);
        spannableStringBuilder.setSpan(do2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131745372, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.o0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.o0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        do2 do2Var = new do2(R.drawable.photo_undo2, 0);
        do2Var.c(hm.L(20.0f));
        do2Var.r = hm.L(-3.0f);
        spannableStringBuilder.setSpan(do2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131745370, null));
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
