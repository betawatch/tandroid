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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class aw1 extends LinearLayout {
    public final k0c a;
    public final eq b;
    public final eq c;
    public Boolean d;
    public boolean e;
    public float f;

    public aw1(sm0 sm0Var, mr1 mr1Var, k0c k0cVar, Context context) {
        super(context);
        eq eqVar = new eq(this);
        this.b = eqVar;
        eq eqVar2 = new eq(this);
        this.c = eqVar2;
        this.a = k0cVar;
        cw1 c = cw1.c(sm0Var, mr1Var, k0cVar, context);
        eqVar.a = c;
        byte b = 1;
        c.setOnClickListener(new f20(b));
        bdf.b((cw1) eqVar.a, 0.065f, 2.0f);
        cw1 c2 = cw1.c(sm0Var, mr1Var, k0cVar, context);
        eqVar2.a = c2;
        c2.setOnClickListener(new f20(b));
        bdf.b((cw1) eqVar2.a, 0.065f, 2.0f);
        a(eqVar, wi6.M0(2131745853, null), R.drawable.input_reply, false);
        a(eqVar2, wi6.M0(2131750538, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((cw1) eqVar.a, n6f.m(1.0f, 0, 56, 1, -1, 0));
        addView((cw1) eqVar2.a, n6f.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(eq eqVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(bm.M(6.0f));
        textView.setTypeface(bm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        eqVar.b = textView;
        eqVar.c = mutate;
        b(eqVar);
        ((cw1) eqVar.a).addView(textView, n6f.e(-2, -2, 17));
    }

    public final void b(eq eqVar) {
        k0c k0cVar = this.a;
        boolean g1 = p0c.g1(k0cVar);
        int u0 = p0c.u0(g1 ? p0c.A6 : p0c.Gl, k0cVar);
        int u02 = p0c.u0(g1 ? p0c.A6 : p0c.Fl, k0cVar);
        ((TextView) eqVar.b).setTextColor(u0);
        ((Drawable) eqVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(eq eqVar) {
        float f = this.f * ((mn0) eqVar.d).e;
        float f2 = (1.0f - f) * (-bm.M(54.0f));
        float interpolation = (1.0f - vo.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (eqVar == this.b) {
            interpolation *= -1.0f;
        }
        ((cw1) eqVar.a).setTranslationX(interpolation);
        ((cw1) eqVar.a).setTranslationY(f2);
        ((cw1) eqVar.a).setAlpha(f);
        ((cw1) eqVar.a).setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        k0c k0cVar = this.a;
        boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
        Boolean bool = this.d;
        if (bool == null || a != bool.booleanValue() || p0c.g1(k0cVar) != this.e) {
            this.e = p0c.g1(k0cVar);
            this.d = Boolean.valueOf(a);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (cw1) this.c.a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((cw1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((cw1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
