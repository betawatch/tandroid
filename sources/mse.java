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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class mse extends FrameLayout implements xue {
    public final qf1 a;
    public final u76 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final ave s;
    public int w;

    public mse(int i, ave aveVar, Context context) {
        super(context);
        this.c = eve.D6;
        this.e = 10;
        this.f = 17;
        this.s = aveVar;
        u76 u76Var = new u76(this);
        this.b = u76Var;
        qf1 qf1Var = new qf1(this, context, u76Var, aveVar);
        this.a = qf1Var;
        qf1Var.setTextSize(1, 14.0f);
        qf1Var.setGravity(md6.a0 ? 5 : 3);
        qf1Var.setPadding(0, pm.M(10.0f), 0, pm.M(17.0f));
        qf1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = eve.v6;
        fwe.X(qf1Var, i2, aveVar);
        int u0 = eve.u0(i2, aveVar);
        this.w = u0;
        qf1Var.setEmojiColor(u0);
        fwe.G(qf1Var, this.c, aveVar);
        qf1Var.setImportantForAccessibility(2);
        float f = i;
        addView(qf1Var, f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = md6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        qf1 qf1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(qf1Var, (Property<qf1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            qf1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public x76 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        u76 u76Var = this.b;
        if (u76Var != null) {
            canvas.save();
            qf1 qf1Var = this.a;
            canvas.translate(qf1Var.getLeft(), qf1Var.getTop());
            if (u76Var.h(canvas)) {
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
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.h), TLObject.FLAG_30));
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
        qf1 qf1Var = this.a;
        if (charSequence == null) {
            qf1Var.setPadding(0, pm.M(2.0f), 0, 0);
        } else {
            qf1Var.setPadding(0, pm.M(this.e), 0, pm.M(this.f));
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
        qf1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        qf1 qf1Var = this.a;
        ColorStateList linkTextColors = qf1Var.getLinkTextColors();
        ewe eweVar = fwe.a;
        qf1Var.setTag(R.id.theme_bind, null);
        fwe.G(qf1Var, this.c, this.s);
        if (linkTextColors != null) {
            qf1Var.setLinkTextColor(linkTextColors);
        }
        qf1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        ave aveVar = this.s;
        qf1 qf1Var = this.a;
        fwe.X(qf1Var, i, aveVar);
        qf1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int u0 = eve.u0(eve.v6, this.s);
            qf1 qf1Var = this.a;
            if (qf1Var == null || u0 == this.w) {
                return;
            }
            this.w = u0;
            qf1Var.setEmojiColor(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public mse(Context context, ave aveVar) {
        this(24, aveVar, context);
    }

    public mse(Context context) {
        this(24, null, context);
    }
}
