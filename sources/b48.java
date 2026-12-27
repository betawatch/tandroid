// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class b48 extends FrameLayout {
    public final TextView a;
    public final ip b;
    public final TextView c;
    public final ImageView d;
    public final a48 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final byte r;
    public boolean s;

    /* JADX WARN: Multi-variable type inference failed */
    public b48(int i, int i2, bqd bqdVar, Context context, boolean z) {
        super(context);
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        this.h = true;
        setWillNotDraw(false);
        this.r = i2;
        if (z) {
            ImageView imageView = new ImageView(context);
            this.d = imageView;
            imageView.setFocusable(false);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(imageView, hyg.d(48, 48.0f, (oo6.a0 ? 5 : 3) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.a = textView;
        hrd.X(textView, fqd.A6, bqdVar);
        g09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((oo6.a0 ? 5 : 3) | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = oo6.a0;
        int i3 = (z2 ? 5 : 3) | 48;
        if (z2) {
            f = 80.0f;
        } else {
            f = z ? 64 : i;
        }
        int i4 = (i2 - 70) / 2;
        float f7 = i4 + 13;
        if (z2) {
            f2 = z ? 64 : i;
        } else {
            f2 = 80.0f;
        }
        addView(textView, hyg.d(-1, -2.0f, i3, f, f7, f2, 0.0f));
        ip ipVar = new ip(context, false, false, false);
        this.b = ipVar;
        ipVar.b(0.55f, 320L, c93.h);
        int i5 = fqd.t6;
        hrd.U(ipVar, i5, bqdVar);
        ipVar.setTextSize(an.M(13.0f));
        ipVar.setGravity(oo6.a0 ? 5 : 3);
        ipVar.setPadding(0, 0, 0, 0);
        ipVar.setEllipsizeByGradient(true);
        boolean z3 = oo6.a0;
        int i6 = (z3 ? 5 : 3) | 48;
        if (z3) {
            f3 = 80.0f;
        } else {
            f3 = z ? 64 : i;
        }
        float f8 = (29 - (z ? 2 : 0)) + i4;
        if (z3) {
            f4 = z ? 64 : i;
        } else {
            f4 = 80.0f;
        }
        addView(ipVar, hyg.d(-1, -2.0f, i6, f3, f8, f4, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        hrd.X(textView2, i5, bqdVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(oo6.a0 ? 5 : 3);
        textView2.setLines(0);
        textView2.setMaxLines(0);
        textView2.setSingleLine(false);
        textView2.setEllipsize(null);
        textView2.setPadding(0, 0, 0, 0);
        textView2.setVisibility(8);
        boolean z4 = oo6.a0;
        int i7 = (z4 ? 5 : 3) | 48;
        if (z4) {
            f5 = 80.0f;
        } else {
            f5 = z ? 64 : i;
        }
        float f9 = (38 - (z ? 2 : 0)) + i4;
        if (z4) {
            f6 = z ? 64 : i;
        } else {
            f6 = 80.0f;
        }
        addView(textView2, hyg.d(-2, -2.0f, i7, f5, f9, f6, 0.0f));
        a48 a48Var = new a48(this, context, bqdVar);
        this.e = a48Var;
        int i8 = fqd.G6;
        int i9 = fqd.H6;
        int i10 = fqd.X5;
        a48Var.d(i8, i9, i10, i10);
        addView(a48Var, hyg.d(37, 40.0f, (oo6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        a48Var.setFocusable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(CharSequence charSequence, CharSequence charSequence2, int i, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
        this.a.setText(charSequence);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(i);
            hrd.s(imageView, fqd.D5, null, PorterDuff.Mode.MULTIPLY);
        }
        boolean z5 = this.s;
        a48 a48Var = this.e;
        a48Var.b(i2, z, z5);
        setMultiline(z2);
        boolean z6 = this.n;
        ip ipVar = this.b;
        TextView textView = this.c;
        if (z6) {
            textView.setText(charSequence2);
        } else {
            ipVar.c(charSequence2, z4, true);
        }
        if (this.n) {
            ipVar = textView;
        }
        ipVar.setVisibility(0);
        a48Var.setContentDescription(charSequence);
        this.f = z3;
    }

    public Switch getCheckBox() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.f) {
            boolean z = oo6.a0;
            ImageView imageView = this.d;
            if (z) {
                M = 0.0f;
            } else {
                M = an.M(imageView != null ? 64.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (oo6.a0) {
                i = an.M(imageView != null ? 64.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, fqd.h0);
        }
        if (this.h) {
            int M2 = oo6.a0 ? an.M(76.0f) : cz6.z(76.0f, getMeasuredWidth(), 1);
            canvas.drawRect(M2, g09.E(22.0f, getMeasuredHeight(), 2), M2 + 2, an.M(22.0f) + r0, fqd.h0);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.getText());
        if (this.n) {
            TextView textView = this.c;
            if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                sb.append("\n");
                sb.append(textView.getText());
            }
        } else {
            ip ipVar = this.b;
            if (ipVar != null && !TextUtils.isEmpty(ipVar.getText())) {
                sb.append("\n");
                sb.append(ipVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.h);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.n) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.r), TLObject.FLAG_30));
        }
    }

    public void setAnimationsEnabled(boolean z) {
        this.s = z;
    }

    public void setChecked(boolean z) {
        this.e.c(z, true);
    }

    public void setDrawLine(boolean z) {
        this.h = z;
    }

    public void setMultiline(boolean z) {
        this.n = z;
        ip ipVar = this.b;
        TextView textView = this.c;
        if (z) {
            textView.setVisibility(0);
            ipVar.setVisibility(8);
            textView.setPadding(0, 0, 0, an.M(14.0f));
        } else {
            textView.setVisibility(8);
            ipVar.setVisibility(0);
            ipVar.setPadding(0, 0, 0, 0);
        }
    }

    public void setValue(CharSequence charSequence) {
        if (this.n) {
            this.c.setText(charSequence);
        } else {
            this.b.c(charSequence, true, true);
        }
    }

    public int a(int i) {
        return i;
    }

    public b48(Context context) {
        this(21, 70, null, context, false);
    }
}
