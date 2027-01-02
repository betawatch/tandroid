// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ls0 extends LinearLayout {
    public final /* synthetic */ byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public ls0(int i, ave aveVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        uwa uwaVar = new uwa(context, 70, 0);
        frameLayout.addView(uwaVar, f2i.c(-1.0f, -1));
        bu4 bu4Var = new bu4(context, 1, 2);
        this.c = bu4Var;
        rt4 rt4Var = bu4Var.b;
        rt4Var.z = eve.Ok;
        rt4Var.A = eve.Pk;
        rt4Var.b();
        bu4Var.setStarParticlesView(uwaVar);
        frameLayout.addView(bu4Var, f2i.d(jq7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        bu4Var.setPaused(false);
        cxa cxaVar = new cxa(i, aveVar, context);
        this.d = cxaVar;
        bai.a(cxaVar);
        cxaVar.setOnClickListener(new baa(this, (byte) 14));
        frameLayout.addView(cxaVar, f2i.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, f2i.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        sr2.s(textView, 1, 20.0f);
        int i2 = eve.d5;
        fwe.X(textView, i2, aveVar);
        textView.setGravity(17);
        addView(textView, f2i.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        fwe.X(textView2, i2, aveVar);
        textView2.setGravity(17);
        addView(textView2, f2i.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                un unVar = (un) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(eve.u0(eve.U6, (ave) this.b));
                a89 a89Var = (a89) this.c;
                if (a89Var != null) {
                    paint.setAlpha((int) (unVar.f(false, a89Var.canScrollVertically(1) ? 1.0f : 0.0f) * 255.0f));
                } else {
                    paint.setAlpha((int) (unVar.f(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), pm.i1(), paint);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    public ls0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, f2i.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        addView(textView, f2i.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        x76 x76Var = new x76(context, null);
        this.c = x76Var;
        x76Var.setTextSize(1, 14.0f);
        x76Var.setLineSpacing(pm.M(2.0f), 1.0f);
        x76Var.setGravity(1);
        addView(x76Var, f2i.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, f2i.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public ls0(Context context, ave aveVar) {
        super(context);
        setPadding(pm.M(24.0f), pm.M(21.0f), pm.M(24.0f), pm.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = eve.s6;
        fwe.X(textView, i, aveVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, f2i.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, aveVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(pm.M(200.0f));
        xbVar.i(md6.M0(2131746248, null), false, true);
        addView(xbVar, f2i.r(-2, 44, 17));
        ks0 ks0Var = new ks0(context, aveVar, (byte) 0);
        this.d = ks0Var;
        fwe.X(ks0Var, i, aveVar);
        ks0Var.setText(md6.M0(2131746234, null));
        ks0Var.setTextSize(1, 14.0f);
        ks0Var.setTextAlignment(4);
        ks0Var.setGravity(17);
        ks0Var.setTypeface(pm.o());
        addView(ks0Var, f2i.t(jq7.u2, -2, 17, 0, 17, 0, 12));
        e61 e61Var = new e61(aveVar, context, false);
        this.e = e61Var;
        e61Var.setMinWidth(pm.M(200.0f));
        addView(e61Var, f2i.r(-2, 44, 17));
    }

    public ls0(Context context, ave aveVar, a89 a89Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new un(this);
        this.b = aveVar;
        this.c = a89Var;
    }
}
