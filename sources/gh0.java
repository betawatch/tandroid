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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class gh0 extends FrameLayout {
    public final wie a;
    public final sd0 b;
    public final cg0 c;
    public final eh0 d;
    public final hua e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public gh0(Context context, wie wieVar) {
        super(context);
        sd0 sd0Var = new sd0((wie) null);
        this.b = sd0Var;
        this.h = new Paint(1);
        this.a = wieVar;
        View view = new View(context);
        this.r = view;
        addView(view, nqh.o(-1, -1));
        cke.h(aje.b5, wieVar, view);
        sd0Var.r = nm.M(40.0f);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var);
        eh0 eh0Var = new eh0(context, (byte) 0);
        this.d = eh0Var;
        yv7.i(eh0Var);
        yv7.i(cg0Var);
        eh0Var.setTextSize(16);
        int i = aje.d5;
        cke.W(eh0Var, i, wieVar);
        eh0Var.setGravity(ki6.a0 ? 5 : 3);
        addView(eh0Var);
        hua huaVar = new hua(context);
        this.e = huaVar;
        huaVar.setTextSize(14);
        cke.W(huaVar, i, wieVar);
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        addView(huaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(nm.M(20.0f));
        cke.O(radioButton, aje.d7, aje.y5, wieVar);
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
        this.c.setLayoutParams(nqh.d(40, 40.0f, (ki6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = ki6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (ki6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(nqh.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = ki6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (ki6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(nqh.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = ki6.a0;
        this.f.setLayoutParams(nqh.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = aje.u0(aje.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? yv7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (ki6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(nm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        so2 so2Var = new so2(2, drawable);
        drawable.setBounds(0, nm.M(1.0f), nm.M(11.0f), nm.M(12.0f));
        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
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
        hua huaVar = this.e;
        eh0 eh0Var = this.d;
        if (isEmpty) {
            eh0Var.setTranslationY(0.0f);
            huaVar.setVisibility(8);
        } else {
            eh0Var.setTranslationY(nm.M(-9.0f));
            huaVar.setTranslationY(nm.M(12.0f));
            huaVar.l(charSequence, false);
            huaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (ki6.a0) {
                eh0Var.setTranslationX(nm.M(40.0f));
                huaVar.setTranslationX(nm.M(40.0f));
            } else {
                eh0Var.setTranslationX(nm.M(-40.0f));
                huaVar.setTranslationX(nm.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        cke.W(this.e, i, this.a);
    }
}
