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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oj6 extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public final PointF E;
    public int F;
    public final zh4 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final u6c f;
    public final br4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public oj6(Context context, ViewGroup viewGroup, View view, String str, final zh4 zh4Var) {
        super(context);
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = zh4Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new lj6(this));
        addView(view2, rwe.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, rwe.c(-1.0f, -1));
        u6c u6cVar = new u6c(getContext());
        this.f = u6cVar;
        u6cVar.setTransformType(1);
        final byte b = 0;
        u6cVar.setDrawBackground(false);
        br4 br4Var = new br4(null, context, false);
        this.h = br4Var;
        br4Var.addView(u6cVar, rwe.e(56, 56, 17));
        br4Var.a(u6cVar);
        br4Var.setOnClickListener(new View.OnClickListener() { // from class: mj6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                zh4 zh4Var2 = zh4Var;
                oj6 oj6Var = this;
                switch (b2) {
                    case 0:
                        zh4Var2.P(oj6Var);
                        break;
                    default:
                        zh4Var2.P(oj6Var);
                        break;
                }
            }
        });
        br4Var.setContentDescription(xd6.M0(2131751311, null));
        addView(br4Var, rwe.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, rwe.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(xd6.M0(2131751773, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView l = tn8.l(frameLayout, textView, rwe.d(-1, -2.0f, xd6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(hl.o());
        l.setSingleLine();
        frameLayout.addView(l, rwe.d(-1, -2.0f, xd6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = hl.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(xd6.M0(2131751292, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = hl.M(6.0f);
        int i = xrb.Ni;
        textView2.setBackground(xrb.H0(M2, xrb.w0(null, i, false)));
        textView2.setOnClickListener(new lj6(this, zh4Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView l2 = tn8.l(frameLayout, textView2, rwe.d(-2, -2.0f, (xd6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(xd6.M0(2131752109, null));
        l2.setSingleLine();
        final byte b2 = 1;
        l2.setTextSize(1, 16.0f);
        l2.setBackground(xrb.H0(hl.M(6.0f), xrb.w0(null, i, false)));
        l2.setOnClickListener(new View.OnClickListener() { // from class: mj6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                zh4 zh4Var2 = zh4Var;
                oj6 oj6Var = this;
                switch (b22) {
                    case 0:
                        zh4Var2.P(oj6Var);
                        break;
                    default:
                        zh4Var2.P(oj6Var);
                        break;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i2, M, i2);
        frameLayout.addView(l2, rwe.d(-2, -2.0f, (xd6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        xmc.b(view, viewGroup, pointF);
        br4Var.setTranslationX(pointF.x);
        br4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((zj6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new nj6(this, (byte) 1));
        duration.addUpdateListener(new kj6(this, (byte) 0));
        duration.setInterpolator(v43.f);
        duration.start();
    }

    public final void b() {
        int w0 = xrb.w0(null, xrb.O9, false);
        u6c u6cVar = this.f;
        u6cVar.setColor(w0);
        u6cVar.setBackgroundColor(xrb.w0(null, xrb.P9, false));
        int w02 = xrb.w0(null, xrb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(xrb.b0(hl.M(12.0f), w02));
        } else if (w02 != this.F) {
            xrb.A1(w02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = w02;
        this.n.setTextColor(xrb.w0(null, xrb.q5, false));
        this.r.setTextColor(xrb.w0(null, xrb.j5, false));
        int i = xrb.Ni;
        this.s.setTextColor(xrb.w0(null, i, false));
        this.w.setTextColor(xrb.w0(null, i, false));
        this.h.updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - hl.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
