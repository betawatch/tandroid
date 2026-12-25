// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ug8 extends FrameLayout implements ex3 {
    public final TextView a;
    public final TextView b;
    public final yg0 c;
    public final aj9 d;
    public int e;
    public ufa f;
    public final int h;
    public final /* synthetic */ wg8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug8(wg8 wg8Var, Activity activity) {
        super(activity);
        int i;
        this.n = wg8Var;
        i = ((e) wg8Var).currentAccount;
        this.h = gx3.q(i).k();
        this.d = new aj9(this);
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        addView(yg0Var, eff.d(48, 48.0f, (uo6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        f8c.X(textView, d7c.A6, null);
        k09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
        boolean z = uo6.a0;
        addView(textView, eff.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        f8c.X(textView2, d7c.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(uo6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = uo6.a0;
        addView(textView2, eff.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // ex3
    public final void G(boolean z) {
        a(false);
    }

    @Override // ex3
    public final void S(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = mk4.t(null, this.f);
        mk4.I(yuc.w0);
        boolean exists = mk4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        aj9 aj9Var = this.d;
        if (isEmpty) {
            aj9Var.d(null, false, false);
            return;
        }
        ufa ufaVar = this.f;
        String str = ufaVar.c;
        wg8 wg8Var = this.n;
        if (str != null) {
            if (ufaVar.d != null) {
                i4 = ((e) wg8Var).currentAccount;
                gx3.q(i4).v(this);
                aj9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) wg8Var).currentAccount;
            gx3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = sz5.z().s(this.f.c);
            aj9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            aj9Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) wg8Var).currentAccount;
            gx3.q(i2).v(this);
            this.e = -1;
            aj9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) wg8Var).currentAccount;
        gx3.q(i).a(t, null, this);
        this.e = 1;
        Float s2 = sz5.z().s(t);
        aj9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        aj9Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view == this.c) {
            this.d.a(canvas);
        }
        return drawChild;
    }

    @Override // ex3
    public int getObserverTag() {
        return this.h;
    }

    @Override // ex3
    public final void i(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
        if (this.e != 1) {
            a(false);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // ex3
    public final void n(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(uo6.a0 ? 0.0f : cn.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(20.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        yg0 yg0Var = this.c;
        int measuredWidth = ((yg0Var.getMeasuredWidth() - cn.M(24.0f)) / 2) + yg0Var.getLeft();
        int measuredHeight = ((yg0Var.getMeasuredHeight() - cn.M(24.0f)) / 2) + yg0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, cn.M(24.0f) + measuredWidth, cn.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
