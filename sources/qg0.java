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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class qg0 extends FrameLayout {
    public final ewb a;
    public final zc0 b;
    public final lf0 c;
    public final ng0 d;
    public final kua e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public qg0(Context context, ewb ewbVar) {
        super(context);
        zc0 zc0Var = new zc0((ewb) null);
        this.b = zc0Var;
        this.h = new Paint(1);
        this.a = ewbVar;
        View view = new View(context);
        this.r = view;
        addView(view, b1f.o(-1, -1));
        hxb.h(jwb.h5, ewbVar, view);
        zc0Var.r = am.M(40.0f);
        lf0 lf0Var = new lf0(context);
        this.c = lf0Var;
        lf0Var.setRoundRadius(am.M(20.0f));
        addView(lf0Var);
        ng0 ng0Var = new ng0(context, (byte) 0);
        this.d = ng0Var;
        ru7.i(ng0Var);
        ru7.i(lf0Var);
        ng0Var.setTextSize(16);
        int i = jwb.j5;
        hxb.W(ng0Var, i, ewbVar);
        ng0Var.setGravity(jh6.a0 ? 5 : 3);
        addView(ng0Var);
        kua kuaVar = new kua(context);
        this.e = kuaVar;
        kuaVar.setTextSize(14);
        hxb.W(kuaVar, i, ewbVar);
        kuaVar.setGravity(jh6.a0 ? 5 : 3);
        addView(kuaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(am.M(20.0f));
        hxb.O(radioButton, jwb.j7, jwb.E5, ewbVar);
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
        this.c.setLayoutParams(b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = jh6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (jh6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(b1f.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = jh6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (jh6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(b1f.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = jh6.a0;
        this.f.setLayoutParams(b1f.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int w0 = jwb.w0(jwb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(w0);
            int i = b() ? ru7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (jh6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - am.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(am.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        wo2 wo2Var = new wo2(2, drawable);
        drawable.setBounds(0, am.M(1.0f), am.M(11.0f), am.M(12.0f));
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(getFullHeight()), TLObject.FLAG_30));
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
        kua kuaVar = this.e;
        ng0 ng0Var = this.d;
        if (isEmpty) {
            ng0Var.setTranslationY(0.0f);
            kuaVar.setVisibility(8);
        } else {
            ng0Var.setTranslationY(am.M(-9.0f));
            kuaVar.setTranslationY(am.M(12.0f));
            kuaVar.l(charSequence, false);
            kuaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (jh6.a0) {
                ng0Var.setTranslationX(am.M(40.0f));
                kuaVar.setTranslationX(am.M(40.0f));
            } else {
                ng0Var.setTranslationX(am.M(-40.0f));
                kuaVar.setTranslationX(am.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        hxb.W(this.e, i, this.a);
    }
}
