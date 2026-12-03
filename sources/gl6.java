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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gl6 extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public final PointF E;
    public int F;
    public final oz3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final u8c f;
    public final ss4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public gl6(Context context, ViewGroup viewGroup, View view, String str, final oz3 oz3Var) {
        super(context);
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = oz3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new dl6(this));
        addView(view2, sye.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, sye.c(-1.0f, -1));
        u8c u8cVar = new u8c(getContext());
        this.f = u8cVar;
        u8cVar.setTransformType(1);
        final byte b = 0;
        u8cVar.setDrawBackground(false);
        ss4 ss4Var = new ss4(null, context, false);
        this.h = ss4Var;
        ss4Var.addView(u8cVar, sye.e(56, 56, 17));
        ss4Var.a(u8cVar);
        ss4Var.setOnClickListener(new View.OnClickListener() { // from class: el6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                oz3 oz3Var2 = oz3Var;
                gl6 gl6Var = this;
                switch (b2) {
                    case 0:
                        oz3Var2.F(gl6Var);
                        break;
                    default:
                        oz3Var2.F(gl6Var);
                        break;
                }
            }
        });
        ss4Var.setContentDescription(qf6.M0(2131751311, null));
        addView(ss4Var, sye.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, sye.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(qf6.M0(2131751773, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView l = op8.l(frameLayout, textView, sye.d(-1, -2.0f, qf6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(pl.o());
        l.setSingleLine();
        frameLayout.addView(l, sye.d(-1, -2.0f, qf6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = pl.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(qf6.M0(2131751292, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = pl.M(6.0f);
        int i = wtb.Ni;
        textView2.setBackground(wtb.H0(M2, wtb.w0(null, i, false)));
        textView2.setOnClickListener(new dl6(this, oz3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView l2 = op8.l(frameLayout, textView2, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(qf6.M0(2131752109, null));
        l2.setSingleLine();
        final byte b2 = 1;
        l2.setTextSize(1, 16.0f);
        l2.setBackground(wtb.H0(pl.M(6.0f), wtb.w0(null, i, false)));
        l2.setOnClickListener(new View.OnClickListener() { // from class: el6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                oz3 oz3Var2 = oz3Var;
                gl6 gl6Var = this;
                switch (b22) {
                    case 0:
                        oz3Var2.F(gl6Var);
                        break;
                    default:
                        oz3Var2.F(gl6Var);
                        break;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i2, M, i2);
        frameLayout.addView(l2, sye.d(-2, -2.0f, (qf6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        zoc.b(view, viewGroup, pointF);
        ss4Var.setTranslationX(pointF.x);
        ss4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((sl6) this.a.b).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new fl6(this, (byte) 1));
        duration.addUpdateListener(new cl6(this, (byte) 0));
        duration.setInterpolator(k63.f);
        duration.start();
    }

    public final void b() {
        int w0 = wtb.w0(null, wtb.O9, false);
        u8c u8cVar = this.f;
        u8cVar.setColor(w0);
        u8cVar.setBackgroundColor(wtb.w0(null, wtb.P9, false));
        int w02 = wtb.w0(null, wtb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(wtb.b0(pl.M(12.0f), w02));
        } else if (w02 != this.F) {
            wtb.A1(w02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = w02;
        this.n.setTextColor(wtb.w0(null, wtb.q5, false));
        this.r.setTextColor(wtb.w0(null, wtb.j5, false));
        int i = wtb.Ni;
        this.s.setTextColor(wtb.w0(null, i, false));
        this.w.setTextColor(wtb.w0(null, i, false));
        this.h.updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        FrameLayout frameLayout = this.x;
        int measuredHeight = frameLayout.getMeasuredHeight();
        int translationY = (int) (this.h.getTranslationY() - pl.M(32.0f));
        frameLayout.layout(frameLayout.getLeft(), translationY - measuredHeight, frameLayout.getRight(), translationY);
    }
}
