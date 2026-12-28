// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class jge extends FrameLayout implements tie {
    public final kg1 a;
    public final hd6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final wie s;
    public int w;

    public jge(int i, wie wieVar, Context context) {
        super(context);
        this.c = aje.D6;
        this.e = 10;
        this.f = 17;
        this.s = wieVar;
        hd6 hd6Var = new hd6(this);
        this.b = hd6Var;
        kg1 kg1Var = new kg1(this, context, hd6Var, wieVar);
        this.a = kg1Var;
        kg1Var.setTextSize(1, 14.0f);
        kg1Var.setGravity(ki6.a0 ? 5 : 3);
        kg1Var.setPadding(0, nm.M(10.0f), 0, nm.M(17.0f));
        kg1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = aje.v6;
        cke.X(kg1Var, i2, wieVar);
        int u0 = aje.u0(i2, wieVar);
        this.w = u0;
        kg1Var.setEmojiColor(u0);
        cke.G(kg1Var, this.c, wieVar);
        kg1Var.setImportantForAccessibility(2);
        float f = i;
        addView(kg1Var, nqh.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = ki6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        kg1 kg1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(kg1Var, (Property<kg1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            kg1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public kd6 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        hd6 hd6Var = this.b;
        if (hd6Var != null) {
            canvas.save();
            kg1 kg1Var = this.a;
            canvas.translate(kg1Var.getLeft(), kg1Var.getTop());
            if (hd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TextView.class.getName());
        accessibilityNodeInfo.setText(this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.h;
        if (i3 == -1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), TLObject.FLAG_30);
        } else if (i3 != 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.h), TLObject.FLAG_30));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        }
    }

    public void setBottomPadding(int i) {
        this.f = i;
    }

    public void setFixedSize(int i) {
        this.h = i;
    }

    public void setLinkTextColorKey(int i) {
        this.c = i;
    }

    public void setLinkTextRippleColor(Integer num) {
        this.d = num;
    }

    public void setText(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.r)) {
            return;
        }
        this.r = charSequence;
        kg1 kg1Var = this.a;
        if (charSequence == null) {
            kg1Var.setPadding(0, nm.M(2.0f), 0, 0);
        } else {
            kg1Var.setPadding(0, nm.M(this.e), 0, nm.M(this.f));
        }
        SpannableString spannableString = null;
        if (charSequence != null) {
            int length = charSequence.length();
            for (int i = 0; i < length - 1; i++) {
                if (charSequence.charAt(i) == '\n') {
                    int i2 = i + 1;
                    if (charSequence.charAt(i2) == '\n') {
                        if (spannableString == null) {
                            spannableString = new SpannableString(charSequence);
                        }
                        spannableString.setSpan(new AbsoluteSizeSpan(10, true), i2, i + 2, 33);
                    }
                }
            }
        }
        if (spannableString != null) {
            charSequence = spannableString;
        }
        kg1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        kg1 kg1Var = this.a;
        ColorStateList linkTextColors = kg1Var.getLinkTextColors();
        bke bkeVar = cke.a;
        kg1Var.setTag(R.id.theme_bind, null);
        cke.G(kg1Var, this.c, this.s);
        if (linkTextColors != null) {
            kg1Var.setLinkTextColor(linkTextColors);
        }
        kg1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        wie wieVar = this.s;
        kg1 kg1Var = this.a;
        cke.X(kg1Var, i, wieVar);
        kg1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = aje.u0(aje.v6, this.s);
            kg1 kg1Var = this.a;
            if (kg1Var == null || u0 == this.w) {
                return;
            }
            this.w = u0;
            kg1Var.setEmojiColor(u0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public jge(Context context, wie wieVar) {
        this(24, wieVar, context);
    }

    public jge(Context context) {
        this(24, null, context);
    }
}
