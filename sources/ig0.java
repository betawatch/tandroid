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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class ig0 extends FrameLayout {
    public final wqb a;
    public final rc0 b;
    public final df0 c;
    public final fg0 d;
    public final yoa e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public ig0(Context context, wqb wqbVar) {
        super(context);
        rc0 rc0Var = new rc0((wqb) null);
        this.b = rc0Var;
        this.h = new Paint(1);
        this.a = wqbVar;
        View view = new View(context);
        this.r = view;
        addView(view, dve.o(-1, -1));
        asb.h(brb.h5, wqbVar, view);
        rc0Var.r = hm.L(40.0f);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var);
        fg0 fg0Var = new fg0(context, (byte) 0);
        this.d = fg0Var;
        op7.i(fg0Var);
        op7.i(df0Var);
        fg0Var.setTextSize(16);
        int i = brb.j5;
        asb.W(fg0Var, i, wqbVar);
        fg0Var.setGravity(nd6.a0 ? 5 : 3);
        addView(fg0Var);
        yoa yoaVar = new yoa(context);
        this.e = yoaVar;
        yoaVar.setTextSize(14);
        asb.W(yoaVar, i, wqbVar);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        addView(yoaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(hm.L(20.0f));
        asb.O(radioButton, brb.j7, brb.E5, wqbVar);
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
        this.c.setLayoutParams(dve.d(40, 40.0f, (nd6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = nd6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (nd6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(dve.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = nd6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (nd6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(dve.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = nd6.a0;
        this.f.setLayoutParams(dve.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = brb.v0(brb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(v0);
            int i = b() ? op7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (nd6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hm.L(a), getHeight(), paint);
            } else {
                canvas.drawRect(hm.L(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        do2 do2Var = new do2(2, drawable);
        drawable.setBounds(0, hm.L(1.0f), hm.L(11.0f), hm.L(12.0f));
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(getFullHeight()), TLObject.FLAG_30));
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
        yoa yoaVar = this.e;
        fg0 fg0Var = this.d;
        if (isEmpty) {
            fg0Var.setTranslationY(0.0f);
            yoaVar.setVisibility(8);
        } else {
            fg0Var.setTranslationY(hm.L(-9.0f));
            yoaVar.setTranslationY(hm.L(12.0f));
            yoaVar.l(charSequence, false);
            yoaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (nd6.a0) {
                fg0Var.setTranslationX(hm.L(40.0f));
                yoaVar.setTranslationX(hm.L(40.0f));
            } else {
                fg0Var.setTranslationX(hm.L(-40.0f));
                yoaVar.setTranslationX(hm.L(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        asb.W(this.e, i, this.a);
    }
}
