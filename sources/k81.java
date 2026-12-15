// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k81 extends FrameLayout implements nv7 {
    public f81 a;
    public final yxb b;
    public final TextView c;
    public final jo d;
    public final mf0 e;
    public boolean f;
    public boolean h;
    public yi2 n;

    public k81(Context context, yxb yxbVar) {
        super(context);
        this.b = yxbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((hi6.a0 ? 5 : 3) | 16);
        ezb.X(textView, cyb.A6, yxbVar);
        boolean z = hi6.a0;
        addView(textView, h3f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        jo joVar = new jo(context, true, true, !hi6.a0);
        this.d = joVar;
        joVar.b(0.55f, 320L, f73.h);
        joVar.setTextSize(bm.M(16.0f));
        joVar.setGravity((hi6.a0 ? 3 : 5) | 16);
        ezb.U(joVar, cyb.C6, yxbVar);
        boolean z2 = hi6.a0;
        addView(joVar, h3f.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.getAvatarDrawable().p = 0.8f;
        addView(mf0Var, h3f.d(38, 38.0f, (hi6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != rv7.n4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(hi6.a0 ? 0.0f : bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(72.0f) : 0), getMeasuredHeight() - 1, cyb.h0);
        }
    }

    public mf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public jo getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.e().b(this, rv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.e().n(this, rv7.n4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        jo joVar = this.d;
        if (joVar == null || joVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) joVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - bm.M(34.0f);
        int i3 = measuredWidth / 2;
        mf0 mf0Var = this.e;
        if (mf0Var.getVisibility() == 0) {
            mf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(38.0f), TLObject.FLAG_30));
        }
        jo joVar = this.d;
        if (joVar.getVisibility() == 0) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - joVar.getMeasuredWidth()) - bm.M(8.0f);
        }
        int M = bm.M(12.0f) + joVar.getMeasuredWidth();
        boolean z = hi6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        yi2 yi2Var = this.n;
        if (yi2Var != null) {
            yi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
        }
    }

    public void setCanDisable(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        float f = 1.0f;
        this.c.setAlpha((z || !this.h) ? 1.0f : 0.5f);
        jo joVar = this.d;
        if (joVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            joVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
