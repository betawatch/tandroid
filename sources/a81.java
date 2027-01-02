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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a81 extends FrameLayout implements fq7 {
    public u71 a;
    public final ave b;
    public final TextView c;
    public final xo d;
    public final vf0 e;
    public boolean f;
    public boolean h;
    public cg2 n;

    public a81(Context context, ave aveVar) {
        super(context);
        this.b = aveVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((md6.a0 ? 5 : 3) | 16);
        fwe.X(textView, eve.A6, aveVar);
        boolean z = md6.a0;
        addView(textView, f2i.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        xo xoVar = new xo(context, true, true, !md6.a0);
        this.d = xoVar;
        xoVar.b(0.55f, 320L, q33.h);
        xoVar.setTextSize(pm.M(16.0f));
        xoVar.setGravity((md6.a0 ? 3 : 5) | 16);
        fwe.U(xoVar, eve.C6, aveVar);
        boolean z2 = md6.a0;
        addView(xoVar, f2i.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        this.e = vf0Var;
        vf0Var.getAvatarDrawable().p = 0.8f;
        addView(vf0Var, f2i.d(38, 38.0f, (md6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != jq7.r4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(72.0f) : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    public vf0 getImageView() {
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
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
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
        vf0 vf0Var = this.e;
        if (vf0Var.getVisibility() == 0) {
            vf0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(38.0f), TLObject.FLAG_30));
        }
        xo xoVar = this.d;
        if (xoVar.getVisibility() == 0) {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - xoVar.getMeasuredWidth()) - pm.M(8.0f);
        }
        int M = pm.M(12.0f) + xoVar.getMeasuredWidth();
        boolean z = md6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        cg2 cg2Var = this.n;
        if (cg2Var != null) {
            cg2Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(24.0f), TLObject.FLAG_30));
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
