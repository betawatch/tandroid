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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class fg0 extends FrameLayout {
    public final rtb a;
    public final oc0 b;
    public final af0 c;
    public final cg0 d;
    public final tra e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public fg0(Context context, rtb rtbVar) {
        super(context);
        oc0 oc0Var = new oc0((rtb) null);
        this.b = oc0Var;
        this.h = new Paint(1);
        this.a = rtbVar;
        View view = new View(context);
        this.r = view;
        addView(view, sye.o(-1, -1));
        uub.h(wtb.h5, rtbVar, view);
        oc0Var.r = ol.M(40.0f);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var);
        cg0 cg0Var = new cg0(context, (byte) 0);
        this.d = cg0Var;
        ds7.i(cg0Var);
        ds7.i(af0Var);
        cg0Var.setTextSize(16);
        int i = wtb.j5;
        uub.W(cg0Var, i, rtbVar);
        cg0Var.setGravity(of6.a0 ? 5 : 3);
        addView(cg0Var);
        tra traVar = new tra(context);
        this.e = traVar;
        traVar.setTextSize(14);
        uub.W(traVar, i, rtbVar);
        traVar.setGravity(of6.a0 ? 5 : 3);
        addView(traVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(ol.M(20.0f));
        uub.O(radioButton, wtb.j7, wtb.E5, rtbVar);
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
        this.c.setLayoutParams(sye.d(40, 40.0f, (of6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = of6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (of6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(sye.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = of6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (of6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(sye.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = of6.a0;
        this.f.setLayoutParams(sye.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = wtb.v0(wtb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(v0);
            int i = b() ? ds7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (of6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ol.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(ol.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        mo2 mo2Var = new mo2(2, drawable);
        drawable.setBounds(0, ol.M(1.0f), ol.M(11.0f), ol.M(12.0f));
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(getFullHeight()), TLObject.FLAG_30));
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
        tra traVar = this.e;
        cg0 cg0Var = this.d;
        if (isEmpty) {
            cg0Var.setTranslationY(0.0f);
            traVar.setVisibility(8);
        } else {
            cg0Var.setTranslationY(ol.M(-9.0f));
            traVar.setTranslationY(ol.M(12.0f));
            traVar.l(charSequence, false);
            traVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (of6.a0) {
                cg0Var.setTranslationX(ol.M(40.0f));
                traVar.setTranslationX(ol.M(40.0f));
            } else {
                cg0Var.setTranslationX(ol.M(-40.0f));
                traVar.setTranslationX(ol.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        uub.W(this.e, i, this.a);
    }
}
