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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class job extends FrameLayout implements tqb {
    public final tf1 a;
    public final k86 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final wqb s;
    public int w;

    public job(int i, wqb wqbVar, Context context) {
        super(context);
        this.c = brb.J6;
        this.e = 10;
        this.f = 17;
        this.s = wqbVar;
        k86 k86Var = new k86(this);
        this.b = k86Var;
        tf1 tf1Var = new tf1(this, context, k86Var, wqbVar);
        this.a = tf1Var;
        tf1Var.setTextSize(1, 14.0f);
        tf1Var.setGravity(nd6.a0 ? 5 : 3);
        tf1Var.setPadding(0, hm.L(10.0f), 0, hm.L(17.0f));
        tf1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = brb.B6;
        asb.X(tf1Var, i2, wqbVar);
        int v0 = brb.v0(i2, wqbVar);
        this.w = v0;
        tf1Var.setEmojiColor(v0);
        asb.G(tf1Var, this.c, wqbVar);
        tf1Var.setImportantForAccessibility(2);
        float f = i;
        addView(tf1Var, dve.d(-1, -2.0f, (nd6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = nd6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        tf1 tf1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(tf1Var, (Property<tf1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            tf1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public n86 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        k86 k86Var = this.b;
        if (k86Var != null) {
            canvas.save();
            tf1 tf1Var = this.a;
            canvas.translate(tf1Var.getLeft(), tf1Var.getTop());
            if (k86Var.g(canvas)) {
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
    public final void onMeasure(int i, int i2) {
        int i3 = this.h;
        if (i3 == -1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), TLObject.FLAG_30);
        } else if (i3 != 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(this.h), TLObject.FLAG_30));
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
        tf1 tf1Var = this.a;
        if (charSequence == null) {
            tf1Var.setPadding(0, hm.L(2.0f), 0, 0);
        } else {
            tf1Var.setPadding(0, hm.L(this.e), 0, hm.L(this.f));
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
        tf1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        tf1 tf1Var = this.a;
        ColorStateList linkTextColors = tf1Var.getLinkTextColors();
        zrb zrbVar = asb.a;
        tf1Var.setTag(R.id.theme_bind, null);
        asb.G(tf1Var, this.c, this.s);
        if (linkTextColors != null) {
            tf1Var.setLinkTextColor(linkTextColors);
        }
        tf1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        wqb wqbVar = this.s;
        tf1 tf1Var = this.a;
        asb.X(tf1Var, i, wqbVar);
        tf1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int v0 = brb.v0(brb.B6, this.s);
            tf1 tf1Var = this.a;
            if (tf1Var == null || v0 == this.w) {
                return;
            }
            this.w = v0;
            tf1Var.setEmojiColor(v0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public job(Context context, wqb wqbVar) {
        this(24, wqbVar, context);
    }

    public job(Context context) {
        this(24, null, context);
    }
}
