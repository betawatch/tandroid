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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class gg0 extends FrameLayout {
    public final stb a;
    public final pc0 b;
    public final bf0 c;
    public final dg0 d;
    public final ura e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public gg0(Context context, stb stbVar) {
        super(context);
        pc0 pc0Var = new pc0((stb) null);
        this.b = pc0Var;
        this.h = new Paint(1);
        this.a = stbVar;
        View view = new View(context);
        this.r = view;
        addView(view, sye.o(-1, -1));
        uub.h(wtb.h5, stbVar, view);
        pc0Var.r = pl.M(40.0f);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(20.0f));
        addView(bf0Var);
        dg0 dg0Var = new dg0(context, (byte) 0);
        this.d = dg0Var;
        es7.i(dg0Var);
        es7.i(bf0Var);
        dg0Var.setTextSize(16);
        int i = wtb.j5;
        uub.W(dg0Var, i, stbVar);
        dg0Var.setGravity(qf6.a0 ? 5 : 3);
        addView(dg0Var);
        ura uraVar = new ura(context);
        this.e = uraVar;
        uraVar.setTextSize(14);
        uub.W(uraVar, i, stbVar);
        uraVar.setGravity(qf6.a0 ? 5 : 3);
        addView(uraVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(pl.M(20.0f));
        uub.O(radioButton, wtb.j7, wtb.E5, stbVar);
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
        this.c.setLayoutParams(sye.d(40, 40.0f, (qf6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = qf6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (qf6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(sye.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = qf6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (qf6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(sye.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = qf6.a0;
        this.f.setLayoutParams(sye.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = wtb.v0(wtb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(v0);
            int i = b() ? es7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (qf6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pl.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(pl.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        no2 no2Var = new no2(2, drawable);
        drawable.setBounds(0, pl.M(1.0f), pl.M(11.0f), pl.M(12.0f));
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(getFullHeight()), TLObject.FLAG_30));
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
        dg0 dg0Var = this.d;
        if (isEmpty) {
            dg0Var.setTranslationY(0.0f);
            uraVar.setVisibility(8);
        } else {
            dg0Var.setTranslationY(pl.M(-9.0f));
            uraVar.setTranslationY(pl.M(12.0f));
            uraVar.l(charSequence, false);
            uraVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (qf6.a0) {
                dg0Var.setTranslationX(pl.M(40.0f));
                uraVar.setTranslationX(pl.M(40.0f));
            } else {
                dg0Var.setTranslationX(pl.M(-40.0f));
                uraVar.setTranslationX(pl.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        uub.W(this.e, i, this.a);
    }
}
