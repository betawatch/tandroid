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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pg8 extends FrameLayout implements zw3 {
    public final TextView a;
    public final TextView b;
    public final vg0 c;
    public final vi9 d;
    public int e;
    public nfa f;
    public final int h;
    public final /* synthetic */ rg8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg8(rg8 rg8Var, Activity activity) {
        super(activity);
        int i;
        this.n = rg8Var;
        i = ((e) rg8Var).currentAccount;
        this.h = bx3.q(i).k();
        this.d = new vi9(this);
        vg0 vg0Var = new vg0(activity);
        this.c = vg0Var;
        addView(vg0Var, hyg.d(48, 48.0f, (oo6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        hrd.X(textView, fqd.A6, null);
        g09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((oo6.a0 ? 5 : 3) | 16);
        boolean z = oo6.a0;
        addView(textView, hyg.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        hrd.X(textView2, fqd.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(oo6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = oo6.a0;
        addView(textView2, hyg.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // zw3
    public final void F(boolean z) {
        a(false);
    }

    @Override // zw3
    public final void S(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = gk4.t(null, this.f);
        gk4.I(aee.w0);
        boolean exists = gk4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        vi9 vi9Var = this.d;
        if (isEmpty) {
            vi9Var.d(null, false, false);
            return;
        }
        nfa nfaVar = this.f;
        String str = nfaVar.c;
        rg8 rg8Var = this.n;
        if (str != null) {
            if (nfaVar.d != null) {
                i4 = ((e) rg8Var).currentAccount;
                bx3.q(i4).v(this);
                vi9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) rg8Var).currentAccount;
            bx3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = lz5.z().s(this.f.c);
            vi9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            vi9Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) rg8Var).currentAccount;
            bx3.q(i2).v(this);
            this.e = -1;
            vi9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) rg8Var).currentAccount;
        bx3.q(i).a(t, null, this);
        this.e = 1;
        Float s2 = lz5.z().s(t);
        vi9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        vi9Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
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

    @Override // zw3
    public int getObserverTag() {
        return this.h;
    }

    @Override // zw3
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

    @Override // zw3
    public final void n(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(oo6.a0 ? 0.0f : an.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(20.0f) : 0), getMeasuredHeight() - 1, fqd.h0);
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
