// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rx1 extends LinearLayout {
    public final bqd a;
    public final dr b;
    public final dr c;
    public Boolean d;
    public boolean e;
    public float f;

    public rx1(go0 go0Var, dt1 dt1Var, bqd bqdVar, Context context) {
        super(context);
        dr drVar = new dr(this);
        this.b = drVar;
        dr drVar2 = new dr(this);
        this.c = drVar2;
        this.a = bqdVar;
        tx1 c = tx1.c(go0Var, dt1Var, bqdVar, context);
        drVar.a = c;
        byte b = 1;
        c.setOnClickListener(new o30(b));
        y4h.b((tx1) drVar.a, 0.065f, 2.0f);
        tx1 c2 = tx1.c(go0Var, dt1Var, bqdVar, context);
        drVar2.a = c2;
        c2.setOnClickListener(new o30(b));
        y4h.b((tx1) drVar2.a, 0.065f, 2.0f);
        a(drVar, oo6.M0(2131745825, null), R.drawable.input_reply, false);
        a(drVar2, oo6.M0(2131750505, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((tx1) drVar.a, hyg.m(1.0f, 0, 56, 1, -1, 0));
        addView((tx1) drVar2.a, hyg.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(dr drVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
        textView.setCompoundDrawablePadding(an.M(6.0f));
        textView.setTypeface(an.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        drVar.b = textView;
        drVar.c = mutate;
        b(drVar);
        ((tx1) drVar.a).addView(textView, hyg.e(-2, -2, 17));
    }

    public final void b(dr drVar) {
        bqd bqdVar = this.a;
        boolean h1 = fqd.h1(bqdVar);
        int u0 = fqd.u0(h1 ? fqd.A6 : fqd.Gl, bqdVar);
        int u02 = fqd.u0(h1 ? fqd.A6 : fqd.Fl, bqdVar);
        ((TextView) drVar.b).setTextColor(u0);
        ((Drawable) drVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(dr drVar) {
        float f = this.f * ((bp0) drVar.d).e;
        float f2 = (1.0f - f) * (-an.M(54.0f));
        float interpolation = (1.0f - up.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (drVar == this.b) {
            interpolation *= -1.0f;
        }
        ((tx1) drVar.a).setTranslationX(interpolation);
        ((tx1) drVar.a).setTranslationY(f2);
        ((tx1) drVar.a).setAlpha(f);
        ((tx1) drVar.a).setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bqd bqdVar = this.a;
        boolean a = bqdVar != null ? bqdVar.a() : fqd.I.o();
        Boolean bool = this.d;
        if (bool == null || a != bool.booleanValue() || fqd.h1(bqdVar) != this.e) {
            this.e = fqd.h1(bqdVar);
            this.d = Boolean.valueOf(a);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (tx1) this.c.a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((tx1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((tx1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
