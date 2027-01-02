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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ej6 extends FrameLayout {
    public static final /* synthetic */ int J = 0;
    public final PointF H;
    public int I;
    public final se3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final n9f f;
    public final jq4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public ej6(Context context, ViewGroup viewGroup, View view, String str, final se3 se3Var) {
        super(context);
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = se3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new bj6(this));
        addView(view2, f2i.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, f2i.c(-1.0f, -1));
        n9f n9fVar = new n9f(getContext());
        this.f = n9fVar;
        n9fVar.setTransformType(1);
        final byte b = 0;
        n9fVar.setDrawBackground(false);
        jq4 jq4Var = new jq4(null, context, false);
        this.h = jq4Var;
        jq4Var.addView(n9fVar, f2i.e(56, 56, 17));
        jq4Var.a(n9fVar);
        jq4Var.setOnClickListener(new View.OnClickListener() { // from class: cj6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                se3 se3Var2 = se3Var;
                ej6 ej6Var = this;
                switch (b2) {
                    case 0:
                        se3Var2.o0(ej6Var);
                        break;
                    default:
                        se3Var2.o0(ej6Var);
                        break;
                }
            }
        });
        jq4Var.setContentDescription(md6.M0(2131751277, null));
        addView(jq4Var, f2i.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, f2i.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(md6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView m = qm8.m(frameLayout, textView, f2i.d(-1, -2.0f, md6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(pm.o());
        m.setSingleLine();
        frameLayout.addView(m, f2i.d(-1, -2.0f, md6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = pm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(md6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = pm.M(6.0f);
        int i = eve.Fi;
        textView2.setBackground(eve.H0(M2, eve.v0(null, i, false)));
        textView2.setOnClickListener(new bj6(this, se3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView m2 = qm8.m(frameLayout, textView2, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(md6.M0(2131752075, null));
        m2.setSingleLine();
        final byte b2 = 1;
        m2.setTextSize(1, 16.0f);
        m2.setBackground(eve.H0(pm.M(6.0f), eve.v0(null, i, false)));
        m2.setOnClickListener(new View.OnClickListener() { // from class: cj6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                se3 se3Var2 = se3Var;
                ej6 ej6Var = this;
                switch (b22) {
                    case 0:
                        se3Var2.o0(ej6Var);
                        break;
                    default:
                        se3Var2.o0(ej6Var);
                        break;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i2, M, i2);
        frameLayout.addView(m2, f2i.d(-2, -2.0f, (md6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        vrf.b(view, viewGroup, pointF);
        jq4Var.setTranslationX(pointF.x);
        jq4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((oj6) this.a.b).n0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new dj6(this, (byte) 1));
        duration.addUpdateListener(new aj6(this, (byte) 0));
        duration.setInterpolator(q33.f);
        duration.start();
    }

    public final void b() {
        int v0 = eve.v0(null, eve.I9, false);
        n9f n9fVar = this.f;
        n9fVar.setColor(v0);
        n9fVar.setBackgroundColor(eve.v0(null, eve.J9, false));
        int v02 = eve.v0(null, eve.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(eve.Z(pm.M(12.0f), v02));
        } else if (v02 != this.I) {
            eve.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(eve.v0(null, eve.k5, false));
        this.r.setTextColor(eve.v0(null, eve.d5, false));
        int i = eve.Fi;
        this.s.setTextColor(eve.v0(null, i, false));
        this.w.setTextColor(eve.v0(null, i, false));
        this.h.updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - pm.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
