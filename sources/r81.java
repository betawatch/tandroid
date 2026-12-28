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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class r81 extends FrameLayout implements uv7 {
    public l81 a;
    public final wie b;
    public final TextView c;
    public final vo d;
    public final cg0 e;
    public boolean f;
    public boolean h;
    public ji2 n;

    public r81(Context context, wie wieVar) {
        super(context);
        this.b = wieVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        cke.X(textView, aje.A6, wieVar);
        boolean z = ki6.a0;
        addView(textView, nqh.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        vo voVar = new vo(context, true, true, !ki6.a0);
        this.d = voVar;
        voVar.b(0.55f, 320L, h63.h);
        voVar.setTextSize(nm.M(16.0f));
        voVar.setGravity((ki6.a0 ? 3 : 5) | 16);
        cke.U(voVar, aje.C6, wieVar);
        boolean z2 = ki6.a0;
        addView(voVar, nqh.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.getAvatarDrawable().p = 0.8f;
        addView(cg0Var, nqh.d(38, 38.0f, (ki6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != yv7.r4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(72.0f) : 0), getMeasuredHeight() - 1, aje.h0);
        }
    }

    public cg0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public vo getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        vo voVar = this.d;
        if (voVar == null || voVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) voVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(34.0f);
        int i3 = measuredWidth / 2;
        cg0 cg0Var = this.e;
        if (cg0Var.getVisibility() == 0) {
            cg0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(38.0f), TLObject.FLAG_30));
        }
        vo voVar = this.d;
        if (voVar.getVisibility() == 0) {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - voVar.getMeasuredWidth()) - nm.M(8.0f);
        }
        int M = nm.M(12.0f) + voVar.getMeasuredWidth();
        boolean z = ki6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        ji2 ji2Var = this.n;
        if (ji2Var != null) {
            ji2Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(24.0f), TLObject.FLAG_30));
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
        vo voVar = this.d;
        if (voVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            voVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
