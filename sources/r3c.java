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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class r3c extends FrameLayout implements c6c {
    public final ah1 a;
    public final ji6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final f6c s;
    public int w;

    public r3c(int i, f6c f6cVar, Context context) {
        super(context);
        this.c = j6c.D6;
        this.e = 10;
        this.f = 17;
        this.s = f6cVar;
        ji6 ji6Var = new ji6(this);
        this.b = ji6Var;
        ah1 ah1Var = new ah1(this, context, ji6Var, f6cVar);
        this.a = ah1Var;
        ah1Var.setTextSize(1, 14.0f);
        ah1Var.setGravity(on6.a0 ? 5 : 3);
        ah1Var.setPadding(0, cm.M(10.0f), 0, cm.M(17.0f));
        ah1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = j6c.v6;
        m7c.X(ah1Var, i2, f6cVar);
        int u0 = j6c.u0(i2, f6cVar);
        this.w = u0;
        ah1Var.setEmojiColor(u0);
        m7c.G(ah1Var, this.c, f6cVar);
        ah1Var.setImportantForAccessibility(2);
        float f = i;
        addView(ah1Var, zdf.d(-1, -2.0f, (on6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = on6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        ah1 ah1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(ah1Var, (Property<ah1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            ah1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public mi6 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ji6 ji6Var = this.b;
        if (ji6Var != null) {
            canvas.save();
            ah1 ah1Var = this.a;
            canvas.translate(ah1Var.getLeft(), ah1Var.getTop());
            if (ji6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(this.h), TLObject.FLAG_30));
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
        ah1 ah1Var = this.a;
        if (charSequence == null) {
            ah1Var.setPadding(0, cm.M(2.0f), 0, 0);
        } else {
            ah1Var.setPadding(0, cm.M(this.e), 0, cm.M(this.f));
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
        ah1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        ah1 ah1Var = this.a;
        ColorStateList linkTextColors = ah1Var.getLinkTextColors();
        l7c l7cVar = m7c.a;
        ah1Var.setTag(R.id.theme_bind, null);
        m7c.G(ah1Var, this.c, this.s);
        if (linkTextColors != null) {
            ah1Var.setLinkTextColor(linkTextColors);
        }
        ah1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        f6c f6cVar = this.s;
        ah1 ah1Var = this.a;
        m7c.X(ah1Var, i, f6cVar);
        ah1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = j6c.u0(j6c.v6, this.s);
            ah1 ah1Var = this.a;
            if (ah1Var == null || u0 == this.w) {
                return;
            }
            this.w = u0;
            ah1Var.setEmojiColor(u0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public r3c(Context context, f6c f6cVar) {
        this(24, f6cVar, context);
    }

    public r3c(Context context) {
        this(24, null, context);
    }
}
