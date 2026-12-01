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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class sf0 extends FrameLayout {
    public final ysb a;
    public final bc0 b;
    public final ne0 c;
    public final pf0 d;
    public final dra e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public sf0(Context context, ysb ysbVar) {
        super(context);
        bc0 bc0Var = new bc0((ysb) null);
        this.b = bc0Var;
        this.h = new Paint(1);
        this.a = ysbVar;
        View view = new View(context);
        this.r = view;
        addView(view, uxe.o(-1, -1));
        aub.h(ctb.h5, ysbVar, view);
        bc0Var.r = gl.M(40.0f);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var);
        pf0 pf0Var = new pf0(context, (byte) 0);
        this.d = pf0Var;
        nr7.i(pf0Var);
        nr7.i(ne0Var);
        pf0Var.setTextSize(16);
        int i = ctb.j5;
        aub.W(pf0Var, i, ysbVar);
        pf0Var.setGravity(ve6.a0 ? 5 : 3);
        addView(pf0Var);
        dra draVar = new dra(context);
        this.e = draVar;
        draVar.setTextSize(14);
        aub.W(draVar, i, ysbVar);
        draVar.setGravity(ve6.a0 ? 5 : 3);
        addView(draVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(gl.M(20.0f));
        aub.O(radioButton, ctb.j7, ctb.E5, ysbVar);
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
        this.c.setLayoutParams(uxe.d(40, 40.0f, (ve6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = ve6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (ve6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(uxe.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = ve6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (ve6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(uxe.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = ve6.a0;
        this.f.setLayoutParams(uxe.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = ctb.v0(ctb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(v0);
            int i = b() ? nr7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (ve6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(gl.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        zn2 zn2Var = new zn2(2, drawable);
        drawable.setBounds(0, gl.M(1.0f), gl.M(11.0f), gl.M(12.0f));
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(getFullHeight()), TLObject.FLAG_30));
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
        dra draVar = this.e;
        pf0 pf0Var = this.d;
        if (isEmpty) {
            pf0Var.setTranslationY(0.0f);
            draVar.setVisibility(8);
        } else {
            pf0Var.setTranslationY(gl.M(-9.0f));
            draVar.setTranslationY(gl.M(12.0f));
            draVar.l(charSequence, false);
            draVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (ve6.a0) {
                pf0Var.setTranslationX(gl.M(40.0f));
                draVar.setTranslationX(gl.M(40.0f));
            } else {
                pf0Var.setTranslationX(gl.M(-40.0f));
                draVar.setTranslationX(gl.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        aub.W(this.e, i, this.a);
    }
}
