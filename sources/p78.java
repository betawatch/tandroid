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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p78 extends FrameLayout implements qs3 {
    public final TextView a;
    public final TextView b;
    public final gf0 c;
    public final i99 d;
    public int e;
    public r5a f;
    public final int h;
    public final /* synthetic */ r78 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p78(r78 r78Var, Activity activity) {
        super(activity);
        int i;
        this.n = r78Var;
        i = ((e) r78Var).currentAccount;
        this.h = ss3.q(i).k();
        this.d = new i99(this);
        gf0 gf0Var = new gf0(activity);
        this.c = gf0Var;
        addView(gf0Var, n0f.d(48, 48.0f, (fg6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        qwb.X(textView, svb.G6, null);
        er8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fg6.a0 ? 5 : 3) | 16);
        boolean z = fg6.a0;
        addView(textView, n0f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        qwb.X(textView2, svb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(fg6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = fg6.a0;
        addView(textView2, n0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // qs3
    public final void C(boolean z) {
        a(false);
    }

    @Override // qs3
    public final void O(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = df4.s(null, this.f);
        df4.H(uic.t0);
        boolean exists = df4.K(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        i99 i99Var = this.d;
        if (isEmpty) {
            i99Var.d(null, false, false);
            return;
        }
        r5a r5aVar = this.f;
        String str = r5aVar.c;
        r78 r78Var = this.n;
        if (str != null) {
            if (r5aVar.d != null) {
                i4 = ((e) r78Var).currentAccount;
                ss3.q(i4).v(this);
                i99Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) r78Var).currentAccount;
            ss3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = rr5.z().s(this.f.c);
            i99Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            i99Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) r78Var).currentAccount;
            ss3.q(i2).v(this);
            this.e = -1;
            i99Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) r78Var).currentAccount;
        ss3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = rr5.z().s(s);
        i99Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        i99Var.e(z, s3 != null ? s3.floatValue() : 0.0f);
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

    @Override // qs3
    public int getObserverTag() {
        return this.h;
    }

    @Override // qs3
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

    @Override // qs3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(fg6.a0 ? 0.0f : ul.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(20.0f) : 0), getMeasuredHeight() - 1, svb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        gf0 gf0Var = this.c;
        int measuredWidth = ((gf0Var.getMeasuredWidth() - ul.M(24.0f)) / 2) + gf0Var.getLeft();
        int measuredHeight = ((gf0Var.getMeasuredHeight() - ul.M(24.0f)) / 2) + gf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, ul.M(24.0f) + measuredWidth, ul.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), er8.B(64.0f, 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
