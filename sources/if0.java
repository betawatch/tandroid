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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class if0 extends FrameLayout {
    public final trb a;
    public final rb0 b;
    public final de0 c;
    public final ff0 d;
    public final xpa e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public if0(Context context, trb trbVar) {
        super(context);
        rb0 rb0Var = new rb0((trb) null);
        this.b = rb0Var;
        this.h = new Paint(1);
        this.a = trbVar;
        View view = new View(context);
        this.r = view;
        addView(view, rwe.o(-1, -1));
        vsb.h(xrb.h5, trbVar, view);
        rb0Var.r = hl.M(40.0f);
        de0 de0Var = new de0(context);
        this.c = de0Var;
        de0Var.setRoundRadius(hl.M(20.0f));
        addView(de0Var);
        ff0 ff0Var = new ff0(context, (byte) 0);
        this.d = ff0Var;
        lq7.i(ff0Var);
        lq7.i(de0Var);
        ff0Var.setTextSize(16);
        int i = xrb.j5;
        vsb.W(ff0Var, i, trbVar);
        ff0Var.setGravity(xd6.a0 ? 5 : 3);
        addView(ff0Var);
        xpa xpaVar = new xpa(context);
        this.e = xpaVar;
        xpaVar.setTextSize(14);
        vsb.W(xpaVar, i, trbVar);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        addView(xpaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(hl.M(20.0f));
        vsb.O(radioButton, xrb.j7, xrb.E5, trbVar);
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
        this.c.setLayoutParams(rwe.d(40, 40.0f, (xd6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = xd6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (xd6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(rwe.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = xd6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (xd6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(rwe.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = xd6.a0;
        this.f.setLayoutParams(rwe.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = xrb.v0(xrb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(v0);
            int i = b() ? lq7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (xd6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hl.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(hl.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        gn2 gn2Var = new gn2(2, drawable);
        drawable.setBounds(0, hl.M(1.0f), hl.M(11.0f), hl.M(12.0f));
        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(getFullHeight()), TLObject.FLAG_30));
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
        xpa xpaVar = this.e;
        ff0 ff0Var = this.d;
        if (isEmpty) {
            ff0Var.setTranslationY(0.0f);
            xpaVar.setVisibility(8);
        } else {
            ff0Var.setTranslationY(hl.M(-9.0f));
            xpaVar.setTranslationY(hl.M(12.0f));
            xpaVar.l(charSequence, false);
            xpaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (xd6.a0) {
                ff0Var.setTranslationX(hl.M(40.0f));
                xpaVar.setTranslationX(hl.M(40.0f));
            } else {
                ff0Var.setTranslationX(hl.M(-40.0f));
                xpaVar.setTranslationX(hl.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        vsb.W(this.e, i, this.a);
    }
}
