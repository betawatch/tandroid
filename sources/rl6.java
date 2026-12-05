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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rl6 extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public final PointF E;
    public int F;
    public final or3 a;
    public final ViewGroup b;
    public final View c;
    public final View d;
    public final View e;
    public final iac f;
    public final at4 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final TextView w;
    public final FrameLayout x;
    public boolean y;

    public rl6(Context context, ViewGroup viewGroup, View view, String str, final or3 or3Var) {
        super(context);
        PointF pointF = new PointF();
        this.E = pointF;
        this.b = viewGroup;
        this.c = view;
        this.a = or3Var;
        View view2 = new View(getContext());
        this.d = view2;
        view2.setOnClickListener(new ol6(this));
        addView(view2, j0f.c(-1.0f, -1));
        View view3 = new View(getContext());
        this.e = view3;
        view3.setBackgroundColor(TLObject.FLAG_30);
        view3.setAlpha(0.0f);
        addView(view3, j0f.c(-1.0f, -1));
        iac iacVar = new iac(getContext());
        this.f = iacVar;
        iacVar.setTransformType(1);
        final byte b = 0;
        iacVar.setDrawBackground(false);
        at4 at4Var = new at4(null, context, false);
        this.h = at4Var;
        at4Var.addView(iacVar, j0f.e(56, 56, 17));
        at4Var.a(iacVar);
        at4Var.setOnClickListener(new View.OnClickListener() { // from class: pl6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b2 = b;
                or3 or3Var2 = or3Var;
                rl6 rl6Var = this;
                switch (b2) {
                    case 0:
                        or3Var2.U(rl6Var);
                        break;
                    default:
                        or3Var2.U(rl6Var);
                        break;
                }
            }
        });
        at4Var.setContentDescription(ag6.M0(2131751311, null));
        addView(at4Var, j0f.e(56, 56, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        addView(frameLayout, j0f.d(-1, 140.0f, 49, 24.0f, 0.0f, 24.0f, 0.0f));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setText(ag6.M0(2131751773, null));
        textView.setTextSize(1, 14.0f);
        textView.setSingleLine();
        TextView l = xq8.l(frameLayout, textView, j0f.d(-1, -2.0f, ag6.a0 ? 5 : 3, 24.0f, 20.0f, 24.0f, 0.0f), context);
        this.r = l;
        l.setText(str);
        l.setTextSize(1, 18.0f);
        l.setTypeface(pl.o());
        l.setSingleLine();
        frameLayout.addView(l, j0f.d(-1, -2.0f, ag6.a0 ? 5 : 3, 24.0f, 48.0f, 24.0f, 0.0f));
        int M = pl.M(16.0f);
        TextView textView2 = new TextView(context);
        this.s = textView2;
        textView2.setText(ag6.M0(2131751292, null));
        textView2.setSingleLine();
        textView2.setTextSize(1, 16.0f);
        int M2 = pl.M(6.0f);
        int i = lvb.Ni;
        textView2.setBackground(lvb.H0(M2, lvb.w0(null, i, false)));
        textView2.setOnClickListener(new ol6(this, or3Var));
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        int i2 = M / 2;
        textView2.setPadding(M, i2, M, i2);
        TextView l2 = xq8.l(frameLayout, textView2, j0f.d(-2, -2.0f, (ag6.a0 ? 5 : 3) | 80, 8.0f, 8.0f, 8.0f, 8.0f), context);
        this.w = l2;
        l2.setText(ag6.M0(2131752109, null));
        l2.setSingleLine();
        final byte b2 = 1;
        l2.setTextSize(1, 16.0f);
        l2.setBackground(lvb.H0(pl.M(6.0f), lvb.w0(null, i, false)));
        l2.setOnClickListener(new View.OnClickListener() { // from class: pl6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                or3 or3Var2 = or3Var;
                rl6 rl6Var = this;
                switch (b22) {
                    case 0:
                        or3Var2.U(rl6Var);
                        break;
                    default:
                        or3Var2.U(rl6Var);
                        break;
                }
            }
        });
        l2.setTypeface(typeface);
        l2.setPadding(M, i2, M, i2);
        frameLayout.addView(l2, j0f.d(-2, -2.0f, (ag6.a0 ? 3 : 5) | 80, 8.0f, 8.0f, 8.0f, 8.0f));
        pqc.b(view, viewGroup, pointF);
        at4Var.setTranslationX(pointF.x);
        at4Var.setTranslationY(pointF.y);
        requestLayout();
        b();
    }

    public final void a() {
        if (this.y) {
            return;
        }
        this.y = true;
        ((cm6) this.a.a).h0.c0 = null;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(250L);
        duration.addListener(new ql6(this, (byte) 1));
        duration.addUpdateListener(new nl6(this, (byte) 0));
        duration.setInterpolator(j63.f);
        duration.start();
    }

    public final void b() {
        int w0 = lvb.w0(null, lvb.O9, false);
        iac iacVar = this.f;
        iacVar.setColor(w0);
        iacVar.setBackgroundColor(lvb.w0(null, lvb.P9, false));
        int w02 = lvb.w0(null, lvb.h5, false);
        FrameLayout frameLayout = this.x;
        if (frameLayout.getBackground() == null) {
            frameLayout.setBackground(lvb.b0(pl.M(12.0f), w02));
        } else if (w02 != this.F) {
            lvb.A1(w02, frameLayout.getBackground());
            frameLayout.invalidate();
        }
        this.F = w02;
        this.n.setTextColor(lvb.w0(null, lvb.q5, false));
        this.r.setTextColor(lvb.w0(null, lvb.j5, false));
        int i = lvb.Ni;
        this.s.setTextColor(lvb.w0(null, i, false));
        this.w.setTextColor(lvb.w0(null, i, false));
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
