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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lk6 extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public final PointF E;
    public int F;
    public final tq3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final z7c f;
    public final yr4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public lk6(Context context, ViewGroup viewGroup, View view, String str, final tq3 tq3Var) {
        super(context);
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = tq3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new ik6(this));
        addView(view2, uxe.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, uxe.c(-1.0f, -1));
        z7c z7cVar = new z7c(getContext());
        this.f = z7cVar;
        z7cVar.setTransformType(1);
        final byte b = 0;
        z7cVar.setDrawBackground(false);
        yr4 yr4Var = new yr4(null, context, false);
        this.h = yr4Var;
        yr4Var.addView(z7cVar, uxe.e(56, 56, 17));
        yr4Var.a(z7cVar);
        yr4Var.setOnClickListener(new View.OnClickListener() { // from class: jk6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                tq3 tq3Var2 = tq3Var;
                lk6 lk6Var = this;
                switch (b2) {
                    case 0:
                        tq3Var2.N(lk6Var);
                        break;
                    default:
                        tq3Var2.N(lk6Var);
                        break;
                }
            }
        });
        yr4Var.setContentDescription(ve6.M0(2131751311, null));
        addView(yr4Var, uxe.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, uxe.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(ve6.M0(2131751773, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView l = yo8.l(frameLayout, textView, uxe.d(-1, -2.0f, ve6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(gl.o());
        l.setSingleLine();
        frameLayout.addView(l, uxe.d(-1, -2.0f, ve6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = gl.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(ve6.M0(2131751292, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = gl.M(6.0f);
        int i = ctb.Ni;
        textView2.setBackground(ctb.H0(M2, ctb.w0(null, i, false)));
        textView2.setOnClickListener(new ik6(this, tq3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView l2 = yo8.l(frameLayout, textView2, uxe.d(-2, -2.0f, (ve6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(ve6.M0(2131752109, null));
        l2.setSingleLine();
        final byte b2 = 1;
        l2.setTextSize(1, 16.0f);
        l2.setBackground(ctb.H0(gl.M(6.0f), ctb.w0(null, i, false)));
        l2.setOnClickListener(new View.OnClickListener() { // from class: jk6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                tq3 tq3Var2 = tq3Var;
                lk6 lk6Var = this;
                switch (b22) {
                    case 0:
                        tq3Var2.N(lk6Var);
                        break;
                    default:
                        tq3Var2.N(lk6Var);
                        break;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i2, M, i2);
        frameLayout.addView(l2, uxe.d(-2, -2.0f, (ve6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        aoc.b(view, viewGroup, pointF);
        yr4Var.setTranslationX(pointF.x);
        yr4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((xk6) this.a.a).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new kk6(this, (byte) 1));
        duration.addUpdateListener(new hk6(this, (byte) 0));
        duration.setInterpolator(q53.f);
        duration.start();
    }

    public final void b() {
        int w0 = ctb.w0(null, ctb.O9, false);
        z7c z7cVar = this.f;
        z7cVar.setColor(w0);
        z7cVar.setBackgroundColor(ctb.w0(null, ctb.P9, false));
        int w02 = ctb.w0(null, ctb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(ctb.b0(gl.M(12.0f), w02));
        } else if (w02 != this.F) {
            ctb.A1(w02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = w02;
        this.n.setTextColor(ctb.w0(null, ctb.q5, false));
        this.r.setTextColor(ctb.w0(null, ctb.j5, false));
        int i = ctb.Ni;
        this.s.setTextColor(ctb.w0(null, i, false));
        this.w.setTextColor(ctb.w0(null, i, false));
        this.h.updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - gl.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
