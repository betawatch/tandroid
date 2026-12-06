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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class c81 extends FrameLayout implements ut7 {
    public x71 a;
    public final nvb b;
    public final TextView c;
    public final ao d;
    public final gf0 e;
    public boolean f;
    public boolean h;
    public ii2 n;

    public c81(Context context, nvb nvbVar) {
        super(context);
        this.b = nvbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fg6.a0 ? 5 : 3) | 16);
        qwb.X(textView, svb.G6, nvbVar);
        boolean z = fg6.a0;
        addView(textView, n0f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        ao aoVar = new ao(context, true, true, !fg6.a0);
        this.d = aoVar;
        aoVar.b(0.55f, 320L, n63.h);
        aoVar.setTextSize(ul.M(16.0f));
        aoVar.setGravity((fg6.a0 ? 3 : 5) | 16);
        qwb.U(aoVar, svb.I6, nvbVar);
        boolean z2 = fg6.a0;
        addView(aoVar, n0f.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        gf0Var.getAvatarDrawable().p = 0.8f;
        addView(gf0Var, n0f.d(38, 38.0f, (fg6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != yt7.n4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(72.0f) : 0), getMeasuredHeight() - 1, svb.j0);
        }
    }

    public gf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public ao getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.e().n(this, yt7.n4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        ao aoVar = this.d;
        if (aoVar == null || aoVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) aoVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(50.0f) + (this.f ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ul.M(34.0f);
        int i3 = measuredWidth / 2;
        gf0 gf0Var = this.e;
        if (gf0Var.getVisibility() == 0) {
            gf0Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(38.0f), TLObject.FLAG_30));
        }
        ao aoVar = this.d;
        if (aoVar.getVisibility() == 0) {
            aoVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - aoVar.getMeasuredWidth()) - ul.M(8.0f);
        }
        int M = ul.M(12.0f) + aoVar.getMeasuredWidth();
        boolean z = fg6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        ii2 ii2Var = this.n;
        if (ii2Var != null) {
            ii2Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), TLObject.FLAG_30));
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
        ao aoVar = this.d;
        if (aoVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            aoVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
