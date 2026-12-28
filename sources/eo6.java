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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eo6 extends FrameLayout {
    public static final /* synthetic */ int J = 0;
    public final PointF H;
    public int I;
    public final ae3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final zxe f;
    public final qu4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public eo6(Context context, ViewGroup viewGroup, View view, String str, final ae3 ae3Var) {
        super(context);
        PointF pointF = new PointF();
        this.H = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = ae3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new bo6(this));
        addView(view2, nqh.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, nqh.c(-1.0f, -1));
        zxe zxeVar = new zxe(getContext());
        this.f = zxeVar;
        zxeVar.setTransformType(1);
        final byte b = 0;
        zxeVar.setDrawBackground(false);
        qu4 qu4Var = new qu4(null, context, false);
        this.h = qu4Var;
        qu4Var.addView(zxeVar, nqh.e(56, 56, 17));
        qu4Var.a(zxeVar);
        qu4Var.setOnClickListener(new View.OnClickListener() { // from class: co6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                ae3 ae3Var2 = ae3Var;
                eo6 eo6Var = this;
                switch (b2) {
                    case 0:
                        ae3Var2.B(eo6Var);
                        break;
                    default:
                        ae3Var2.B(eo6Var);
                        break;
                }
            }
        });
        qu4Var.setContentDescription(ki6.M0(2131751277, null));
        addView(qu4Var, nqh.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, nqh.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(ki6.M0(2131751739, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView m = vs8.m(frameLayout, textView, nqh.d(-1, -2.0f, ki6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = m;
        m.setText(str);
        m.setTextSize(1, 18.0f);
        m.setTypeface(nm.o());
        m.setSingleLine();
        frameLayout.addView(m, nqh.d(-1, -2.0f, ki6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = nm.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(ki6.M0(2131751258, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = nm.M(6.0f);
        int i = aje.Fi;
        textView2.setBackground(aje.H0(M2, aje.v0(null, i, false)));
        textView2.setOnClickListener(new bo6(this, ae3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView m2 = vs8.m(frameLayout, textView2, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = m2;
        m2.setText(ki6.M0(2131752075, null));
        m2.setSingleLine();
        final byte b2 = 1;
        m2.setTextSize(1, 16.0f);
        m2.setBackground(aje.H0(nm.M(6.0f), aje.v0(null, i, false)));
        m2.setOnClickListener(new View.OnClickListener() { // from class: co6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                ae3 ae3Var2 = ae3Var;
                eo6 eo6Var = this;
                switch (b22) {
                    case 0:
                        ae3Var2.B(eo6Var);
                        break;
                    default:
                        ae3Var2.B(eo6Var);
                        break;
                }
            }
        });
        m2.setTypeface(typeface);
        m2.setPadding(M, i2, M, i2);
        frameLayout.addView(m2, nqh.d(-2, -2.0f, (ki6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        wff.b(view, viewGroup, pointF);
        qu4Var.setTranslationX(pointF.x);
        qu4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((oo6) this.a.b).m0.f0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new do6(this, (byte) 1));
        duration.addUpdateListener(new ao6(this, (byte) 0));
        duration.setInterpolator(h63.f);
        duration.start();
    }

    public final void b() {
        int v0 = aje.v0(null, aje.I9, false);
        zxe zxeVar = this.f;
        zxeVar.setColor(v0);
        zxeVar.setBackgroundColor(aje.v0(null, aje.J9, false));
        int v02 = aje.v0(null, aje.b5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(aje.Z(nm.M(12.0f), v02));
        } else if (v02 != this.I) {
            aje.B1(v02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.I = v02;
        this.n.setTextColor(aje.v0(null, aje.k5, false));
        this.r.setTextColor(aje.v0(null, aje.d5, false));
        int i = aje.Fi;
        this.s.setTextColor(aje.v0(null, i, false));
        this.w.setTextColor(aje.v0(null, i, false));
        this.h.updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - nm.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
