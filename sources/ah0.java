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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ah0 extends FrameLayout {
    public final wue a;
    public final nd0 b;
    public final wf0 c;
    public final yg0 d;
    public final kpa e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public ah0(Context context, wue wueVar) {
        super(context);
        nd0 nd0Var = new nd0((wue) null);
        this.b = nd0Var;
        this.h = new Paint(1);
        this.a = wueVar;
        View view = new View(context);
        this.r = view;
        addView(view, g2i.o(-1, -1));
        bwe.h(ave.b5, wueVar, view);
        nd0Var.r = pm.M(40.0f);
        wf0 wf0Var = new wf0(context);
        this.c = wf0Var;
        wf0Var.setRoundRadius(pm.M(20.0f));
        addView(wf0Var);
        yg0 yg0Var = new yg0(context, (byte) 0);
        this.d = yg0Var;
        ws7.i(yg0Var);
        ws7.i(wf0Var);
        yg0Var.setTextSize(16);
        int i = ave.d5;
        bwe.W(yg0Var, i, wueVar);
        yg0Var.setGravity(rf6.a0 ? 5 : 3);
        addView(yg0Var);
        kpa kpaVar = new kpa(context);
        this.e = kpaVar;
        kpaVar.setTextSize(14);
        bwe.W(kpaVar, i, wueVar);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        addView(kpaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(pm.M(20.0f));
        bwe.O(radioButton, ave.d7, ave.y5, wueVar);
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
        this.c.setLayoutParams(g2i.d(40, 40.0f, (rf6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = rf6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (rf6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(g2i.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = rf6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (rf6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(g2i.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = rf6.a0;
        this.f.setLayoutParams(g2i.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = ave.u0(ave.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? ws7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (rf6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(pm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        fn2 fn2Var = new fn2(2, drawable);
        drawable.setBounds(0, pm.M(1.0f), pm.M(11.0f), pm.M(12.0f));
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(getFullHeight()), TLObject.FLAG_30));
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
        kpa kpaVar = this.e;
        yg0 yg0Var = this.d;
        if (isEmpty) {
            yg0Var.setTranslationY(0.0f);
            kpaVar.setVisibility(8);
        } else {
            yg0Var.setTranslationY(pm.M(-9.0f));
            kpaVar.setTranslationY(pm.M(12.0f));
            kpaVar.l(charSequence, false);
            kpaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (rf6.a0) {
                yg0Var.setTranslationX(pm.M(40.0f));
                kpaVar.setTranslationX(pm.M(40.0f));
            } else {
                yg0Var.setTranslationX(pm.M(-40.0f));
                kpaVar.setTranslationX(pm.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        bwe.W(this.e, i, this.a);
    }
}
