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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aa1 extends FrameLayout implements r28 {
    public u91 a;
    public final z6c b;
    public final TextView c;
    public final kp d;
    public final yg0 e;
    public boolean f;
    public boolean h;
    public dl2 n;

    public aa1(Context context, z6c z6cVar) {
        super(context);
        this.b = z6cVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
        f8c.X(textView, d7c.A6, z6cVar);
        boolean z = uo6.a0;
        addView(textView, eff.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        kp kpVar = new kp(context, true, true, !uo6.a0);
        this.d = kpVar;
        kpVar.b(0.55f, 320L, k93.h);
        kpVar.setTextSize(cn.M(16.0f));
        kpVar.setGravity((uo6.a0 ? 3 : 5) | 16);
        f8c.U(kpVar, d7c.C6, z6cVar);
        boolean z2 = uo6.a0;
        addView(kpVar, eff.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.getAvatarDrawable().p = 0.8f;
        addView(yg0Var, eff.d(38, 38.0f, (uo6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != v28.r4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(uo6.a0 ? 0.0f : cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(72.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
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
        v28.e().b(this, v28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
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
        boolean z = uo6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        dl2 dl2Var = this.n;
        if (dl2Var != null) {
            dl2Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30));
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
