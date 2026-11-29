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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h38 extends FrameLayout implements qr3 {
    public final TextView a;
    public final TextView b;
    public final df0 c;
    public final v49 d;
    public int e;
    public h1a f;
    public final int h;
    public final /* synthetic */ j38 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h38(j38 j38Var, Activity activity) {
        super(activity);
        int i;
        this.n = j38Var;
        i = ((e) j38Var).currentAccount;
        this.h = sr3.q(i).k();
        this.d = new v49(this);
        df0 df0Var = new df0(activity);
        this.c = df0Var;
        addView(df0Var, dve.d(48, 48.0f, (nd6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        asb.X(textView, brb.G6, null);
        um8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((nd6.a0 ? 5 : 3) | 16);
        boolean z = nd6.a0;
        addView(textView, dve.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        asb.X(textView2, brb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(nd6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = nd6.a0;
        addView(textView2, dve.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // qr3
    public final void A(boolean z) {
        a(false);
    }

    @Override // qr3
    public final void N(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String r = ad4.r(null, this.f);
        ad4.G(aec.t0);
        boolean exists = ad4.I(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(r);
        v49 v49Var = this.d;
        if (isEmpty) {
            v49Var.d(null, false, false);
            return;
        }
        h1a h1aVar = this.f;
        String str = h1aVar.c;
        j38 j38Var = this.n;
        if (str != null) {
            if (h1aVar.d != null) {
                i4 = ((e) j38Var).currentAccount;
                sr3.q(i4).v(this);
                v49Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) j38Var).currentAccount;
            sr3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = dp5.z().s(this.f.c);
            v49Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            v49Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) j38Var).currentAccount;
            sr3.q(i2).v(this);
            this.e = -1;
            v49Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) j38Var).currentAccount;
        sr3.q(i).a(r, null, this);
        this.e = 1;
        Float s2 = dp5.z().s(r);
        v49Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        v49Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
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

    @Override // qr3
    public int getObserverTag() {
        return this.h;
    }

    @Override // qr3
    public final void h(long j, long j2) {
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

    @Override // qr3
    public final void l(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, brb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        df0 df0Var = this.c;
        int measuredWidth = ((df0Var.getMeasuredWidth() - hm.L(24.0f)) / 2) + df0Var.getLeft();
        int measuredHeight = ((df0Var.getMeasuredHeight() - hm.L(24.0f)) / 2) + df0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, hm.L(24.0f) + measuredWidth, hm.L(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), um8.E(64.0f, 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
