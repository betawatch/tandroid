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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ond extends FrameLayout implements ypd {
    public final rh1 a;
    public final kj6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final bqd s;
    public int w;

    public ond(int i, bqd bqdVar, Context context) {
        super(context);
        this.c = fqd.D6;
        this.e = 10;
        this.f = 17;
        this.s = bqdVar;
        kj6 kj6Var = new kj6(this);
        this.b = kj6Var;
        rh1 rh1Var = new rh1(this, context, kj6Var, bqdVar);
        this.a = rh1Var;
        rh1Var.setTextSize(1, 14.0f);
        rh1Var.setGravity(oo6.a0 ? 5 : 3);
        rh1Var.setPadding(0, an.M(10.0f), 0, an.M(17.0f));
        rh1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = fqd.v6;
        hrd.X(rh1Var, i2, bqdVar);
        int u0 = fqd.u0(i2, bqdVar);
        this.w = u0;
        rh1Var.setEmojiColor(u0);
        hrd.G(rh1Var, this.c, bqdVar);
        rh1Var.setImportantForAccessibility(2);
        float f = i;
        addView(rh1Var, hyg.d(-1, -2.0f, (oo6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = oo6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        rh1 rh1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(rh1Var, (Property<rh1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            rh1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public nj6 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kj6 kj6Var = this.b;
        if (kj6Var != null) {
            canvas.save();
            rh1 rh1Var = this.a;
            canvas.translate(rh1Var.getLeft(), rh1Var.getTop());
            if (kj6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.h), TLObject.FLAG_30));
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
        rh1 rh1Var = this.a;
        if (charSequence == null) {
            rh1Var.setPadding(0, an.M(2.0f), 0, 0);
        } else {
            rh1Var.setPadding(0, an.M(this.e), 0, an.M(this.f));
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
        rh1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        rh1 rh1Var = this.a;
        ColorStateList linkTextColors = rh1Var.getLinkTextColors();
        grd grdVar = hrd.a;
        rh1Var.setTag(R.id.theme_bind, null);
        hrd.G(rh1Var, this.c, this.s);
        if (linkTextColors != null) {
            rh1Var.setLinkTextColor(linkTextColors);
        }
        rh1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        bqd bqdVar = this.s;
        rh1 rh1Var = this.a;
        hrd.X(rh1Var, i, bqdVar);
        rh1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = fqd.u0(fqd.v6, this.s);
            rh1 rh1Var = this.a;
            if (rh1Var == null || u0 == this.w) {
                return;
            }
            this.w = u0;
            rh1Var.setEmojiColor(u0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    public ond(Context context, bqd bqdVar) {
        this(24, bqdVar, context);
    }

    public ond(Context context) {
        this(24, null, context);
    }
}
