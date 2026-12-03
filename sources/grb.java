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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class grb extends FrameLayout implements ptb {
    public final vf1 a;
    public final la6 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final stb s;
    public int w;

    public grb(int i, stb stbVar, Context context) {
        super(context);
        this.c = wtb.J6;
        this.e = 10;
        this.f = 17;
        this.s = stbVar;
        la6 la6Var = new la6(this);
        this.b = la6Var;
        vf1 vf1Var = new vf1(this, context, la6Var, stbVar);
        this.a = vf1Var;
        vf1Var.setTextSize(1, 14.0f);
        vf1Var.setGravity(qf6.a0 ? 5 : 3);
        vf1Var.setPadding(0, pl.M(10.0f), 0, pl.M(17.0f));
        vf1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = wtb.B6;
        uub.X(vf1Var, i2, stbVar);
        int v0 = wtb.v0(i2, stbVar);
        this.w = v0;
        vf1Var.setEmojiColor(v0);
        uub.G(vf1Var, this.c, stbVar);
        vf1Var.setImportantForAccessibility(2);
        float f = i;
        addView(vf1Var, sye.d(-1, -2.0f, (qf6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = qf6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        vf1 vf1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(vf1Var, (Property<vf1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            vf1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public oa6 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        la6 la6Var = this.b;
        if (la6Var != null) {
            canvas.save();
            vf1 vf1Var = this.a;
            canvas.translate(vf1Var.getLeft(), vf1Var.getTop());
            if (la6Var.g(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(this.h), TLObject.FLAG_30));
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
        vf1 vf1Var = this.a;
        if (charSequence == null) {
            vf1Var.setPadding(0, pl.M(2.0f), 0, 0);
        } else {
            vf1Var.setPadding(0, pl.M(this.e), 0, pl.M(this.f));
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
        vf1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        vf1 vf1Var = this.a;
        ColorStateList linkTextColors = vf1Var.getLinkTextColors();
        tub tubVar = uub.a;
        vf1Var.setTag(R.id.theme_bind, null);
        uub.G(vf1Var, this.c, this.s);
        if (linkTextColors != null) {
            vf1Var.setLinkTextColor(linkTextColors);
        }
        vf1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        stb stbVar = this.s;
        vf1 vf1Var = this.a;
        uub.X(vf1Var, i, stbVar);
        vf1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int v0 = wtb.v0(wtb.B6, this.s);
            vf1 vf1Var = this.a;
            if (vf1Var == null || v0 == this.w) {
                return;
            }
            this.w = v0;
            vf1Var.setEmojiColor(v0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public void a() {
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b() {
    }

    public grb(Context context, stb stbVar) {
        this(24, stbVar, context);
    }

    public grb(Context context) {
        this(24, null, context);
    }
}
