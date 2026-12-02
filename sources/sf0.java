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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class sf0 extends FrameLayout {
    public final atb a;
    public final bc0 b;
    public final ne0 c;
    public final pf0 d;
    public final era e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public sf0(Context context, atb atbVar) {
        super(context);
        bc0 bc0Var = new bc0((atb) null);
        this.b = bc0Var;
        this.h = new Paint(1);
        this.a = atbVar;
        View view = new View(context);
        this.r = view;
        addView(view, vxe.o(-1, -1));
        cub.h(etb.h5, atbVar, view);
        bc0Var.r = gl.M(40.0f);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var);
        pf0 pf0Var = new pf0(context, (byte) 0);
        this.d = pf0Var;
        or7.i(pf0Var);
        or7.i(ne0Var);
        pf0Var.setTextSize(16);
        int i = etb.j5;
        cub.W(pf0Var, i, atbVar);
        pf0Var.setGravity(ue6.a0 ? 5 : 3);
        addView(pf0Var);
        era eraVar = new era(context);
        this.e = eraVar;
        eraVar.setTextSize(14);
        cub.W(eraVar, i, atbVar);
        eraVar.setGravity(ue6.a0 ? 5 : 3);
        addView(eraVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(gl.M(20.0f));
        cub.O(radioButton, etb.j7, etb.E5, atbVar);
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
        this.c.setLayoutParams(vxe.d(40, 40.0f, (ue6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = ue6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (ue6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(vxe.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = ue6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (ue6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(vxe.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = ue6.a0;
        this.f.setLayoutParams(vxe.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int v0 = etb.v0(etb.d7, this.a);
            Paint paint = this.h;
            paint.setColor(v0);
            int i = b() ? or7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (ue6.a0) {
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
        era eraVar = this.e;
        pf0 pf0Var = this.d;
        if (isEmpty) {
            pf0Var.setTranslationY(0.0f);
            eraVar.setVisibility(8);
        } else {
            pf0Var.setTranslationY(gl.M(-9.0f));
            eraVar.setTranslationY(gl.M(12.0f));
            eraVar.l(charSequence, false);
            eraVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (ue6.a0) {
                pf0Var.setTranslationX(gl.M(40.0f));
                eraVar.setTranslationX(gl.M(40.0f));
            } else {
                pf0Var.setTranslationX(gl.M(-40.0f));
                eraVar.setTranslationX(gl.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        cub.W(this.e, i, this.a);
    }
}
