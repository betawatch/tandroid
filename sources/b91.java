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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b91 extends FrameLayout implements r18 {
    public w81 a;
    public final f6c b;
    public final TextView c;
    public final ko d;
    public final xf0 e;
    public boolean f;
    public boolean h;
    public ck2 n;

    public b91(Context context, f6c f6cVar) {
        super(context);
        this.b = f6cVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        m7c.X(textView, j6c.A6, f6cVar);
        boolean z = on6.a0;
        addView(textView, zdf.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        ko koVar = new ko(context, true, true, !on6.a0);
        this.d = koVar;
        koVar.b(0.55f, 320L, i83.h);
        koVar.setTextSize(cm.M(16.0f));
        koVar.setGravity((on6.a0 ? 3 : 5) | 16);
        m7c.U(koVar, j6c.C6, f6cVar);
        boolean z2 = on6.a0;
        addView(koVar, zdf.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        xf0Var.getAvatarDrawable().p = 0.8f;
        addView(xf0Var, zdf.d(38, 38.0f, (on6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != v18.n4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(72.0f) : 0), getMeasuredHeight() - 1, j6c.h0);
        }
    }

    public xf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public ko getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        ko koVar = this.d;
        if (koVar == null || koVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) koVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cm.M(34.0f);
        int i3 = measuredWidth / 2;
        xf0 xf0Var = this.e;
        if (xf0Var.getVisibility() == 0) {
            xf0Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(38.0f), TLObject.FLAG_30));
        }
        ko koVar = this.d;
        if (koVar.getVisibility() == 0) {
            koVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - koVar.getMeasuredWidth()) - cm.M(8.0f);
        }
        int M = cm.M(12.0f) + koVar.getMeasuredWidth();
        boolean z = on6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        ck2 ck2Var = this.n;
        if (ck2Var != null) {
            ck2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(24.0f), TLObject.FLAG_30));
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
        ko koVar = this.d;
        if (koVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            koVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
