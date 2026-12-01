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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class nqb extends FrameLayout implements xsb {
    public final hf1 a;
    public final q96 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final atb s;
    public int w;

    public nqb(int i, atb atbVar, Context context) {
        super(context);
        this.c = etb.J6;
        this.e = 10;
        this.f = 17;
        this.s = atbVar;
        q96 q96Var = new q96(this);
        this.b = q96Var;
        hf1 hf1Var = new hf1(this, context, q96Var, atbVar);
        this.a = hf1Var;
        hf1Var.setTextSize(1, 14.0f);
        hf1Var.setGravity(ue6.a0 ? 5 : 3);
        hf1Var.setPadding(0, gl.M(10.0f), 0, gl.M(17.0f));
        hf1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = etb.B6;
        cub.X(hf1Var, i2, atbVar);
        int v0 = etb.v0(i2, atbVar);
        this.w = v0;
        hf1Var.setEmojiColor(v0);
        cub.G(hf1Var, this.c, atbVar);
        hf1Var.setImportantForAccessibility(2);
        float f = i;
        addView(hf1Var, vxe.d(-1, -2.0f, (ue6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = ue6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        hf1 hf1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(hf1Var, (Property<hf1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            hf1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public t96 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        q96 q96Var = this.b;
        if (q96Var != null) {
            canvas.save();
            hf1 hf1Var = this.a;
            canvas.translate(hf1Var.getLeft(), hf1Var.getTop());
            if (q96Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.h), TLObject.FLAG_30));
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
        hf1 hf1Var = this.a;
        if (charSequence == null) {
            hf1Var.setPadding(0, gl.M(2.0f), 0, 0);
        } else {
            hf1Var.setPadding(0, gl.M(this.e), 0, gl.M(this.f));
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
        hf1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        hf1 hf1Var = this.a;
        ColorStateList linkTextColors = hf1Var.getLinkTextColors();
        bub bubVar = cub.a;
        hf1Var.setTag(R.id.theme_bind, null);
        cub.G(hf1Var, this.c, this.s);
        if (linkTextColors != null) {
            hf1Var.setLinkTextColor(linkTextColors);
        }
        hf1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        atb atbVar = this.s;
        hf1 hf1Var = this.a;
        cub.X(hf1Var, i, atbVar);
        hf1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int v0 = etb.v0(etb.B6, this.s);
            hf1 hf1Var = this.a;
            if (hf1Var == null || v0 == this.w) {
                return;
            }
            this.w = v0;
            hf1Var.setEmojiColor(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public nqb(Context context, atb atbVar) {
        this(24, atbVar, context);
    }

    public nqb(Context context) {
        this(24, null, context);
    }
}
