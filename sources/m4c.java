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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class m4c extends FrameLayout implements w6c {
    public final wh1 a;
    public final qj6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final z6c s;
    public int w;

    public m4c(int i, z6c z6cVar, Context context) {
        super(context);
        this.c = d7c.D6;
        this.e = 10;
        this.f = 17;
        this.s = z6cVar;
        qj6 qj6Var = new qj6(this);
        this.b = qj6Var;
        wh1 wh1Var = new wh1(this, context, qj6Var, z6cVar);
        this.a = wh1Var;
        wh1Var.setTextSize(1, 14.0f);
        wh1Var.setGravity(uo6.a0 ? 5 : 3);
        wh1Var.setPadding(0, cn.M(10.0f), 0, cn.M(17.0f));
        wh1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = d7c.v6;
        f8c.X(wh1Var, i2, z6cVar);
        int u0 = d7c.u0(i2, z6cVar);
        this.w = u0;
        wh1Var.setEmojiColor(u0);
        f8c.G(wh1Var, this.c, z6cVar);
        wh1Var.setImportantForAccessibility(2);
        float f = i;
        addView(wh1Var, eff.d(-1, -2.0f, (uo6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = uo6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        wh1 wh1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(wh1Var, (Property<wh1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            wh1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public tj6 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        qj6 qj6Var = this.b;
        if (qj6Var != null) {
            canvas.save();
            wh1 wh1Var = this.a;
            canvas.translate(wh1Var.getLeft(), wh1Var.getTop());
            if (qj6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(this.h), TLObject.FLAG_30));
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
        wh1 wh1Var = this.a;
        if (charSequence == null) {
            wh1Var.setPadding(0, cn.M(2.0f), 0, 0);
        } else {
            wh1Var.setPadding(0, cn.M(this.e), 0, cn.M(this.f));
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
        wh1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        wh1 wh1Var = this.a;
        ColorStateList linkTextColors = wh1Var.getLinkTextColors();
        e8c e8cVar = f8c.a;
        wh1Var.setTag(R.id.theme_bind, null);
        f8c.G(wh1Var, this.c, this.s);
        if (linkTextColors != null) {
            wh1Var.setLinkTextColor(linkTextColors);
        }
        wh1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        z6c z6cVar = this.s;
        wh1 wh1Var = this.a;
        f8c.X(wh1Var, i, z6cVar);
        wh1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = d7c.u0(d7c.v6, this.s);
            wh1 wh1Var = this.a;
            if (wh1Var == null || u0 == this.w) {
                return;
            }
            this.w = u0;
            wh1Var.setEmojiColor(u0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public m4c(Context context, z6c z6cVar) {
        this(24, z6cVar, context);
    }

    public m4c(Context context) {
        this(24, null, context);
    }
}
