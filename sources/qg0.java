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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class qg0 extends FrameLayout {
    public final cyb a;
    public final ad0 b;
    public final mf0 c;
    public final og0 d;
    public final yva e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public qg0(Context context, cyb cybVar) {
        super(context);
        ad0 ad0Var = new ad0((cyb) null);
        this.b = ad0Var;
        this.h = new Paint(1);
        this.a = cybVar;
        View view = new View(context);
        this.r = view;
        addView(view, l3f.o(-1, -1));
        izb.h(gyb.b5, cybVar, view);
        ad0Var.r = bm.M(40.0f);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var);
        og0 og0Var = new og0(context, (byte) 0);
        this.d = og0Var;
        uv7.i(og0Var);
        uv7.i(mf0Var);
        og0Var.setTextSize(16);
        int i = gyb.d5;
        izb.W(og0Var, i, cybVar);
        og0Var.setGravity(ki6.a0 ? 5 : 3);
        addView(og0Var);
        yva yvaVar = new yva(context);
        this.e = yvaVar;
        yvaVar.setTextSize(14);
        izb.W(yvaVar, i, cybVar);
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        addView(yvaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(bm.M(20.0f));
        izb.O(radioButton, gyb.d7, gyb.y5, cybVar);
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
        this.c.setLayoutParams(l3f.d(40, 40.0f, (ki6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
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
        this.d.setLayoutParams(l3f.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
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
        this.e.setLayoutParams(l3f.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = ki6.a0;
        this.f.setLayoutParams(l3f.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = gyb.u0(gyb.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? uv7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (ki6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(bm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        ip2 ip2Var = new ip2(2, drawable);
        drawable.setBounds(0, bm.M(1.0f), bm.M(11.0f), bm.M(12.0f));
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(getFullHeight()), TLObject.FLAG_30));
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
        yva yvaVar = this.e;
        og0 og0Var = this.d;
        if (isEmpty) {
            og0Var.setTranslationY(0.0f);
            yvaVar.setVisibility(8);
        } else {
            og0Var.setTranslationY(bm.M(-9.0f));
            yvaVar.setTranslationY(bm.M(12.0f));
            yvaVar.l(charSequence, false);
            yvaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (ki6.a0) {
                og0Var.setTranslationX(bm.M(40.0f));
                yvaVar.setTranslationX(bm.M(40.0f));
            } else {
                og0Var.setTranslationX(bm.M(-40.0f));
                yvaVar.setTranslationX(bm.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        izb.W(this.e, i, this.a);
    }
}
