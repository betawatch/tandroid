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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hb8 extends FrameLayout implements mt3 {
    public final TextView a;
    public final TextView b;
    public final mf0 c;
    public final hd9 d;
    public int e;
    public i9a f;
    public final int h;
    public final /* synthetic */ jb8 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb8(jb8 jb8Var, Activity activity) {
        super(activity);
        int i;
        this.n = jb8Var;
        i = ((e) jb8Var).currentAccount;
        this.h = ot3.q(i).k();
        this.d = new hd9(this);
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        addView(mf0Var, o6f.d(48, 48.0f, (wi6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        r1c.X(textView, p0c.A6, null);
        vu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((wi6.a0 ? 5 : 3) | 16);
        boolean z = wi6.a0;
        addView(textView, o6f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        r1c.X(textView2, p0c.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(wi6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = wi6.a0;
        addView(textView2, o6f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // mt3
    public final void C(boolean z) {
        a(false);
    }

    @Override // mt3
    public final void N(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String t = uf4.t(null, this.f);
        uf4.I(znc.t0);
        boolean exists = uf4.L(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        hd9 hd9Var = this.d;
        if (isEmpty) {
            hd9Var.d(null, false, false);
            return;
        }
        i9a i9aVar = this.f;
        String str = i9aVar.c;
        jb8 jb8Var = this.n;
        if (str != null) {
            if (i9aVar.d != null) {
                i4 = ((e) jb8Var).currentAccount;
                ot3.q(i4).v(this);
                hd9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) jb8Var).currentAccount;
            ot3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s = fu5.z().s(this.f.c);
            hd9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            hd9Var.e(false, s != null ? s.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) jb8Var).currentAccount;
            ot3.q(i2).v(this);
            this.e = -1;
            hd9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) jb8Var).currentAccount;
        ot3.q(i).a(t, null, this);
        this.e = 1;
        Float s2 = fu5.z().s(t);
        hd9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        hd9Var.e(z, s2 != null ? s2.floatValue() : 0.0f);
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

    @Override // mt3
    public int getObserverTag() {
        return this.h;
    }

    @Override // mt3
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

    @Override // mt3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(wi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, p0c.h0);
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
