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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h81 extends FrameLayout implements zu7 {
    public c81 a;
    public final iwb b;
    public final TextView c;
    public final io d;
    public final lf0 e;
    public boolean f;
    public boolean h;
    public mi2 n;

    public h81(Context context, iwb iwbVar) {
        super(context);
        this.b = iwbVar;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setSingleLine();
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((kh6.a0 ? 5 : 3) | 16);
        lxb.X(textView, nwb.G6, iwbVar);
        boolean z = kh6.a0;
        addView(textView, k1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 21.0f : 72.0f, 0.0f, z ? 72.0f : 21.0f, 0.0f));
        io ioVar = new io(context, true, true, !kh6.a0);
        this.d = ioVar;
        ioVar.b(0.55f, 320L, t63.h);
        ioVar.setTextSize(bm.M(16.0f));
        ioVar.setGravity((kh6.a0 ? 3 : 5) | 16);
        lxb.U(ioVar, nwb.I6, iwbVar);
        boolean z2 = kh6.a0;
        addView(ioVar, k1f.d(-2, -1.0f, (z2 ? 3 : 5) | 48, z2 ? 21.0f : 72.0f, 0.0f, z2 ? 72.0f : 21.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.getAvatarDrawable().p = 0.8f;
        addView(lf0Var, k1f.d(38, 38.0f, (kh6.a0 ? 5 : 3) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        if (i != dv7.n4 || (textView = this.c) == null) {
            return;
        }
        textView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(72.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
        }
    }

    public lf0 getImageView() {
        return this.e;
    }

    public TextView getTextView() {
        return this.c;
    }

    public io getValueTextView() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.n4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.c.getText());
        io ioVar = this.d;
        if (ioVar == null || ioVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) ioVar.getText());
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
        lf0 lf0Var = this.e;
        if (lf0Var.getVisibility() == 0) {
            lf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(38.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(38.0f), TLObject.FLAG_30));
        }
        io ioVar = this.d;
        if (ioVar.getVisibility() == 0) {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = (measuredWidth - ioVar.getMeasuredWidth()) - bm.M(8.0f);
        }
        int M = bm.M(12.0f) + ioVar.getMeasuredWidth();
        boolean z = kh6.a0;
        TextView textView = this.c;
        if (z) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = M;
        } else {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = M;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth - M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        mi2 mi2Var = this.n;
        if (mi2Var != null) {
            mi2Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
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
        io ioVar = this.d;
        if (ioVar.getVisibility() == 0) {
            if (!z && this.h) {
                f = 0.5f;
            }
            ioVar.setAlpha(f);
        }
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        this.d.setTextColor(i);
    }
}
