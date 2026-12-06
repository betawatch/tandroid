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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class lg0 extends FrameLayout {
    public final nvb a;
    public final uc0 b;
    public final gf0 c;
    public final ig0 d;
    public final tta e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public lg0(Context context, nvb nvbVar) {
        super(context);
        uc0 uc0Var = new uc0((nvb) null);
        this.b = uc0Var;
        this.h = new Paint(1);
        this.a = nvbVar;
        View view = new View(context);
        this.r = view;
        addView(view, n0f.o(-1, -1));
        qwb.h(svb.h5, nvbVar, view);
        uc0Var.r = ul.M(40.0f);
        gf0 gf0Var = new gf0(context);
        this.c = gf0Var;
        gf0Var.setRoundRadius(ul.M(20.0f));
        addView(gf0Var);
        ig0 ig0Var = new ig0(context, (byte) 0);
        this.d = ig0Var;
        yt7.i(ig0Var);
        yt7.i(gf0Var);
        ig0Var.setTextSize(16);
        int i = svb.j5;
        qwb.W(ig0Var, i, nvbVar);
        ig0Var.setGravity(fg6.a0 ? 5 : 3);
        addView(ig0Var);
        tta ttaVar = new tta(context);
        this.e = ttaVar;
        ttaVar.setTextSize(14);
        qwb.W(ttaVar, i, nvbVar);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        addView(ttaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(ul.M(20.0f));
        qwb.O(radioButton, svb.j7, svb.E5, nvbVar);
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
        this.c.setLayoutParams(n0f.d(40, 40.0f, (fg6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = fg6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (fg6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(n0f.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = fg6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (fg6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(n0f.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = fg6.a0;
        this.f.setLayoutParams(n0f.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int w0 = svb.w0(svb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(w0);
            int i = b() ? yt7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (fg6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - ul.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(ul.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        ro2 ro2Var = new ro2(2, drawable);
        drawable.setBounds(0, ul.M(1.0f), ul.M(11.0f), ul.M(12.0f));
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(getFullHeight()), TLObject.FLAG_30));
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
        tta ttaVar = this.e;
        ig0 ig0Var = this.d;
        if (isEmpty) {
            ig0Var.setTranslationY(0.0f);
            ttaVar.setVisibility(8);
        } else {
            ig0Var.setTranslationY(ul.M(-9.0f));
            ttaVar.setTranslationY(ul.M(12.0f));
            ttaVar.l(charSequence, false);
            ttaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (fg6.a0) {
                ig0Var.setTranslationX(ul.M(40.0f));
                ttaVar.setTranslationX(ul.M(40.0f));
            } else {
                ig0Var.setTranslationX(ul.M(-40.0f));
                ttaVar.setTranslationX(ul.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        qwb.W(this.e, i, this.a);
    }
}
