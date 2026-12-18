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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class bh0 extends FrameLayout {
    public final f6c a;
    public final ld0 b;
    public final xf0 c;
    public final zg0 d;
    public final t3b e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public bh0(Context context, f6c f6cVar) {
        super(context);
        ld0 ld0Var = new ld0((f6c) null);
        this.b = ld0Var;
        this.h = new Paint(1);
        this.a = f6cVar;
        View view = new View(context);
        this.r = view;
        addView(view, zdf.o(-1, -1));
        m7c.h(j6c.b5, f6cVar, view);
        ld0Var.r = cm.M(40.0f);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(20.0f));
        addView(xf0Var);
        zg0 zg0Var = new zg0(context, (byte) 0);
        this.d = zg0Var;
        v18.i(zg0Var);
        v18.i(xf0Var);
        zg0Var.setTextSize(16);
        int i = j6c.d5;
        m7c.W(zg0Var, i, f6cVar);
        zg0Var.setGravity(on6.a0 ? 5 : 3);
        addView(zg0Var);
        t3b t3bVar = new t3b(context);
        this.e = t3bVar;
        t3bVar.setTextSize(14);
        m7c.W(t3bVar, i, f6cVar);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        addView(t3bVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(cm.M(20.0f));
        m7c.O(radioButton, j6c.d7, j6c.y5, f6cVar);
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
        this.c.setLayoutParams(zdf.d(40, 40.0f, (on6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = on6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (on6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(zdf.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = on6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (on6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(zdf.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = on6.a0;
        this.f.setLayoutParams(zdf.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = j6c.u0(j6c.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? v18.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (on6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(cm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        mq2 mq2Var = new mq2(2, drawable);
        drawable.setBounds(0, cm.M(1.0f), cm.M(11.0f), cm.M(12.0f));
        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(getFullHeight()), TLObject.FLAG_30));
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
        t3b t3bVar = this.e;
        zg0 zg0Var = this.d;
        if (isEmpty) {
            zg0Var.setTranslationY(0.0f);
            t3bVar.setVisibility(8);
        } else {
            zg0Var.setTranslationY(cm.M(-9.0f));
            t3bVar.setTranslationY(cm.M(12.0f));
            t3bVar.l(charSequence, false);
            t3bVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (on6.a0) {
                zg0Var.setTranslationX(cm.M(40.0f));
                t3bVar.setTranslationX(cm.M(40.0f));
            } else {
                zg0Var.setTranslationX(cm.M(-40.0f));
                t3bVar.setTranslationX(cm.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        m7c.W(this.e, i, this.a);
    }
}
