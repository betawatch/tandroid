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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class g38 extends FrameLayout {
    public final TextView a;
    public final ko b;
    public final TextView c;
    public final ImageView d;
    public final f38 e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final byte r;
    public boolean s;

    /* JADX WARN: Multi-variable type inference failed */
    public g38(Context context, int i, int i2, boolean z, f6c f6cVar) {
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
            addView(imageView, zdf.d(48, 48.0f, (on6.a0 ? 5 : 3) | 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.X(textView, j6c.A6, f6cVar);
        wz8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = on6.a0;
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
        addView(textView, zdf.d(-1, -2.0f, i3, f, f7, f2, 0.0f));
        ko koVar = new ko(context, false, false, false);
        this.b = koVar;
        koVar.b(0.55f, 320L, i83.h);
        int i5 = j6c.t6;
        m7c.U(koVar, i5, f6cVar);
        koVar.setTextSize(cm.M(13.0f));
        koVar.setGravity(on6.a0 ? 5 : 3);
        koVar.setPadding(0, 0, 0, 0);
        koVar.setEllipsizeByGradient(true);
        boolean z3 = on6.a0;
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
        addView(koVar, zdf.d(-1, -2.0f, i6, f3, f8, f4, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        m7c.X(textView2, i5, f6cVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(on6.a0 ? 5 : 3);
        textView2.setLines(0);
        textView2.setMaxLines(0);
        textView2.setSingleLine(false);
        textView2.setEllipsize(null);
        textView2.setPadding(0, 0, 0, 0);
        textView2.setVisibility(8);
        boolean z4 = on6.a0;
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
        addView(textView2, zdf.d(-2, -2.0f, i7, f5, f9, f6, 0.0f));
        f38 f38Var = new f38(this, context, f6cVar);
        this.e = f38Var;
        int i8 = j6c.G6;
        int i9 = j6c.H6;
        int i10 = j6c.X5;
        f38Var.d(i8, i9, i10, i10);
        addView(f38Var, zdf.d(37, 40.0f, (on6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        f38Var.setFocusable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(CharSequence charSequence, CharSequence charSequence2, int i, boolean z, int i2, boolean z2, boolean z3, boolean z4) {
        this.a.setText(charSequence);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setImageResource(i);
            m7c.s(imageView, j6c.D5, null, PorterDuff.Mode.MULTIPLY);
        }
        boolean z5 = this.s;
        f38 f38Var = this.e;
        f38Var.b(i2, z, z5);
        setMultiline(z2);
        boolean z6 = this.n;
        ko koVar = this.b;
        TextView textView = this.c;
        if (z6) {
            textView.setText(charSequence2);
        } else {
            koVar.c(charSequence2, z4, true);
        }
        if (this.n) {
            koVar = textView;
        }
        koVar.setVisibility(0);
        f38Var.setContentDescription(charSequence);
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
            boolean z = on6.a0;
            ImageView imageView = this.d;
            if (z) {
                M = 0.0f;
            } else {
                M = cm.M(imageView != null ? 64.0f : 20.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(imageView != null ? 64.0f : 20.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
        if (this.h) {
            int M2 = on6.a0 ? cm.M(76.0f) : ny6.y(76.0f, getMeasuredWidth(), 1);
            canvas.drawRect(M2, wz8.E(22.0f, getMeasuredHeight(), 2), M2 + 2, cm.M(22.0f) + r0, j6c.h0);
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
            ko koVar = this.b;
            if (koVar != null && !TextUtils.isEmpty(koVar.getText())) {
                sb.append("\n");
                sb.append(koVar.getText());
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(this.r), TLObject.FLAG_30));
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
        ko koVar = this.b;
        TextView textView = this.c;
        if (z) {
            textView.setVisibility(0);
            koVar.setVisibility(8);
            textView.setPadding(0, 0, 0, cm.M(14.0f));
        } else {
            textView.setVisibility(8);
            koVar.setVisibility(0);
            koVar.setPadding(0, 0, 0, 0);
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

    public g38(Context context) {
        this(context, 21, 70, false, null);
    }
}
