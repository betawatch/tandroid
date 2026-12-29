// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class o53 extends FrameLayout {
    public final s53 H;
    public boolean I;
    public final hlb a;
    public wj8 b;
    public final sn c;
    public final sn d;
    public final n53 e;
    public final FrameLayout f;
    public final g53 h;
    public final r53 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public o53(Context context, hlb hlbVar) {
        super(context);
        this.s = 0.0f;
        final byte b = 2;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.H = new s53();
        this.a = hlbVar;
        n53 n53Var = new n53(this, context);
        this.e = n53Var;
        i63 i63Var = i63.h;
        this.c = new sn(n53Var, 0L, 320L, i63Var);
        this.d = new sn(n53Var, 0L, 320L, i63Var);
        final byte b2 = 1;
        g53 g53Var = new g53(this, context, b2);
        this.h = g53Var;
        g53Var.setListener(new sw9((Object) this, (byte) 27));
        addView(g53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, euh.e(-1, -1, ex7.D1));
        r53 r53Var = new r53(context);
        this.n = r53Var;
        r53Var.setListener(new h53(this, b2));
        frameLayout.addView(r53Var, euh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, euh.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        eu2.t(textView, 1, 14.0f);
        final byte b3 = 0;
        textView.setBackground(yle.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(fj6.M0(2131752532, null));
        textView.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView, euh.e(-2, -1, ex7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: m53
            public final /* synthetic */ o53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                o53 o53Var = this.b;
                switch (b4) {
                    case 0:
                        ((elb) o53Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        o53Var.h.l(true);
                        r53 r53Var2 = o53Var.n;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        break;
                    default:
                        wj8 wj8Var = o53Var.b;
                        if (wj8Var != null) {
                            wj8Var.M0 = new tv6();
                            o53Var.h.a(o53Var.b.M0);
                            wj8 wj8Var2 = o53Var.b;
                            wj8Var2.M0.z = wj8Var2.getOrientation();
                            o53Var.b.k();
                            o53Var.b.requestLayout();
                            o53Var.b.E0.requestLayout();
                            o53Var.b.E0.invalidate();
                            o53Var.b.E0.post(new wa2(o53Var, (byte) 25));
                        }
                        ((elb) o53Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setBackground(yle.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(fj6.M0(2131751619, null));
        textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView2, euh.e(-2, -1, ex7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: m53
            public final /* synthetic */ o53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                o53 o53Var = this.b;
                switch (b4) {
                    case 0:
                        ((elb) o53Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        o53Var.h.l(true);
                        r53 r53Var2 = o53Var.n;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        break;
                    default:
                        wj8 wj8Var = o53Var.b;
                        if (wj8Var != null) {
                            wj8Var.M0 = new tv6();
                            o53Var.h.a(o53Var.b.M0);
                            wj8 wj8Var2 = o53Var.b;
                            wj8Var2.M0.z = wj8Var2.getOrientation();
                            o53Var.b.k();
                            o53Var.b.requestLayout();
                            o53Var.b.E0.requestLayout();
                            o53Var.b.E0.invalidate();
                            o53Var.b.E0.post(new wa2(o53Var, (byte) 25));
                        }
                        ((elb) o53Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(nm.o());
        textView3.setBackground(yle.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(fj6.M0(2131744104, null));
        textView3.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView3, euh.e(-2, -1, ex7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: m53
            public final /* synthetic */ o53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                o53 o53Var = this.b;
                switch (b4) {
                    case 0:
                        ((elb) o53Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        o53Var.h.l(true);
                        r53 r53Var2 = o53Var.n;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        break;
                    default:
                        wj8 wj8Var = o53Var.b;
                        if (wj8Var != null) {
                            wj8Var.M0 = new tv6();
                            o53Var.h.a(o53Var.b.M0);
                            wj8 wj8Var2 = o53Var.b;
                            wj8Var2.M0.z = wj8Var2.getOrientation();
                            o53Var.b.k();
                            o53Var.b.requestLayout();
                            o53Var.b.E0.requestLayout();
                            o53Var.b.E0.invalidate();
                            o53Var.b.E0.post(new wa2(o53Var, (byte) 25));
                        }
                        ((elb) o53Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        new LinearLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        wj8 wj8Var = this.b;
        if (wj8Var == null) {
            return 1;
        }
        return (wj8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentWidth() : this.b.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        wj8 wj8Var = this.b;
        if (wj8Var == null) {
            return 1;
        }
        return (wj8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentHeight() : this.b.getContentWidth();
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
        float M = nm.M(52.0f);
        g53 g53Var = this.h;
        g53Var.setTopPadding(M);
        g53Var.setBottomPadding(nm.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(wj8 wj8Var) {
        if (wj8Var == null) {
            return;
        }
        this.b = wj8Var;
        setVisibility(0);
        this.I = false;
        g53 g53Var = this.h;
        g53Var.N = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        wj8Var.getLocationOnScreen(this.y);
        tv6 tv6Var = wj8Var.M0;
        if (tv6Var == null) {
            tv6Var = null;
        }
        g53Var.p(wj8Var.getOrientation(), this.H, tv6Var);
        float rotation = g53Var.getRotation();
        r53 r53Var = this.n;
        r53Var.setRotation(rotation);
        sn snVar = this.c;
        if (tv6Var != null) {
            r53Var.b(tv6Var.d);
            r53Var.setRotated(tv6Var.k != 0);
            r53Var.setMirrored(tv6Var.l);
            snVar.g(tv6Var.l, false);
        } else {
            r53Var.b(0.0f);
            r53Var.setRotated(false);
            r53Var.setMirrored(false);
            snVar.getClass();
            snVar.f(false, 0.0f);
        }
        g53Var.r(false);
        n53 n53Var = this.e;
        n53Var.setVisibility(0);
        n53Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        g53 g53Var = this.h;
        CropAreaView cropAreaView = g53Var.a;
        CropAreaView cropAreaView2 = g53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
