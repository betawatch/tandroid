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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class il6 extends FrameLayout {
    public static final /* synthetic */ int J = 0;
    public final PointF H;
    public int I;
    public final b93 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final m9f f;
    public final ds4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public il6(Context context, ViewGroup viewGroup, View view, String str, final b93 b93Var) {
        super(context);
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = b93Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new fl6(this));
        addView(view2, g2i.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, g2i.c(-1.0f, -1));
        m9f m9fVar = new m9f(getContext());
        this.f = m9fVar;
        m9fVar.setTransformType(1);
        final byte b = 0;
        m9fVar.setDrawBackground(false);
        ds4 ds4Var = new ds4(null, context, false);
        this.h = ds4Var;
        ds4Var.addView(m9fVar, g2i.e(56, 56, 17));
        ds4Var.a(m9fVar);
        ds4Var.setOnClickListener(new View.OnClickListener() { // from class: gl6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                b93 b93Var2 = b93Var;
                il6 il6Var = this;
                switch (b2) {
                    case 0:
                        b93Var2.r(il6Var);
                        break;
                    default:
                        b93Var2.r(il6Var);
                        break;
                }
            }
        });
        ds4Var.setContentDescription(rf6.M0(2131751277, null));
        addView(ds4Var, g2i.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, g2i.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(rf6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView m = qp8.m(frameLayout, textView, g2i.d(-1, -2.0f, rf6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(pm.o());
        m.setSingleLine();
        frameLayout.addView(m, g2i.d(-1, -2.0f, rf6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = pm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(rf6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = pm.M(6.0f);
        int i = ave.Fi;
        textView2.setBackground(ave.H0(M2, ave.v0(null, i, false)));
        textView2.setOnClickListener(new fl6(this, b93Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView m2 = qp8.m(frameLayout, textView2, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(rf6.M0(2131752075, null));
        m2.setSingleLine();
        final byte b2 = 1;
        m2.setTextSize(1, 16.0f);
        m2.setBackground(ave.H0(pm.M(6.0f), ave.v0(null, i, false)));
        m2.setOnClickListener(new View.OnClickListener() { // from class: gl6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                b93 b93Var2 = b93Var;
                il6 il6Var = this;
                switch (b22) {
                    case 0:
                        b93Var2.r(il6Var);
                        break;
                    default:
                        b93Var2.r(il6Var);
                        break;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i2, M, i2);
        frameLayout.addView(m2, g2i.d(-2, -2.0f, (rf6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        xrf.b(view, viewGroup, pointF);
        ds4Var.setTranslationX(pointF.x);
        ds4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((sl6) this.a.a).n0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new hl6(this, (byte) 1));
        duration.addUpdateListener(new el6(this, (byte) 0));
        duration.setInterpolator(t43.f);
        duration.start();
    }

    public final void b() {
        int v0 = ave.v0(null, ave.I9, false);
        m9f m9fVar = this.f;
        m9fVar.setColor(v0);
        m9fVar.setBackgroundColor(ave.v0(null, ave.J9, false));
        int v02 = ave.v0(null, ave.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(ave.Z(pm.M(12.0f), v02));
        } else if (v02 != this.I) {
            ave.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(ave.v0(null, ave.k5, false));
        this.r.setTextColor(ave.v0(null, ave.d5, false));
        int i = ave.Fi;
        this.s.setTextColor(ave.v0(null, i, false));
        this.w.setTextColor(ave.v0(null, i, false));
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
