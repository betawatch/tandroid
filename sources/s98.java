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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class s98 extends FrameLayout implements yt3 {
    public final TextView a;
    public final TextView b;
    public final cg0 c;
    public final ua9 d;
    public int e;
    public r6a f;
    public final int h;
    public final /* synthetic */ u98 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s98(u98 u98Var, Activity activity) {
        super(activity);
        int i;
        this.n = u98Var;
        i = ((e) u98Var).currentAccount;
        this.h = au3.q(i).k();
        this.d = new ua9(this);
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        addView(cg0Var, nqh.d(48, 48.0f, (ki6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        cke.X(textView, aje.A6, null);
        vs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        boolean z = ki6.a0;
        addView(textView, nqh.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        cke.X(textView2, aje.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = ki6.a0;
        addView(textView2, nqh.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // yt3
    public final void H(boolean z) {
        a(false);
    }

    @Override // yt3
    public final void T(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = og4.t(null, this.f);
        og4.I(b6f.w0);
        boolean exists = og4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        ua9 ua9Var = this.d;
        if (isEmpty) {
            ua9Var.d(null, false, false);
            return;
        }
        r6a r6aVar = this.f;
        String str = r6aVar.c;
        u98 u98Var = this.n;
        if (str != null) {
            if (r6aVar.d != null) {
                i4 = ((e) u98Var).currentAccount;
                au3.q(i4).v(this);
                ua9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) u98Var).currentAccount;
            au3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = xt5.z().s(this.f.c);
            ua9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            ua9Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) u98Var).currentAccount;
            au3.q(i2).v(this);
            this.e = -1;
            ua9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) u98Var).currentAccount;
        au3.q(i).a(t, null, this);
        this.e = 1;
        Float s2 = xt5.z().s(t);
        ua9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        ua9Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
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

    @Override // yt3
    public int getObserverTag() {
        return this.h;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // yt3
    public final void j(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
        if (this.e != 1) {
            a(false);
        }
    }

    @Override // yt3
    public final void n(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(ki6.a0 ? 0.0f : nm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(20.0f) : 0), getMeasuredHeight() - 1, aje.h0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        cg0 cg0Var = this.c;
        int measuredWidth = ((cg0Var.getMeasuredWidth() - nm.M(24.0f)) / 2) + cg0Var.getLeft();
        int measuredHeight = ((cg0Var.getMeasuredHeight() - nm.M(24.0f)) / 2) + cg0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, nm.M(24.0f) + measuredWidth, nm.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
