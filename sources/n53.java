// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class n53 extends FrameLayout {
    public final r53 H;
    public boolean I;
    public final mjb a;
    public ei8 b;
    public final sn c;
    public final sn d;
    public final m53 e;
    public final FrameLayout f;
    public final f53 h;
    public final q53 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public n53(Context context, mjb mjbVar) {
        super(context);
        this.s = 0.0f;
        final byte b = 2;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.H = new r53();
        this.a = mjbVar;
        m53 m53Var = new m53(this, context);
        this.e = m53Var;
        h63 h63Var = h63.h;
        this.c = new sn(m53Var, 0L, 320L, h63Var);
        this.d = new sn(m53Var, 0L, 320L, h63Var);
        final byte b2 = 1;
        f53 f53Var = new f53(this, context, b2);
        this.h = f53Var;
        f53Var.setListener(new yu9((Object) this, (byte) 27));
        addView(f53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, nqh.e(-1, -1, yv7.D1));
        q53 q53Var = new q53(context);
        this.n = q53Var;
        q53Var.setListener(new g53(this, b2));
        frameLayout.addView(q53Var, nqh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, nqh.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        du2.t(textView, 1, 14.0f);
        final byte b3 = 0;
        textView.setBackground(aje.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(ki6.M0(2131752532, null));
        textView.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView, nqh.e(-2, -1, yv7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: l53
            public final /* synthetic */ n53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                n53 n53Var = this.b;
                switch (b4) {
                    case 0:
                        ((jjb) n53Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        n53Var.h.l(true);
                        q53 q53Var2 = n53Var.n;
                        q53Var2.setRotated(false);
                        q53Var2.setMirrored(false);
                        q53Var2.b(0.0f);
                        break;
                    default:
                        ei8 ei8Var = n53Var.b;
                        if (ei8Var != null) {
                            ei8Var.M0 = new nu6();
                            n53Var.h.a(n53Var.b.M0);
                            ei8 ei8Var2 = n53Var.b;
                            ei8Var2.M0.z = ei8Var2.getOrientation();
                            n53Var.b.k();
                            n53Var.b.requestLayout();
                            n53Var.b.E0.requestLayout();
                            n53Var.b.E0.invalidate();
                            n53Var.b.E0.post(new va2(n53Var, (byte) 25));
                        }
                        ((jjb) n53Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setBackground(aje.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(ki6.M0(2131751619, null));
        textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView2, nqh.e(-2, -1, yv7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: l53
            public final /* synthetic */ n53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                n53 n53Var = this.b;
                switch (b4) {
                    case 0:
                        ((jjb) n53Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        n53Var.h.l(true);
                        q53 q53Var2 = n53Var.n;
                        q53Var2.setRotated(false);
                        q53Var2.setMirrored(false);
                        q53Var2.b(0.0f);
                        break;
                    default:
                        ei8 ei8Var = n53Var.b;
                        if (ei8Var != null) {
                            ei8Var.M0 = new nu6();
                            n53Var.h.a(n53Var.b.M0);
                            ei8 ei8Var2 = n53Var.b;
                            ei8Var2.M0.z = ei8Var2.getOrientation();
                            n53Var.b.k();
                            n53Var.b.requestLayout();
                            n53Var.b.E0.requestLayout();
                            n53Var.b.E0.invalidate();
                            n53Var.b.E0.post(new va2(n53Var, (byte) 25));
                        }
                        ((jjb) n53Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(nm.o());
        textView3.setBackground(aje.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(ki6.M0(2131744138, null));
        textView3.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView3, nqh.e(-2, -1, yv7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: l53
            public final /* synthetic */ n53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                n53 n53Var = this.b;
                switch (b4) {
                    case 0:
                        ((jjb) n53Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        n53Var.h.l(true);
                        q53 q53Var2 = n53Var.n;
                        q53Var2.setRotated(false);
                        q53Var2.setMirrored(false);
                        q53Var2.b(0.0f);
                        break;
                    default:
                        ei8 ei8Var = n53Var.b;
                        if (ei8Var != null) {
                            ei8Var.M0 = new nu6();
                            n53Var.h.a(n53Var.b.M0);
                            ei8 ei8Var2 = n53Var.b;
                            ei8Var2.M0.z = ei8Var2.getOrientation();
                            n53Var.b.k();
                            n53Var.b.requestLayout();
                            n53Var.b.E0.requestLayout();
                            n53Var.b.E0.invalidate();
                            n53Var.b.E0.post(new va2(n53Var, (byte) 25));
                        }
                        ((jjb) n53Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        new LinearLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        ei8 ei8Var = this.b;
        if (ei8Var == null) {
            return 1;
        }
        return (ei8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentWidth() : this.b.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        ei8 ei8Var = this.b;
        if (ei8Var == null) {
            return 1;
        }
        return (ei8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentHeight() : this.b.getContentWidth();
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
        f53 f53Var = this.h;
        f53Var.setTopPadding(M);
        f53Var.setBottomPadding(nm.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(ei8 ei8Var) {
        if (ei8Var == null) {
            return;
        }
        this.b = ei8Var;
        setVisibility(0);
        this.I = false;
        f53 f53Var = this.h;
        f53Var.N = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        ei8Var.getLocationOnScreen(this.y);
        nu6 nu6Var = ei8Var.M0;
        if (nu6Var == null) {
            nu6Var = null;
        }
        f53Var.p(ei8Var.getOrientation(), this.H, nu6Var);
        float rotation = f53Var.getRotation();
        q53 q53Var = this.n;
        q53Var.setRotation(rotation);
        sn snVar = this.c;
        if (nu6Var != null) {
            q53Var.b(nu6Var.d);
            q53Var.setRotated(nu6Var.k != 0);
            q53Var.setMirrored(nu6Var.l);
            snVar.g(nu6Var.l, false);
        } else {
            q53Var.b(0.0f);
            q53Var.setRotated(false);
            q53Var.setMirrored(false);
            snVar.getClass();
            snVar.f(false, 0.0f);
        }
        f53Var.r(false);
        m53 m53Var = this.e;
        m53Var.setVisibility(0);
        m53Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        f53 f53Var = this.h;
        CropAreaView cropAreaView = f53Var.a;
        CropAreaView cropAreaView2 = f53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
