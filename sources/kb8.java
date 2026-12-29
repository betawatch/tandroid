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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kb8 extends FrameLayout implements zt3 {
    public final TextView a;
    public final TextView b;
    public final cg0 c;
    public final nc9 d;
    public int e;
    public n8a f;
    public final int h;
    public final /* synthetic */ mb8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb8(mb8 mb8Var, Activity activity) {
        super(activity);
        int i;
        this.n = mb8Var;
        i = ((e) mb8Var).currentAccount;
        this.h = bu3.q(i).k();
        this.d = new nc9(this);
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        addView(cg0Var, euh.d(48, 48.0f, (fj6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        ane.X(textView, yle.A6, null);
        nu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fj6.a0 ? 5 : 3) | 16);
        boolean z = fj6.a0;
        addView(textView, euh.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        ane.X(textView2, yle.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(fj6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = fj6.a0;
        addView(textView2, euh.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // zt3
    public final void H(boolean z) {
        a(false);
    }

    @Override // zt3
    public final void T(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = pg4.t(null, this.f);
        pg4.I(t9f.w0);
        boolean exists = pg4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        nc9 nc9Var = this.d;
        if (isEmpty) {
            nc9Var.d(null, false, false);
            return;
        }
        n8a n8aVar = this.f;
        String str = n8aVar.c;
        mb8 mb8Var = this.n;
        if (str != null) {
            if (n8aVar.d != null) {
                i4 = ((e) mb8Var).currentAccount;
                bu3.q(i4).v(this);
                nc9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) mb8Var).currentAccount;
            bu3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = zt5.z().s(this.f.c);
            nc9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            nc9Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) mb8Var).currentAccount;
            bu3.q(i2).v(this);
            this.e = -1;
            nc9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) mb8Var).currentAccount;
        bu3.q(i).a(t, null, this);
        this.e = 1;
        Float s2 = zt5.z().s(t);
        nc9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        nc9Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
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

    @Override // zt3
    public int getObserverTag() {
        return this.h;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // zt3
    public final void j(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
        if (this.e != 1) {
            a(false);
        }
    }

    @Override // zt3
    public final void n(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(fj6.a0 ? 0.0f : nm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(20.0f) : 0), getMeasuredHeight() - 1, yle.h0);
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
