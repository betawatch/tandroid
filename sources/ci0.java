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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ci0 extends FrameLayout {
    public final z6c a;
    public final le0 b;
    public final yg0 c;
    public final ai0 d;
    public final q4b e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public ci0(Context context, z6c z6cVar) {
        super(context);
        le0 le0Var = new le0((z6c) null);
        this.b = le0Var;
        this.h = new Paint(1);
        this.a = z6cVar;
        View view = new View(context);
        this.r = view;
        addView(view, eff.o(-1, -1));
        f8c.h(d7c.b5, z6cVar, view);
        le0Var.r = cn.M(40.0f);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var);
        ai0 ai0Var = new ai0(context, (byte) 0);
        this.d = ai0Var;
        v28.i(ai0Var);
        v28.i(yg0Var);
        ai0Var.setTextSize(16);
        int i = d7c.d5;
        f8c.W(ai0Var, i, z6cVar);
        ai0Var.setGravity(uo6.a0 ? 5 : 3);
        addView(ai0Var);
        q4b q4bVar = new q4b(context);
        this.e = q4bVar;
        q4bVar.setTextSize(14);
        f8c.W(q4bVar, i, z6cVar);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        addView(q4bVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(cn.M(20.0f));
        f8c.O(radioButton, d7c.d7, d7c.y5, z6cVar);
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
        this.c.setLayoutParams(eff.d(40, 40.0f, (uo6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = uo6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (uo6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(eff.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = uo6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (uo6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(eff.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = uo6.a0;
        this.f.setLayoutParams(eff.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = d7c.u0(d7c.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? v28.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (uo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cn.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(cn.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        nr2 nr2Var = new nr2(2, drawable);
        drawable.setBounds(0, cn.M(1.0f), cn.M(11.0f), cn.M(12.0f));
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(getFullHeight()), TLObject.FLAG_30));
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
        q4b q4bVar = this.e;
        ai0 ai0Var = this.d;
        if (isEmpty) {
            ai0Var.setTranslationY(0.0f);
            q4bVar.setVisibility(8);
        } else {
            ai0Var.setTranslationY(cn.M(-9.0f));
            q4bVar.setTranslationY(cn.M(12.0f));
            q4bVar.l(charSequence, false);
            q4bVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (uo6.a0) {
                ai0Var.setTranslationX(cn.M(40.0f));
                q4bVar.setTranslationX(cn.M(40.0f));
            } else {
                ai0Var.setTranslationX(cn.M(-40.0f));
                q4bVar.setTranslationX(cn.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        f8c.W(this.e, i, this.a);
    }
}
