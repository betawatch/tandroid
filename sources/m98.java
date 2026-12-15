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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m98 extends FrameLayout implements gt3 {
    public final TextView a;
    public final TextView b;
    public final mf0 c;
    public final fb9 d;
    public int e;
    public h7a f;
    public final int h;
    public final /* synthetic */ o98 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m98(o98 o98Var, Activity activity) {
        super(activity);
        int i;
        this.n = o98Var;
        i = ((e) o98Var).currentAccount;
        this.h = it3.q(i).k();
        this.d = new fb9(this);
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        addView(mf0Var, x2f.d(48, 48.0f, (fi6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        xyb.X(textView, vxb.A6, null);
        zs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fi6.a0 ? 5 : 3) | 16);
        boolean z = fi6.a0;
        addView(textView, x2f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        xyb.X(textView2, vxb.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(fi6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = fi6.a0;
        addView(textView2, x2f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // gt3
    public final void C(boolean z) {
        a(false);
    }

    @Override // gt3
    public final void O(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = uf4.s(null, this.f);
        uf4.H(wkc.t0);
        boolean exists = uf4.K(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        fb9 fb9Var = this.d;
        if (isEmpty) {
            fb9Var.d(null, false, false);
            return;
        }
        h7a h7aVar = this.f;
        String str = h7aVar.c;
        o98 o98Var = this.n;
        if (str != null) {
            if (h7aVar.d != null) {
                i4 = ((e) o98Var).currentAccount;
                it3.q(i4).v(this);
                fb9Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) o98Var).currentAccount;
            it3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = pt5.z().s(this.f.c);
            fb9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            fb9Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) o98Var).currentAccount;
            it3.q(i2).v(this);
            this.e = -1;
            fb9Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) o98Var).currentAccount;
        it3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = pt5.z().s(s);
        fb9Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        fb9Var.e(z, s3 != null ? s3.floatValue() : 0.0f);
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

    @Override // gt3
    public int getObserverTag() {
        return this.h;
    }

    @Override // gt3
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

    @Override // gt3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(fi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, vxb.h0);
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
