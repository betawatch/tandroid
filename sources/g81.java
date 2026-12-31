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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g81 extends FrameLayout implements ss7 {
    public a81 a;
    public final wue b;
    public final TextView c;
    public final xo d;
    public final wf0 e;
    public boolean f;
    public boolean h;
    public xg2 n;

    public g81(Context context, wue wueVar) {
        super(context);
        this.b = wueVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        bwe.X(textView, ave.A6, wueVar);
        boolean z = rf6.a0;
        addView(textView, g2i.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        xo xoVar = new xo(context, true, true, !rf6.a0);
        this.d = xoVar;
        xoVar.b(0.55f, 320L, t43.h);
        xoVar.setTextSize(pm.M(16.0f));
        xoVar.setGravity((rf6.a0 ? 3 : 5) | 16);
        bwe.U(xoVar, ave.C6, wueVar);
        boolean z2 = rf6.a0;
        addView(xoVar, g2i.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        wf0Var.getAvatarDrawable().p = 0.8f;
        addView(wf0Var, g2i.d(38, 38.0f, (rf6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != ws7.r4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(72.0f) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    public wf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public xo getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        xo xoVar = this.d;
        if (xoVar == null || xoVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) xoVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(34.0f);
        int i3 = measuredWidth / 2;
        wf0 wf0Var = this.e;
        if (wf0Var.getVisibility() == 0) {
            wf0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(38.0f), TLObject.FLAG_30));
        }
        xo xoVar = this.d;
        if (xoVar.getVisibility() == 0) {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - xoVar.getMeasuredWidth()) - pm.M(8.0f);
        }
        int M = pm.M(12.0f) + xoVar.getMeasuredWidth();
        boolean z = rf6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        xg2 xg2Var = this.n;
        if (xg2Var != null) {
            xg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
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
        xo xoVar = this.d;
        if (xoVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            xoVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
