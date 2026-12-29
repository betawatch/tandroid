// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class gh0 extends FrameLayout {
    public final ule a;
    public final sd0 b;
    public final cg0 c;
    public final eh0 d;
    public final bwa e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public gh0(Context context, ule uleVar) {
        super(context);
        sd0 sd0Var = new sd0((ule) null);
        this.b = sd0Var;
        this.h = new Paint(1);
        this.a = uleVar;
        View view = new View(context);
        this.r = view;
        addView(view, euh.o(-1, -1));
        ane.h(yle.b5, uleVar, view);
        sd0Var.r = nm.M(40.0f);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var);
        eh0 eh0Var = new eh0(context, (byte) 0);
        this.d = eh0Var;
        ex7.i(eh0Var);
        ex7.i(cg0Var);
        eh0Var.setTextSize(16);
        int i = yle.d5;
        ane.W(eh0Var, i, uleVar);
        eh0Var.setGravity(fj6.a0 ? 5 : 3);
        addView(eh0Var);
        bwa bwaVar = new bwa(context);
        this.e = bwaVar;
        bwaVar.setTextSize(14);
        ane.W(bwaVar, i, uleVar);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        addView(bwaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(nm.M(20.0f));
        ane.O(radioButton, yle.d7, yle.y5, uleVar);
        addView(radioButton);
        d();
        if (b()) {
            return;
        }
        radioButton.setVisibility(8);
    }

    public int a() {
        return 0;
    }

    public boolean b() {
        return false;
    }

    public void c(boolean z, boolean z2) {
        RadioButton radioButton = this.f;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, true);
        }
    }

    public void d() {
        float f;
        float f2;
        float f3;
        float f4;
        this.c.setLayoutParams(euh.d(40, 40.0f, (fj6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = fj6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (fj6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(euh.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = fj6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (fj6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(euh.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = fj6.a0;
        this.f.setLayoutParams(euh.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = yle.u0(yle.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? ex7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (fj6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(nm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        to2 to2Var = new to2(2, drawable);
        drawable.setBounds(0, nm.M(1.0f), nm.M(11.0f), nm.M(12.0f));
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(getFullHeight()), TLObject.FLAG_30));
    }

    public void setCellBackgroundVisible(boolean z) {
        this.r.setVisibility(z ? 0 : 8);
    }

    public void setDivider(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        bwa bwaVar = this.e;
        eh0 eh0Var = this.d;
        if (isEmpty) {
            eh0Var.setTranslationY(0.0f);
            bwaVar.setVisibility(8);
        } else {
            eh0Var.setTranslationY(nm.M(-9.0f));
            bwaVar.setTranslationY(nm.M(12.0f));
            bwaVar.l(charSequence, false);
            bwaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (fj6.a0) {
                eh0Var.setTranslationX(nm.M(40.0f));
                bwaVar.setTranslationX(nm.M(40.0f));
            } else {
                eh0Var.setTranslationX(nm.M(-40.0f));
                bwaVar.setTranslationX(nm.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        ane.W(this.e, i, this.a);
    }
}
