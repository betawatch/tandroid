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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class i78 extends FrameLayout implements ms3 {
    public final TextView a;
    public final TextView b;
    public final bf0 c;
    public final z89 d;
    public int e;
    public h5a f;
    public final int h;
    public final /* synthetic */ k78 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i78(k78 k78Var, Activity activity) {
        super(activity);
        int i;
        this.n = k78Var;
        i = ((e) k78Var).currentAccount;
        this.h = os3.q(i).k();
        this.d = new z89(this);
        bf0 bf0Var = new bf0(activity);
        this.c = bf0Var;
        addView(bf0Var, j0f.d(48, 48.0f, (ag6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        jwb.X(textView, lvb.G6, null);
        xq8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ag6.a0 ? 5 : 3) | 16);
        boolean z = ag6.a0;
        addView(textView, j0f.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        jwb.X(textView2, lvb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(ag6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = ag6.a0;
        addView(textView2, j0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // ms3
    public final void C(boolean z) {
        a(false);
    }

    @Override // ms3
    public final void O(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = ze4.s(null, this.f);
        ze4.H(nic.t0);
        boolean exists = ze4.K(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        z89 z89Var = this.d;
        if (isEmpty) {
            z89Var.d(null, false, false);
            return;
        }
        h5a h5aVar = this.f;
        String str = h5aVar.c;
        k78 k78Var = this.n;
        if (str != null) {
            if (h5aVar.d != null) {
                i4 = ((e) k78Var).currentAccount;
                os3.q(i4).v(this);
                z89Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) k78Var).currentAccount;
            os3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = kr5.z().s(this.f.c);
            z89Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            z89Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) k78Var).currentAccount;
            os3.q(i2).v(this);
            this.e = -1;
            z89Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) k78Var).currentAccount;
        os3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = kr5.z().s(s);
        z89Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        z89Var.e(z, s3 != null ? s3.floatValue() : 0.0f);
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

    @Override // ms3
    public int getObserverTag() {
        return this.h;
    }

    @Override // ms3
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

    @Override // ms3
    public final void m(long j, long j2) {
        this.d.e(true, Math.min(1.0f, j / j2));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawLine(ag6.a0 ? 0.0f : pl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(20.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        bf0 bf0Var = this.c;
        int measuredWidth = ((bf0Var.getMeasuredWidth() - pl.M(24.0f)) / 2) + bf0Var.getLeft();
        int measuredHeight = ((bf0Var.getMeasuredHeight() - pl.M(24.0f)) / 2) + bf0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, pl.M(24.0f) + measuredWidth, pl.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), xq8.E(64.0f, 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
