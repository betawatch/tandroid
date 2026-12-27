// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ku6 extends FrameLayout {
    public static final /* synthetic */ int J = 0;
    public final PointF H;
    public int I;
    public final al3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final l5e f;
    public final py4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public ku6(Context context, ViewGroup viewGroup, View view, String str, final al3 al3Var) {
        super(context);
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = al3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new hu6(this));
        addView(view2, hyg.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, hyg.c(-1.0f, -1));
        l5e l5eVar = new l5e(getContext());
        this.f = l5eVar;
        l5eVar.setTransformType(1);
        final byte b = 0;
        l5eVar.setDrawBackground(false);
        py4 py4Var = new py4(null, context, false);
        this.h = py4Var;
        py4Var.addView(l5eVar, hyg.e(56, 56, 17));
        py4Var.a(l5eVar);
        py4Var.setOnClickListener(new View.OnClickListener() { // from class: iu6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                al3 al3Var2 = al3Var;
                ku6 ku6Var = this;
                switch (b2) {
                    case 0:
                        al3Var2.y(ku6Var);
                        break;
                    default:
                        al3Var2.y(ku6Var);
                        break;
                }
            }
        });
        py4Var.setContentDescription(oo6.M0(2131751277, null));
        addView(py4Var, hyg.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, hyg.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(oo6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView m = g09.m(frameLayout, textView, hyg.d(-1, -2.0f, oo6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(an.o());
        m.setSingleLine();
        frameLayout.addView(m, hyg.d(-1, -2.0f, oo6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = an.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(oo6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = an.M(6.0f);
        int i = fqd.Fi;
        textView2.setBackground(fqd.H0(M2, fqd.v0(null, i, false)));
        textView2.setOnClickListener(new hu6(this, al3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView m2 = g09.m(frameLayout, textView2, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(oo6.M0(2131752075, null));
        m2.setSingleLine();
        final byte b2 = 1;
        m2.setTextSize(1, 16.0f);
        m2.setBackground(fqd.H0(an.M(6.0f), fqd.v0(null, i, false)));
        m2.setOnClickListener(new View.OnClickListener() { // from class: iu6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                al3 al3Var2 = al3Var;
                ku6 ku6Var = this;
                switch (b22) {
                    case 0:
                        al3Var2.y(ku6Var);
                        break;
                    default:
                        al3Var2.y(ku6Var);
                        break;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i2, M, i2);
        frameLayout.addView(m2, hyg.d(-2, -2.0f, (oo6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        tne.b(view, viewGroup, pointF);
        py4Var.setTranslationX(pointF.x);
        py4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((uu6) this.a.b).m0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new ju6(this, (byte) 1));
        duration.addUpdateListener(new gu6(this, (byte) 0));
        duration.setInterpolator(c93.f);
        duration.start();
    }

    public final void b() {
        int v0 = fqd.v0(null, fqd.I9, false);
        l5e l5eVar = this.f;
        l5eVar.setColor(v0);
        l5eVar.setBackgroundColor(fqd.v0(null, fqd.J9, false));
        int v02 = fqd.v0(null, fqd.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(fqd.Z(an.M(12.0f), v02));
        } else if (v02 != this.I) {
            fqd.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(fqd.v0(null, fqd.k5, false));
        this.r.setTextColor(fqd.v0(null, fqd.d5, false));
        int i = fqd.Fi;
        this.s.setTextColor(fqd.v0(null, i, false));
        this.w.setTextColor(fqd.v0(null, i, false));
        this.h.updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - an.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
