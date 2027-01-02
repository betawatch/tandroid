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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lu1 extends LinearLayout {
    public final ave a;
    public final sq b;
    public final sq c;
    public Boolean d;
    public boolean e;
    public float f;

    public lu1(bn0 bn0Var, tq1 tq1Var, ave aveVar, Context context) {
        super(context);
        sq sqVar = new sq(this);
        this.b = sqVar;
        sq sqVar2 = new sq(this);
        this.c = sqVar2;
        this.a = aveVar;
        nu1 c = nu1.c(bn0Var, tq1Var, aveVar, context);
        sqVar.a = c;
        byte b = 1;
        c.setOnClickListener(new t20(b));
        bai.b((nu1) sqVar.a, 0.065f, 2.0f);
        nu1 c2 = nu1.c(bn0Var, tq1Var, aveVar, context);
        sqVar2.a = c2;
        c2.setOnClickListener(new t20(b));
        bai.b((nu1) sqVar2.a, 0.065f, 2.0f);
        a(sqVar, md6.M0(2131745792, null), R.drawable.input_reply, false);
        a(sqVar2, md6.M0(2131750505, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((nu1) sqVar.a, f2i.m(1.0f, 0, 56, 1, -1, 0));
        addView((nu1) sqVar2.a, f2i.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(sq sqVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(pm.M(6.0f));
        textView.setTypeface(pm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        sqVar.b = textView;
        sqVar.c = mutate;
        b(sqVar);
        ((nu1) sqVar.a).addView(textView, f2i.e(-2, -2, 17));
    }

    public final void b(sq sqVar) {
        ave aveVar = this.a;
        boolean h1 = eve.h1(aveVar);
        int u0 = eve.u0(h1 ? eve.A6 : eve.Gl, aveVar);
        int u02 = eve.u0(h1 ? eve.A6 : eve.Fl, aveVar);
        ((TextView) sqVar.b).setTextColor(u0);
        ((Drawable) sqVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(sq sqVar) {
        float f = this.f * ((wn0) sqVar.d).e;
        float f2 = (1.0f - f) * (-pm.M(54.0f));
        float interpolation = (1.0f - jp.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (sqVar == this.b) {
            interpolation *= -1.0f;
        }
        ((nu1) sqVar.a).setTranslationX(interpolation);
        ((nu1) sqVar.a).setTranslationY(f2);
        ((nu1) sqVar.a).setAlpha(f);
        ((nu1) sqVar.a).setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ave aveVar = this.a;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        Boolean bool = this.d;
        if (bool == null || a != bool.booleanValue() || eve.h1(aveVar) != this.e) {
            this.e = eve.h1(aveVar);
            this.d = Boolean.valueOf(a);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (nu1) this.c.a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((nu1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((nu1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
