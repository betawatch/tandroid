// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class p53 extends FrameLayout {
    public final t53 E;
    public boolean F;
    public final dhb a;
    public we8 b;
    public final tm c;
    public final tm d;
    public final o53 e;
    public final FrameLayout f;
    public final h53 h;
    public final s53 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public p53(Context context, dhb dhbVar) {
        super(context);
        this.s = 0.0f;
        final byte b = 2;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new t53();
        this.a = dhbVar;
        o53 o53Var = new o53(this, context);
        this.e = o53Var;
        j63 j63Var = j63.h;
        this.c = new tm(o53Var, 0L, 320L, j63Var);
        this.d = new tm(o53Var, 0L, 320L, j63Var);
        final byte b2 = 1;
        h53 h53Var = new h53(this, context, b2);
        this.h = h53Var;
        h53Var.setListener(new if9(this, (byte) 23));
        addView(h53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, tye.e(-1, -1, es7.D1));
        s53 s53Var = new s53(context);
        this.n = s53Var;
        s53Var.setListener(new i53(this, b2));
        frameLayout.addView(s53Var, tye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, tye.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        wt2.t(textView, 1, 14.0f);
        final byte b3 = 0;
        textView.setBackground(xtb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(pf6.M0(2131752562, null));
        textView.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        frameLayout2.addView(textView, tye.e(-2, -1, es7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: n53
            public final /* synthetic */ p53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                p53 p53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ahb) p53Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        p53Var.h.l(true);
                        s53 s53Var2 = p53Var.n;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        break;
                    default:
                        we8 we8Var = p53Var.b;
                        if (we8Var != null) {
                            we8Var.J0 = new ds6();
                            p53Var.h.a(p53Var.b.J0);
                            we8 we8Var2 = p53Var.b;
                            we8Var2.J0.z = we8Var2.getOrientation();
                            p53Var.b.k();
                            p53Var.b.requestLayout();
                            p53Var.b.B0.requestLayout();
                            p53Var.b.B0.invalidate();
                            p53Var.b.B0.post(new be2(p53Var, (byte) 23));
                        }
                        ((ahb) p53Var).G.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setBackground(xtb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(pf6.M0(2131751653, null));
        textView2.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        frameLayout2.addView(textView2, tye.e(-2, -1, es7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: n53
            public final /* synthetic */ p53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                p53 p53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ahb) p53Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        p53Var.h.l(true);
                        s53 s53Var2 = p53Var.n;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        break;
                    default:
                        we8 we8Var = p53Var.b;
                        if (we8Var != null) {
                            we8Var.J0 = new ds6();
                            p53Var.h.a(p53Var.b.J0);
                            we8 we8Var2 = p53Var.b;
                            we8Var2.J0.z = we8Var2.getOrientation();
                            p53Var.b.k();
                            p53Var.b.requestLayout();
                            p53Var.b.B0.requestLayout();
                            p53Var.b.B0.invalidate();
                            p53Var.b.B0.post(new be2(p53Var, (byte) 23));
                        }
                        ((ahb) p53Var).G.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ol.o());
        textView3.setBackground(xtb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(pf6.M0(2131744328, null));
        textView3.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        frameLayout2.addView(textView3, tye.e(-2, -1, es7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: n53
            public final /* synthetic */ p53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                p53 p53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ahb) p53Var).G.l0(-1, false, true);
                        break;
                    case 1:
                        p53Var.h.l(true);
                        s53 s53Var2 = p53Var.n;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        break;
                    default:
                        we8 we8Var = p53Var.b;
                        if (we8Var != null) {
                            we8Var.J0 = new ds6();
                            p53Var.h.a(p53Var.b.J0);
                            we8 we8Var2 = p53Var.b;
                            we8Var2.J0.z = we8Var2.getOrientation();
                            p53Var.b.k();
                            p53Var.b.requestLayout();
                            p53Var.b.B0.requestLayout();
                            p53Var.b.B0.invalidate();
                            p53Var.b.B0.post(new be2(p53Var, (byte) 23));
                        }
                        ((ahb) p53Var).G.l0(-1, false, true);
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
        float M = ol.M(52.0f);
        h53 h53Var = this.h;
        h53Var.setTopPadding(M);
        h53Var.setBottomPadding(ol.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(we8 we8Var) {
        if (we8Var == null) {
            return;
        }
        this.b = we8Var;
        setVisibility(0);
        this.F = false;
        h53 h53Var = this.h;
        h53Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        we8Var.getLocationOnScreen(this.y);
        ds6 ds6Var = we8Var.J0;
        if (ds6Var == null) {
            ds6Var = null;
        }
        h53Var.p(we8Var.getOrientation(), this.E, ds6Var);
        float rotation = h53Var.getRotation();
        s53 s53Var = this.n;
        s53Var.setRotation(rotation);
        tm tmVar = this.c;
        if (ds6Var != null) {
            s53Var.b(ds6Var.d);
            s53Var.setRotated(ds6Var.k != 0);
            s53Var.setMirrored(ds6Var.l);
            tmVar.f(ds6Var.l, false);
        } else {
            s53Var.b(0.0f);
            s53Var.setRotated(false);
            s53Var.setMirrored(false);
            tmVar.getClass();
            tmVar.e(false, 0.0f);
        }
        h53Var.r(false);
        o53 o53Var = this.e;
        o53Var.setVisibility(0);
        o53Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        h53 h53Var = this.h;
        CropAreaView cropAreaView = h53Var.a;
        CropAreaView cropAreaView2 = h53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
