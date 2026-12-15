// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public abstract class g63 extends FrameLayout {
    public boolean E;
    public final jlb a;
    public final gn b;
    public final gn c;
    public final f63 d;
    public final FrameLayout e;
    public final d63 f;
    public final o63 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final p63 x;
    public dib y;

    public g63(Context context, jlb jlbVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new p63();
        this.a = jlbVar;
        f63 f63Var = new f63(this, context);
        this.d = f63Var;
        f73 f73Var = f73.h;
        this.b = new gn(f63Var, 0L, 320L, f73Var);
        this.c = new gn(this, 0L, 360L, f73Var);
        final byte b2 = 0;
        d63 d63Var = new d63(this, context, b2);
        this.f = d63Var;
        d63Var.setListener(new xi9(this));
        addView(d63Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, h3f.e(-1, -1, rv7.D1));
        o63 o63Var = new o63(context);
        this.h = o63Var;
        o63Var.setListener(new e63(this, b2));
        frameLayout.addView(o63Var, h3f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, h3f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        zu2.r(textView, 1, 14.0f);
        textView.setBackground(cyb.c0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(hi6.M0(2131752564, null));
        textView.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView, h3f.e(-2, -1, rv7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: c63
            public final /* synthetic */ g63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                g63 g63Var = this.b;
                switch (b4) {
                    case 0:
                        ((flb) g63Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        g63Var.f.l(true);
                        o63 o63Var2 = g63Var.h;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        g63Var.d.invalidate();
                        break;
                    default:
                        dib dibVar = g63Var.y;
                        if (dibVar != null) {
                            dibVar.m0 = new ku6();
                            g63Var.f.a(g63Var.y.m0);
                            dib dibVar2 = g63Var.y;
                            dibVar2.m0.z = dibVar2.Q;
                        }
                        ((flb) g63Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setBackground(cyb.c0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(hi6.M0(2131751655, null));
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView2, h3f.e(-2, -1, rv7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: c63
            public final /* synthetic */ g63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                g63 g63Var = this.b;
                switch (b4) {
                    case 0:
                        ((flb) g63Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        g63Var.f.l(true);
                        o63 o63Var2 = g63Var.h;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        g63Var.d.invalidate();
                        break;
                    default:
                        dib dibVar = g63Var.y;
                        if (dibVar != null) {
                            dibVar.m0 = new ku6();
                            g63Var.f.a(g63Var.y.m0);
                            dib dibVar2 = g63Var.y;
                            dibVar2.m0.z = dibVar2.Q;
                        }
                        ((flb) g63Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setBackground(cyb.c0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(hi6.M0(2131744245, null));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView3, h3f.e(-2, -1, rv7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: c63
            public final /* synthetic */ g63 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                g63 g63Var = this.b;
                switch (b4) {
                    case 0:
                        ((flb) g63Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        g63Var.f.l(true);
                        o63 o63Var2 = g63Var.h;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        g63Var.d.invalidate();
                        break;
                    default:
                        dib dibVar = g63Var.y;
                        if (dibVar != null) {
                            dibVar.m0 = new ku6();
                            g63Var.f.a(g63Var.y.m0);
                            dib dibVar2 = g63Var.y;
                            dibVar2.m0.z = dibVar2.Q;
                        }
                        ((flb) g63Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        dib dibVar = this.y;
        if (dibVar == null) {
            return 1;
        }
        int i = dibVar.Q;
        jlb jlbVar = this.a;
        return (i == 90 || i == 270) ? jlbVar.getContentWidth() : jlbVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        dib dibVar = this.y;
        if (dibVar == null) {
            return 1;
        }
        int i = dibVar.Q;
        jlb jlbVar = this.a;
        return (i == 90 || i == 270) ? jlbVar.getContentHeight() : jlbVar.getContentWidth();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.r;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.setBottomPadding(bm.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        f63 f63Var = this.d;
        f63Var.setAlpha(f);
        f63Var.invalidate();
        d63 d63Var = this.f;
        CropAreaView cropAreaView = d63Var.a;
        CropAreaView cropAreaView2 = d63Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(dib dibVar) {
        if (dibVar == null) {
            return;
        }
        this.y = dibVar;
        this.E = false;
        d63 d63Var = this.f;
        d63Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        jlb jlbVar = this.a;
        jlbVar.getLocationOnScreen(iArr);
        ku6 ku6Var = dibVar.m0;
        if (ku6Var == null) {
            ku6Var = null;
        }
        d63Var.p(dibVar.Q, this.x, ku6Var);
        float rotation = d63Var.getRotation();
        o63 o63Var = this.h;
        o63Var.setRotation(rotation);
        gn gnVar = this.b;
        if (ku6Var != null) {
            o63Var.b(ku6Var.d);
            o63Var.setRotated(ku6Var.k != 0);
            o63Var.setMirrored(ku6Var.l);
            gnVar.f(ku6Var.l, false);
        } else {
            o63Var.b(0.0f);
            o63Var.setRotated(false);
            o63Var.setMirrored(false);
            gnVar.getClass();
            gnVar.e(false, 0.0f);
        }
        d63Var.r(false);
        this.c.e(true, r5.i);
        f63 f63Var = this.d;
        f63Var.setVisibility(0);
        f63Var.invalidate();
        jlbVar.setCropEditorDrawing(this);
    }
}
