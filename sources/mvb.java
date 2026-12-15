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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class mvb extends FrameLayout implements vxb {
    public final gg1 a;
    public final cd6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final yxb s;
    public int w;

    public mvb(int i, yxb yxbVar, Context context) {
        super(context);
        this.c = cyb.D6;
        this.e = 10;
        this.f = 17;
        this.s = yxbVar;
        cd6 cd6Var = new cd6(this);
        this.b = cd6Var;
        gg1 gg1Var = new gg1(this, context, cd6Var, yxbVar);
        this.a = gg1Var;
        gg1Var.setTextSize(1, 14.0f);
        gg1Var.setGravity(hi6.a0 ? 5 : 3);
        gg1Var.setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
        gg1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = cyb.v6;
        ezb.X(gg1Var, i2, yxbVar);
        int u0 = cyb.u0(i2, yxbVar);
        this.w = u0;
        gg1Var.setEmojiColor(u0);
        ezb.G(gg1Var, this.c, yxbVar);
        gg1Var.setImportantForAccessibility(2);
        float f = i;
        addView(gg1Var, h3f.d(-1, -2.0f, (hi6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = hi6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        gg1 gg1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(gg1Var, (Property<gg1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            gg1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public fd6 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        cd6 cd6Var = this.b;
        if (cd6Var != null) {
            canvas.save();
            gg1 gg1Var = this.a;
            canvas.translate(gg1Var.getLeft(), gg1Var.getTop());
            if (cd6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.h), TLObject.FLAG_30));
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
        gg1 gg1Var = this.a;
        if (charSequence == null) {
            gg1Var.setPadding(0, bm.M(2.0f), 0, 0);
        } else {
            gg1Var.setPadding(0, bm.M(this.e), 0, bm.M(this.f));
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
        gg1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        gg1 gg1Var = this.a;
        ColorStateList linkTextColors = gg1Var.getLinkTextColors();
        dzb dzbVar = ezb.a;
        gg1Var.setTag(R.id.theme_bind, null);
        ezb.G(gg1Var, this.c, this.s);
        if (linkTextColors != null) {
            gg1Var.setLinkTextColor(linkTextColors);
        }
        gg1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        yxb yxbVar = this.s;
        gg1 gg1Var = this.a;
        ezb.X(gg1Var, i, yxbVar);
        gg1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = cyb.u0(cyb.v6, this.s);
            gg1 gg1Var = this.a;
            if (gg1Var == null || u0 == this.w) {
                return;
            }
            this.w = u0;
            gg1Var.setEmojiColor(u0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public void a() {
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b() {
    }

    public mvb(Context context, yxb yxbVar) {
        this(24, yxbVar, context);
    }

    public mvb(Context context) {
        this(24, null, context);
    }
}
