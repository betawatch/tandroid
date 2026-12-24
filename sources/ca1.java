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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ca1 extends FrameLayout implements f38 {
    public w91 a;
    public final h8c b;
    public final TextView c;
    public final kp d;
    public final yg0 e;
    public boolean f;
    public boolean h;
    public fl2 n;

    public ca1(Context context, h8c h8cVar) {
        super(context);
        this.b = h8cVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((xo6.a0 ? 5 : 3) | 16);
        n9c.X(textView, l8c.A6, h8cVar);
        boolean z = xo6.a0;
        addView(textView, mgf.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        kp kpVar = new kp(context, true, true, !xo6.a0);
        this.d = kpVar;
        kpVar.b(0.55f, 320L, m93.h);
        kpVar.setTextSize(cn.M(16.0f));
        kpVar.setGravity((xo6.a0 ? 3 : 5) | 16);
        n9c.U(kpVar, l8c.C6, h8cVar);
        boolean z2 = xo6.a0;
        addView(kpVar, mgf.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.getAvatarDrawable().p = 0.8f;
        addView(yg0Var, mgf.d(38, 38.0f, (xo6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != j38.r4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(72.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    public yg0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public kp getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        kp kpVar = this.d;
        if (kpVar == null || kpVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) kpVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(34.0f);
        int i3 = measuredWidth / 2;
        yg0 yg0Var = this.e;
        if (yg0Var.getVisibility() == 0) {
            yg0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(38.0f), TLObject.FLAG_30));
        }
        kp kpVar = this.d;
        if (kpVar.getVisibility() == 0) {
            kpVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - kpVar.getMeasuredWidth()) - cn.M(8.0f);
        }
        int M = cn.M(12.0f) + kpVar.getMeasuredWidth();
        boolean z = xo6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        fl2 fl2Var = this.n;
        if (fl2Var != null) {
            fl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30));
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
        kp kpVar = this.d;
        if (kpVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            kpVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
