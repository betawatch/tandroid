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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fl6 extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public final PointF E;
    public int F;
    public final nz3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final u8c f;
    public final rs4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public fl6(Context context, ViewGroup viewGroup, View view, String str, final nz3 nz3Var) {
        super(context);
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = nz3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new cl6(this));
        addView(view2, tye.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, tye.c(-1.0f, -1));
        u8c u8cVar = new u8c(getContext());
        this.f = u8cVar;
        u8cVar.setTransformType(1);
        final byte b = 0;
        u8cVar.setDrawBackground(false);
        rs4 rs4Var = new rs4(null, context, false);
        this.h = rs4Var;
        rs4Var.addView(u8cVar, tye.e(56, 56, 17));
        rs4Var.a(u8cVar);
        rs4Var.setOnClickListener(new View.OnClickListener() { // from class: dl6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                nz3 nz3Var2 = nz3Var;
                fl6 fl6Var = this;
                switch (b2) {
                    case 0:
                        nz3Var2.F(fl6Var);
                        break;
                    default:
                        nz3Var2.F(fl6Var);
                        break;
                }
            }
        });
        rs4Var.setContentDescription(pf6.M0(2131751311, null));
        addView(rs4Var, tye.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, tye.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(pf6.M0(2131751773, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView l = op8.l(frameLayout, textView, tye.d(-1, -2.0f, pf6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(ol.o());
        l.setSingleLine();
        frameLayout.addView(l, tye.d(-1, -2.0f, pf6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = ol.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(pf6.M0(2131751292, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = ol.M(6.0f);
        int i = xtb.Ni;
        textView2.setBackground(xtb.H0(M2, xtb.w0(null, i, false)));
        textView2.setOnClickListener(new cl6(this, nz3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView l2 = op8.l(frameLayout, textView2, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(pf6.M0(2131752109, null));
        l2.setSingleLine();
        final byte b2 = 1;
        l2.setTextSize(1, 16.0f);
        l2.setBackground(xtb.H0(ol.M(6.0f), xtb.w0(null, i, false)));
        l2.setOnClickListener(new View.OnClickListener() { // from class: dl6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                nz3 nz3Var2 = nz3Var;
                fl6 fl6Var = this;
                switch (b22) {
                    case 0:
                        nz3Var2.F(fl6Var);
                        break;
                    default:
                        nz3Var2.F(fl6Var);
                        break;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i2, M, i2);
        frameLayout.addView(l2, tye.d(-2, -2.0f, (pf6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        zoc.b(view, viewGroup, pointF);
        rs4Var.setTranslationX(pointF.x);
        rs4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((rl6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new el6(this, (byte) 1));
        duration.addUpdateListener(new bl6(this, (byte) 0));
        duration.setInterpolator(j63.f);
        duration.start();
    }

    public final void b() {
        int w0 = xtb.w0(null, xtb.O9, false);
        u8c u8cVar = this.f;
        u8cVar.setColor(w0);
        u8cVar.setBackgroundColor(xtb.w0(null, xtb.P9, false));
        int w02 = xtb.w0(null, xtb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(xtb.b0(ol.M(12.0f), w02));
        } else if (w02 != this.F) {
            xtb.A1(w02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = w02;
        this.n.setTextColor(xtb.w0(null, xtb.q5, false));
        this.r.setTextColor(xtb.w0(null, xtb.j5, false));
        int i = xtb.Ni;
        this.s.setTextColor(xtb.w0(null, i, false));
        this.w.setTextColor(xtb.w0(null, i, false));
        this.h.updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - ol.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
