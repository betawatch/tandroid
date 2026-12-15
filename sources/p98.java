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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class p98 extends FrameLayout implements it3 {
    public final TextView a;
    public final TextView b;
    public final mf0 c;
    public final ib9 d;
    public int e;
    public k7a f;
    public final int h;
    public final /* synthetic */ r98 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p98(r98 r98Var, Activity activity) {
        super(activity);
        int i;
        this.n = r98Var;
        i = ((e) r98Var).currentAccount;
        this.h = kt3.q(i).k();
        this.d = new ib9(this);
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        addView(mf0Var, h3f.d(48, 48.0f, (hi6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        ezb.X(textView, cyb.A6, null);
        ct8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((hi6.a0 ? 5 : 3) | 16);
        boolean z = hi6.a0;
        addView(textView, h3f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        ezb.X(textView2, cyb.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(hi6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = hi6.a0;
        addView(textView2, h3f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // it3
    public final void C(boolean z) {
        a(false);
    }

    @Override // it3
    public final void O(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = wf4.s(null, this.f);
        wf4.H(dlc.t0);
        boolean exists = wf4.K(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        ib9 ib9Var = this.d;
        if (isEmpty) {
            ib9Var.d(null, false, false);
            return;
        }
        k7a k7aVar = this.f;
        String str = k7aVar.c;
        r98 r98Var = this.n;
        if (str != null) {
            if (k7aVar.d != null) {
                i4 = ((e) r98Var).currentAccount;
                kt3.q(i4).v(this);
                ib9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) r98Var).currentAccount;
            kt3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = rt5.z().s(this.f.c);
            ib9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            ib9Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) r98Var).currentAccount;
            kt3.q(i2).v(this);
            this.e = -1;
            ib9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) r98Var).currentAccount;
        kt3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = rt5.z().s(s);
        ib9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        ib9Var.e(z, s3 != null ? s3.floatValue() : 0.0f);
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

    @Override // it3
    public int getObserverTag() {
        return this.h;
    }

    @Override // it3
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

    @Override // it3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(hi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, cyb.h0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        mf0 mf0Var = this.c;
        int measuredWidth = ((mf0Var.getMeasuredWidth() - bm.M(24.0f)) / 2) + mf0Var.getLeft();
        int measuredHeight = ((mf0Var.getMeasuredHeight() - bm.M(24.0f)) / 2) + mf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, bm.M(24.0f) + measuredWidth, bm.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
