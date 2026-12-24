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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class po6 extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public final PointF E;
    public int F;
    public final en4 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final vfc f;
    public final wt4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public po6(Context context, ViewGroup viewGroup, View view, String str, final en4 en4Var) {
        super(context);
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = en4Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new mo6(this));
        addView(view2, n6f.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, n6f.c(-1.0f, -1));
        vfc vfcVar = new vfc(getContext());
        this.f = vfcVar;
        vfcVar.setTransformType(1);
        final byte b = 0;
        vfcVar.setDrawBackground(false);
        wt4 wt4Var = new wt4(null, context, false);
        this.h = wt4Var;
        wt4Var.addView(vfcVar, n6f.e(56, 56, 17));
        wt4Var.a(vfcVar);
        wt4Var.setOnClickListener(new View.OnClickListener() { // from class: no6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                en4 en4Var2 = en4Var;
                po6 po6Var = this;
                switch (b2) {
                    case 0:
                        en4Var2.T(po6Var);
                        break;
                    default:
                        en4Var2.T(po6Var);
                        break;
                }
            }
        });
        wt4Var.setContentDescription(wi6.M0(2131751310, null));
        addView(wt4Var, n6f.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, n6f.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(wi6.M0(2131751772, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView m = vu8.m(frameLayout, textView, n6f.d(-1, -2.0f, wi6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(bm.o());
        m.setSingleLine();
        frameLayout.addView(m, n6f.d(-1, -2.0f, wi6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = bm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(wi6.M0(2131751291, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = bm.M(6.0f);
        int i = p0c.Fi;
        textView2.setBackground(p0c.H0(M2, p0c.v0(null, i, false)));
        textView2.setOnClickListener(new mo6(this, en4Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView m2 = vu8.m(frameLayout, textView2, n6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(wi6.M0(2131752108, null));
        m2.setSingleLine();
        final byte b2 = 1;
        m2.setTextSize(1, 16.0f);
        m2.setBackground(p0c.H0(bm.M(6.0f), p0c.v0(null, i, false)));
        m2.setOnClickListener(new View.OnClickListener() { // from class: no6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                en4 en4Var2 = en4Var;
                po6 po6Var = this;
                switch (b22) {
                    case 0:
                        en4Var2.T(po6Var);
                        break;
                    default:
                        en4Var2.T(po6Var);
                        break;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i2, M, i2);
        frameLayout.addView(m2, n6f.d(-2, -2.0f, (wi6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        rwc.b(view, viewGroup, pointF);
        wt4Var.setTranslationX(pointF.x);
        wt4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((bp6) this.a.b).j0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new oo6(this, (byte) 1));
        duration.addUpdateListener(new lo6(this, (byte) 0));
        duration.setInterpolator(a73.f);
        duration.start();
    }

    public final void b() {
        int v0 = p0c.v0(null, p0c.I9, false);
        vfc vfcVar = this.f;
        vfcVar.setColor(v0);
        vfcVar.setBackgroundColor(p0c.v0(null, p0c.J9, false));
        int v02 = p0c.v0(null, p0c.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(p0c.Z(bm.M(12.0f), v02));
        } else if (v02 != this.F) {
            p0c.A1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = v02;
        this.n.setTextColor(p0c.v0(null, p0c.k5, false));
        this.r.setTextColor(p0c.v0(null, p0c.d5, false));
        int i = p0c.Fi;
        this.s.setTextColor(p0c.v0(null, i, false));
        this.w.setTextColor(p0c.v0(null, i, false));
        this.h.updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - bm.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
