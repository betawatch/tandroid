// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class q53 extends FrameLayout {
    public final u53 E;
    public boolean F;
    public final dhb a;
    public we8 b;
    public final um c;
    public final um d;
    public final p53 e;
    public final FrameLayout f;
    public final i53 h;
    public final t53 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public q53(Context context, dhb dhbVar) {
        super(context);
        this.s = 0.0f;
        final byte b = 2;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new u53();
        this.a = dhbVar;
        p53 p53Var = new p53(this, context);
        this.e = p53Var;
        k63 k63Var = k63.h;
        this.c = new um(p53Var, 0L, 320L, k63Var);
        this.d = new um(p53Var, 0L, 320L, k63Var);
        final byte b2 = 1;
        i53 i53Var = new i53(this, context, b2);
        this.h = i53Var;
        i53Var.setListener(new if9(this, (byte) 23));
        addView(i53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, sye.e(-1, -1, es7.D1));
        t53 t53Var = new t53(context);
        this.n = t53Var;
        t53Var.setListener(new j53(this, b2));
        frameLayout.addView(t53Var, sye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, sye.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        zt2.s(textView, 1, 14.0f);
        final byte b3 = 0;
        textView.setBackground(wtb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(qf6.M0(2131752562, null));
        textView.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView, sye.e(-2, -1, es7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: o53
            public final /* synthetic */ q53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                q53 q53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ahb) q53Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        q53Var.h.l(true);
                        t53 t53Var2 = q53Var.n;
                        t53Var2.setRotated(false);
                        t53Var2.setMirrored(false);
                        t53Var2.b(0.0f);
                        break;
                    default:
                        we8 we8Var = q53Var.b;
                        if (we8Var != null) {
                            we8Var.J0 = new es6();
                            q53Var.h.a(q53Var.b.J0);
                            we8 we8Var2 = q53Var.b;
                            we8Var2.J0.z = we8Var2.getOrientation();
                            q53Var.b.k();
                            q53Var.b.requestLayout();
                            q53Var.b.B0.requestLayout();
                            q53Var.b.B0.invalidate();
                            q53Var.b.B0.post(new ce2(q53Var, (byte) 23));
                        }
                        ((ahb) q53Var).G.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setBackground(wtb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(qf6.M0(2131751653, null));
        textView2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView2, sye.e(-2, -1, es7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: o53
            public final /* synthetic */ q53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                q53 q53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ahb) q53Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        q53Var.h.l(true);
                        t53 t53Var2 = q53Var.n;
                        t53Var2.setRotated(false);
                        t53Var2.setMirrored(false);
                        t53Var2.b(0.0f);
                        break;
                    default:
                        we8 we8Var = q53Var.b;
                        if (we8Var != null) {
                            we8Var.J0 = new es6();
                            q53Var.h.a(q53Var.b.J0);
                            we8 we8Var2 = q53Var.b;
                            we8Var2.J0.z = we8Var2.getOrientation();
                            q53Var.b.k();
                            q53Var.b.requestLayout();
                            q53Var.b.B0.requestLayout();
                            q53Var.b.B0.invalidate();
                            q53Var.b.B0.post(new ce2(q53Var, (byte) 23));
                        }
                        ((ahb) q53Var).G.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pl.o());
        textView3.setBackground(wtb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(qf6.M0(2131744325, null));
        textView3.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView3, sye.e(-2, -1, es7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: o53
            public final /* synthetic */ q53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                q53 q53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ahb) q53Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        q53Var.h.l(true);
                        t53 t53Var2 = q53Var.n;
                        t53Var2.setRotated(false);
                        t53Var2.setMirrored(false);
                        t53Var2.b(0.0f);
                        break;
                    default:
                        we8 we8Var = q53Var.b;
                        if (we8Var != null) {
                            we8Var.J0 = new es6();
                            q53Var.h.a(q53Var.b.J0);
                            we8 we8Var2 = q53Var.b;
                            we8Var2.J0.z = we8Var2.getOrientation();
                            q53Var.b.k();
                            q53Var.b.requestLayout();
                            q53Var.b.B0.requestLayout();
                            q53Var.b.B0.invalidate();
                            q53Var.b.B0.post(new ce2(q53Var, (byte) 23));
                        }
                        ((ahb) q53Var).G.l0(-1, false, true);
                        break;
                }
            }
        });
        new LinearLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        we8 we8Var = this.b;
        if (we8Var == null) {
            return 1;
        }
        return (we8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentWidth() : this.b.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        we8 we8Var = this.b;
        if (we8Var == null) {
            return 1;
        }
        return (we8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentHeight() : this.b.getContentWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.s;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float M = pl.M(52.0f);
        i53 i53Var = this.h;
        i53Var.setTopPadding(M);
        i53Var.setBottomPadding(pl.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(we8 we8Var) {
        if (we8Var == null) {
            return;
        }
        this.b = we8Var;
        setVisibility(0);
        this.F = false;
        i53 i53Var = this.h;
        i53Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        we8Var.getLocationOnScreen(this.y);
        es6 es6Var = we8Var.J0;
        if (es6Var == null) {
            es6Var = null;
        }
        i53Var.p(we8Var.getOrientation(), this.E, es6Var);
        float rotation = i53Var.getRotation();
        t53 t53Var = this.n;
        t53Var.setRotation(rotation);
        um umVar = this.c;
        if (es6Var != null) {
            t53Var.b(es6Var.d);
            t53Var.setRotated(es6Var.k != 0);
            t53Var.setMirrored(es6Var.l);
            umVar.f(es6Var.l, false);
        } else {
            t53Var.b(0.0f);
            t53Var.setRotated(false);
            t53Var.setMirrored(false);
            umVar.getClass();
            umVar.e(false, 0.0f);
        }
        i53Var.r(false);
        p53 p53Var = this.e;
        p53Var.setVisibility(0);
        p53Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        i53 i53Var = this.h;
        CropAreaView cropAreaView = i53Var.a;
        CropAreaView cropAreaView2 = i53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
