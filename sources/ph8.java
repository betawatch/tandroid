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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ph8 extends FrameLayout implements ax3 {
    public final TextView a;
    public final TextView b;
    public final vg0 c;
    public final vj9 d;
    public int e;
    public mga f;
    public final int h;
    public final /* synthetic */ rh8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph8(rh8 rh8Var, Activity activity) {
        super(activity);
        int i;
        this.n = rh8Var;
        i = ((e) rh8Var).currentAccount;
        this.h = cx3.q(i).k();
        this.d = new vj9(this);
        vg0 vg0Var = new vg0(activity);
        this.c = vg0Var;
        addView(vg0Var, tzg.d(48, 48.0f, (qo6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        qsd.X(textView, ord.A6, null);
        g19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
        boolean z = qo6.a0;
        addView(textView, tzg.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        qsd.X(textView2, ord.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(qo6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = qo6.a0;
        addView(textView2, tzg.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // ax3
    public final void F(boolean z) {
        a(false);
    }

    @Override // ax3
    public final void S(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = hk4.t(null, this.f);
        hk4.I(mfe.w0);
        boolean exists = hk4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        vj9 vj9Var = this.d;
        if (isEmpty) {
            vj9Var.d(null, false, false);
            return;
        }
        mga mgaVar = this.f;
        String str = mgaVar.c;
        rh8 rh8Var = this.n;
        if (str != null) {
            if (mgaVar.d != null) {
                i4 = ((e) rh8Var).currentAccount;
                cx3.q(i4).v(this);
                vj9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) rh8Var).currentAccount;
            cx3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = nz5.z().s(this.f.c);
            vj9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            vj9Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) rh8Var).currentAccount;
            cx3.q(i2).v(this);
            this.e = -1;
            vj9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) rh8Var).currentAccount;
        cx3.q(i).a(t, null, this);
        this.e = 1;
        Float s2 = nz5.z().s(t);
        vj9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        vj9Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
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

    @Override // ax3
    public int getObserverTag() {
        return this.h;
    }

    @Override // ax3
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

    @Override // ax3
    public final void n(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(qo6.a0 ? 0.0f : an.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(20.0f) : 0), getMeasuredHeight() - 1, ord.h0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vg0 vg0Var = this.c;
        int measuredWidth = ((vg0Var.getMeasuredWidth() - an.M(24.0f)) / 2) + vg0Var.getLeft();
        int measuredHeight = ((vg0Var.getMeasuredHeight() - an.M(24.0f)) / 2) + vg0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, an.M(24.0f) + measuredWidth, an.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
