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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class j58 extends FrameLayout implements qr3 {
    public final TextView a;
    public final TextView b;
    public final ne0 c;
    public final y69 d;
    public int e;
    public j3a f;
    public final int h;
    public final /* synthetic */ l58 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j58(l58 l58Var, Activity activity) {
        super(activity);
        int i;
        this.n = l58Var;
        i = ((e) l58Var).currentAccount;
        this.h = sr3.q(i).k();
        this.d = new y69(this);
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        addView(ne0Var, vxe.d(48, 48.0f, (ue6.a0 ? 5 : 3) | 48, 21.0f, 8.0f, 21.0f, 0.0f));
        TextView textView = new TextView(activity);
        this.a = textView;
        cub.X(textView, etb.G6, null);
        zo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ue6.a0 ? 5 : 3) | 16);
        boolean z = ue6.a0;
        addView(textView, vxe.d(-2, -2.0f, (z ? 5 : 3) | 48, z ? 21 : 81, 10.0f, z ? 81 : 21, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        cub.X(textView2, etb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(ue6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setPadding(0, 0, 0, 0);
        boolean z2 = ue6.a0;
        addView(textView2, vxe.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 21 : 81, 35.0f, z2 ? 81 : 21, 0.0f));
        setWillNotDraw(false);
    }

    @Override // qr3
    public final void B(boolean z) {
        a(false);
    }

    @Override // qr3
    public final void O(String str) {
        this.d.e(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        String s = ud4.s(null, this.f);
        ud4.H(dgc.t0);
        boolean exists = ud4.J(this.f).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        y69 y69Var = this.d;
        if (isEmpty) {
            y69Var.d(null, false, false);
            return;
        }
        j3a j3aVar = this.f;
        String str = j3aVar.c;
        l58 l58Var = this.n;
        if (str != null) {
            if (j3aVar.d != null) {
                i4 = ((e) l58Var).currentAccount;
                sr3.q(i4).v(this);
                y69Var.d(null, false, z);
                this.e = -1;
                return;
            }
            i3 = ((e) l58Var).currentAccount;
            sr3.q(i3).a(this.f.c, null, this);
            this.e = 1;
            Float s2 = hq5.z().s(this.f.c);
            y69Var.d(getResources().getDrawable(R.drawable.circle), true, z);
            y69Var.e(false, s2 != null ? s2.floatValue() : 0.0f);
            invalidate();
            return;
        }
        if (exists) {
            i2 = ((e) l58Var).currentAccount;
            sr3.q(i2).v(this);
            this.e = -1;
            y69Var.d(null, false, z);
            invalidate();
            return;
        }
        i = ((e) l58Var).currentAccount;
        sr3.q(i).a(s, null, this);
        this.e = 1;
        Float s3 = hq5.z().s(s);
        y69Var.d(getResources().getDrawable(R.drawable.circle), true, z);
        y69Var.e(z, s3 != null ? s3.floatValue() : 0.0f);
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
        canvas.drawLine(ue6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, etb.j0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ne0 ne0Var = this.c;
        int measuredWidth = ((ne0Var.getMeasuredWidth() - gl.M(24.0f)) / 2) + ne0Var.getLeft();
        int measuredHeight = ((ne0Var.getMeasuredHeight() - gl.M(24.0f)) / 2) + ne0Var.getTop();
        this.d.f(measuredWidth, measuredHeight, gl.M(24.0f) + measuredWidth, gl.M(24.0f) + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), zo8.E(64.0f, 1, TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
