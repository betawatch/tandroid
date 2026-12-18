// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class o73 extends FrameLayout {
    public final s73 H;
    public boolean I;
    public final gtb a;
    public ep8 b;
    public final hn c;
    public final hn d;
    public final n73 e;
    public final FrameLayout f;
    public final g73 h;
    public final r73 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public o73(Context context, gtb gtbVar) {
        super(context);
        this.s = 0.0f;
        final byte b = 2;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.H = new s73();
        this.a = gtbVar;
        n73 n73Var = new n73(this, context);
        this.e = n73Var;
        i83 i83Var = i83.h;
        this.c = new hn(n73Var, 0L, 320L, i83Var);
        this.d = new hn(n73Var, 0L, 320L, i83Var);
        final byte b2 = 1;
        g73 g73Var = new g73(this, context, b2);
        this.h = g73Var;
        g73Var.setListener(new y2a((Object) this, (byte) 27));
        addView(g73Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, zdf.e(-1, -1, v18.D1));
        r73 r73Var = new r73(context);
        this.n = r73Var;
        r73Var.setListener(new h73(this, b2));
        frameLayout.addView(r73Var, zdf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, zdf.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        xv2.t(textView, 1, 14.0f);
        final byte b3 = 0;
        textView.setBackground(j6c.c0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(on6.M0(2131752564, null));
        textView.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        frameLayout2.addView(textView, zdf.e(-2, -1, v18.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: m73
            public final /* synthetic */ o73 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                o73 o73Var = this.b;
                switch (b4) {
                    case 0:
                        ((dtb) o73Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        o73Var.h.l(true);
                        r73 r73Var2 = o73Var.n;
                        r73Var2.setRotated(false);
                        r73Var2.setMirrored(false);
                        r73Var2.b(0.0f);
                        break;
                    default:
                        ep8 ep8Var = o73Var.b;
                        if (ep8Var != null) {
                            ep8Var.M0 = new h07();
                            o73Var.h.a(o73Var.b.M0);
                            ep8 ep8Var2 = o73Var.b;
                            ep8Var2.M0.z = ep8Var2.getOrientation();
                            o73Var.b.k();
                            o73Var.b.requestLayout();
                            o73Var.b.E0.requestLayout();
                            o73Var.b.E0.invalidate();
                            o73Var.b.E0.post(new og2(o73Var, (byte) 22));
                        }
                        ((dtb) o73Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setBackground(j6c.c0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(on6.M0(2131751655, null));
        textView2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        frameLayout2.addView(textView2, zdf.e(-2, -1, v18.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: m73
            public final /* synthetic */ o73 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                o73 o73Var = this.b;
                switch (b4) {
                    case 0:
                        ((dtb) o73Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        o73Var.h.l(true);
                        r73 r73Var2 = o73Var.n;
                        r73Var2.setRotated(false);
                        r73Var2.setMirrored(false);
                        r73Var2.b(0.0f);
                        break;
                    default:
                        ep8 ep8Var = o73Var.b;
                        if (ep8Var != null) {
                            ep8Var.M0 = new h07();
                            o73Var.h.a(o73Var.b.M0);
                            ep8 ep8Var2 = o73Var.b;
                            ep8Var2.M0.z = ep8Var2.getOrientation();
                            o73Var.b.k();
                            o73Var.b.requestLayout();
                            o73Var.b.E0.requestLayout();
                            o73Var.b.E0.invalidate();
                            o73Var.b.E0.post(new og2(o73Var, (byte) 22));
                        }
                        ((dtb) o73Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cm.o());
        textView3.setBackground(j6c.c0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(on6.M0(2131744209, null));
        textView3.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        frameLayout2.addView(textView3, zdf.e(-2, -1, v18.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: m73
            public final /* synthetic */ o73 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                o73 o73Var = this.b;
                switch (b4) {
                    case 0:
                        ((dtb) o73Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        o73Var.h.l(true);
                        r73 r73Var2 = o73Var.n;
                        r73Var2.setRotated(false);
                        r73Var2.setMirrored(false);
                        r73Var2.b(0.0f);
                        break;
                    default:
                        ep8 ep8Var = o73Var.b;
                        if (ep8Var != null) {
                            ep8Var.M0 = new h07();
                            o73Var.h.a(o73Var.b.M0);
                            ep8 ep8Var2 = o73Var.b;
                            ep8Var2.M0.z = ep8Var2.getOrientation();
                            o73Var.b.k();
                            o73Var.b.requestLayout();
                            o73Var.b.E0.requestLayout();
                            o73Var.b.E0.invalidate();
                            o73Var.b.E0.post(new og2(o73Var, (byte) 22));
                        }
                        ((dtb) o73Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        new LinearLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        ep8 ep8Var = this.b;
        if (ep8Var == null) {
            return 1;
        }
        return (ep8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentWidth() : this.b.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        ep8 ep8Var = this.b;
        if (ep8Var == null) {
            return 1;
        }
        return (ep8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentHeight() : this.b.getContentWidth();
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
        float M = cm.M(52.0f);
        g73 g73Var = this.h;
        g73Var.setTopPadding(M);
        g73Var.setBottomPadding(cm.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(ep8 ep8Var) {
        if (ep8Var == null) {
            return;
        }
        this.b = ep8Var;
        setVisibility(0);
        this.I = false;
        g73 g73Var = this.h;
        g73Var.N = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        ep8Var.getLocationOnScreen(this.y);
        h07 h07Var = ep8Var.M0;
        if (h07Var == null) {
            h07Var = null;
        }
        g73Var.p(ep8Var.getOrientation(), this.H, h07Var);
        float rotation = g73Var.getRotation();
        r73 r73Var = this.n;
        r73Var.setRotation(rotation);
        hn hnVar = this.c;
        if (h07Var != null) {
            r73Var.b(h07Var.d);
            r73Var.setRotated(h07Var.k != 0);
            r73Var.setMirrored(h07Var.l);
            hnVar.f(h07Var.l, false);
        } else {
            r73Var.b(0.0f);
            r73Var.setRotated(false);
            r73Var.setMirrored(false);
            hnVar.getClass();
            hnVar.e(false, 0.0f);
        }
        g73Var.r(false);
        n73 n73Var = this.e;
        n73Var.setVisibility(0);
        n73Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        g73 g73Var = this.h;
        CropAreaView cropAreaView = g73Var.a;
        CropAreaView cropAreaView2 = g73Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
