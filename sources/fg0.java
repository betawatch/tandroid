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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class fg0 extends FrameLayout {
    public final stb a;
    public final oc0 b;
    public final af0 c;
    public final cg0 d;
    public final ura e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public fg0(Context context, stb stbVar) {
        super(context);
        oc0 oc0Var = new oc0((stb) null);
        this.b = oc0Var;
        this.h = new Paint(1);
        this.a = stbVar;
        View view = new View(context);
        this.r = view;
        addView(view, tye.o(-1, -1));
        vub.h(xtb.h5, stbVar, view);
        oc0Var.r = ol.M(40.0f);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var);
        cg0 cg0Var = new cg0(context, (byte) 0);
        this.d = cg0Var;
        es7.i(cg0Var);
        es7.i(af0Var);
        cg0Var.setTextSize(16);
        int i = xtb.j5;
        vub.W(cg0Var, i, stbVar);
        cg0Var.setGravity(pf6.a0 ? 5 : 3);
        addView(cg0Var);
        ura uraVar = new ura(context);
        this.e = uraVar;
        uraVar.setTextSize(14);
        vub.W(uraVar, i, stbVar);
        uraVar.setGravity(pf6.a0 ? 5 : 3);
        addView(uraVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(ol.M(20.0f));
        vub.O(radioButton, xtb.j7, xtb.E5, stbVar);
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
        this.c.setLayoutParams(tye.d(40, 40.0f, (pf6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = pf6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (pf6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(tye.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = pf6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (pf6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(tye.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = pf6.a0;
        this.f.setLayoutParams(tye.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = xtb.v0(xtb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(v0);
            int i = b() ? es7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (pf6.a0) {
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
        ura uraVar = this.e;
        cg0 cg0Var = this.d;
        if (isEmpty) {
            cg0Var.setTranslationY(0.0f);
            uraVar.setVisibility(8);
        } else {
            cg0Var.setTranslationY(ol.M(-9.0f));
            uraVar.setTranslationY(ol.M(12.0f));
            uraVar.l(charSequence, false);
            uraVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (pf6.a0) {
                cg0Var.setTranslationX(ol.M(40.0f));
                uraVar.setTranslationX(ol.M(40.0f));
            } else {
                cg0Var.setTranslationX(ol.M(-40.0f));
                uraVar.setTranslationX(ol.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        vub.W(this.e, i, this.a);
    }
}
