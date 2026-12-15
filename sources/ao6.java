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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ao6 extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public final PointF E;
    public int F;
    public final pd3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final edc f;
    public final wt4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public ao6(Context context, ViewGroup viewGroup, View view, String str, final pd3 pd3Var) {
        super(context);
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = pd3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new xn6(this));
        addView(view2, j3f.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, j3f.c(-1.0f, -1));
        edc edcVar = new edc(getContext());
        this.f = edcVar;
        edcVar.setTransformType(1);
        final byte b = 0;
        edcVar.setDrawBackground(false);
        wt4 wt4Var = new wt4(null, context, false);
        this.h = wt4Var;
        wt4Var.addView(edcVar, j3f.e(56, 56, 17));
        wt4Var.a(edcVar);
        wt4Var.setOnClickListener(new View.OnClickListener() { // from class: yn6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                pd3 pd3Var2 = pd3Var;
                ao6 ao6Var = this;
                switch (b2) {
                    case 0:
                        pd3Var2.H(ao6Var);
                        break;
                    default:
                        pd3Var2.H(ao6Var);
                        break;
                }
            }
        });
        wt4Var.setContentDescription(ii6.M0(2131751313, null));
        addView(wt4Var, j3f.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, j3f.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(ii6.M0(2131751775, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView l = dt8.l(frameLayout, textView, j3f.d(-1, -2.0f, ii6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(bm.o());
        l.setSingleLine();
        frameLayout.addView(l, j3f.d(-1, -2.0f, ii6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = bm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(ii6.M0(2131751294, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = bm.M(6.0f);
        int i = eyb.Fi;
        textView2.setBackground(eyb.G0(M2, eyb.v0(null, i, false)));
        textView2.setOnClickListener(new xn6(this, pd3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView l2 = dt8.l(frameLayout, textView2, j3f.d(-2, -2.0f, (ii6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(ii6.M0(2131752111, null));
        l2.setSingleLine();
        final byte b2 = 1;
        l2.setTextSize(1, 16.0f);
        l2.setBackground(eyb.G0(bm.M(6.0f), eyb.v0(null, i, false)));
        l2.setOnClickListener(new View.OnClickListener() { // from class: yn6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                pd3 pd3Var2 = pd3Var;
                ao6 ao6Var = this;
                switch (b22) {
                    case 0:
                        pd3Var2.H(ao6Var);
                        break;
                    default:
                        pd3Var2.H(ao6Var);
                        break;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i2, M, i2);
        frameLayout.addView(l2, j3f.d(-2, -2.0f, (ii6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        itc.b(view, viewGroup, pointF);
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
        ((ko6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new zn6(this, (byte) 1));
        duration.addUpdateListener(new wn6(this, (byte) 0));
        duration.setInterpolator(f73.f);
        duration.start();
    }

    public final void b() {
        int v0 = eyb.v0(null, eyb.I9, false);
        edc edcVar = this.f;
        edcVar.setColor(v0);
        edcVar.setBackgroundColor(eyb.v0(null, eyb.J9, false));
        int v02 = eyb.v0(null, eyb.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(eyb.Y(bm.M(12.0f), v02));
        } else if (v02 != this.F) {
            eyb.A1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = v02;
        this.n.setTextColor(eyb.v0(null, eyb.k5, false));
        this.r.setTextColor(eyb.v0(null, eyb.d5, false));
        int i = eyb.Fi;
        this.s.setTextColor(eyb.v0(null, i, false));
        this.w.setTextColor(eyb.v0(null, i, false));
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
