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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u88 extends FrameLayout implements us3 {
    public final TextView a;
    public final TextView b;
    public final lf0 c;
    public final na9 d;
    public int e;
    public l6a f;
    public final int h;
    public final /* synthetic */ w88 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u88(w88 w88Var, Activity activity) {
        super(activity);
        int i;
        this.n = w88Var;
        i = ((e) w88Var).currentAccount;
        this.h = ws3.q(i).k();
        this.d = new na9(this);
        lf0 lf0Var = new lf0(activity);
        this.c = lf0Var;
        addView(lf0Var, k1f.d(48, 48.0f, (kh6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        lxb.X(textView, nwb.G6, null);
        js8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((kh6.a0 ? 5 : 3) | 16);
        boolean z = kh6.a0;
        addView(textView, k1f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        lxb.X(textView2, nwb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(kh6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = kh6.a0;
        addView(textView2, k1f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // us3
    public final void C(boolean z) {
        a(false);
    }

    @Override // us3
    public final void O(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = hf4.s(null, this.f);
        hf4.H(njc.t0);
        boolean exists = hf4.K(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        na9 na9Var = this.d;
        if (isEmpty) {
            na9Var.d(null, false, false);
            return;
        }
        l6a l6aVar = this.f;
        String str = l6aVar.c;
        w88 w88Var = this.n;
        if (str != null) {
            if (l6aVar.d != null) {
                i4 = ((e) w88Var).currentAccount;
                ws3.q(i4).v(this);
                na9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) w88Var).currentAccount;
            ws3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = vs5.z().s(this.f.c);
            na9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            na9Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) w88Var).currentAccount;
            ws3.q(i2).v(this);
            this.e = -1;
            na9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) w88Var).currentAccount;
        ws3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = vs5.z().s(s);
        na9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        na9Var.e(z, s3 != null ? s3.floatValue() : 0.0f);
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

    @Override // us3
    public int getObserverTag() {
        return this.h;
    }

    @Override // us3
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

    @Override // us3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(kh6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lf0 lf0Var = this.c;
        int measuredWidth = ((lf0Var.getMeasuredWidth() - bm.M(24.0f)) / 2) + lf0Var.getLeft();
        int measuredHeight = ((lf0Var.getMeasuredHeight() - bm.M(24.0f)) / 2) + lf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, bm.M(24.0f) + measuredWidth, bm.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), js8.B(64.0f, 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
