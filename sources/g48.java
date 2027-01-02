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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g48 extends FrameLayout implements ar3 {
    public final TextView a;
    public final TextView b;
    public final vf0 c;
    public final r39 d;
    public int e;
    public cy9 f;
    public final int h;
    public final /* synthetic */ i48 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g48(i48 i48Var, Activity activity) {
        super(activity);
        int i;
        this.n = i48Var;
        i = ((e) i48Var).currentAccount;
        this.h = cr3.q(i).k();
        this.d = new r39(this);
        vf0 vf0Var = new vf0(activity);
        this.c = vf0Var;
        addView(vf0Var, f2i.d(48, 48.0f, (md6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        fwe.X(textView, eve.A6, null);
        qm8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((md6.a0 ? 5 : 3) | 16);
        boolean z = md6.a0;
        addView(textView, f2i.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        fwe.X(textView2, eve.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(md6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = md6.a0;
        addView(textView2, f2i.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // ar3
    public final void F(boolean z) {
        a(false);
    }

    @Override // ar3
    public final void T(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = sc4.t(null, this.f);
        sc4.I(yhf.w0);
        boolean exists = sc4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        r39 r39Var = this.d;
        if (isEmpty) {
            r39Var.d(null, false, false);
            return;
        }
        cy9 cy9Var = this.f;
        String str = cy9Var.c;
        i48 i48Var = this.n;
        if (str != null) {
            if (cy9Var.d != null) {
                i4 = ((e) i48Var).currentAccount;
                cr3.q(i4).v(this);
                r39Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) i48Var).currentAccount;
            cr3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = uo5.z().s(this.f.c);
            r39Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            r39Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) i48Var).currentAccount;
            cr3.q(i2).v(this);
            this.e = -1;
            r39Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) i48Var).currentAccount;
        cr3.q(i).a(t, null, this);
        this.e = 1;
        Float s2 = uo5.z().s(t);
        r39Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        r39Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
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

    @Override // ar3
    public final void f(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
        if (this.e != 1) {
            a(false);
        }
    }

    @Override // ar3
    public int getObserverTag() {
        return this.h;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override // ar3
    public final void o(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(md6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, eve.h0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vf0 vf0Var = this.c;
        int measuredWidth = ((vf0Var.getMeasuredWidth() - pm.M(24.0f)) / 2) + vf0Var.getLeft();
        int measuredHeight = ((vf0Var.getMeasuredHeight() - pm.M(24.0f)) / 2) + vf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, pm.M(24.0f) + measuredWidth, pm.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
