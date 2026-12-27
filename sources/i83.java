// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class i83 extends FrameLayout {
    public final m83 H;
    public boolean I;
    public final cub a;
    public np8 b;
    public final go c;
    public final go d;
    public final h83 e;
    public final FrameLayout f;
    public final a83 h;
    public final l83 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public i83(Context context, cub cubVar) {
        super(context);
        this.s = 0.0f;
        final byte b = 2;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.H = new m83();
        this.a = cubVar;
        h83 h83Var = new h83(this, context);
        this.e = h83Var;
        c93 c93Var = c93.h;
        this.c = new go(h83Var, 0L, 320L, c93Var);
        this.d = new go(h83Var, 0L, 320L, c93Var);
        final byte b2 = 1;
        a83 a83Var = new a83(this, context, b2);
        this.h = a83Var;
        a83Var.setListener(new jb5(this));
        addView(a83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        l83 l83Var = new l83(context);
        this.n = l83Var;
        l83Var.setListener(new b83(this, b2));
        frameLayout.addView(l83Var, hyg.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, hyg.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        rw2.t(textView, 1, 14.0f);
        final byte b3 = 0;
        textView.setBackground(fqd.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(oo6.M0(2131752532, null));
        textView.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView, hyg.e(-2, -1, q28.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: g83
            public final /* synthetic */ i83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                i83 i83Var = this.b;
                switch (b4) {
                    case 0:
                        ((ztb) i83Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        i83Var.h.l(true);
                        l83 l83Var2 = i83Var.n;
                        l83Var2.setRotated(false);
                        l83Var2.setMirrored(false);
                        l83Var2.b(0.0f);
                        break;
                    default:
                        np8 np8Var = i83Var.b;
                        if (np8Var != null) {
                            np8Var.M0 = new x07();
                            i83Var.h.a(i83Var.b.M0);
                            np8 np8Var2 = i83Var.b;
                            np8Var2.M0.z = np8Var2.getOrientation();
                            i83Var.b.k();
                            i83Var.b.requestLayout();
                            i83Var.b.E0.requestLayout();
                            i83Var.b.E0.invalidate();
                            i83Var.b.E0.post(new wc2(i83Var, (byte) 25));
                        }
                        ((ztb) i83Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setBackground(fqd.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(oo6.M0(2131751619, null));
        textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView2, hyg.e(-2, -1, q28.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: g83
            public final /* synthetic */ i83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                i83 i83Var = this.b;
                switch (b4) {
                    case 0:
                        ((ztb) i83Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        i83Var.h.l(true);
                        l83 l83Var2 = i83Var.n;
                        l83Var2.setRotated(false);
                        l83Var2.setMirrored(false);
                        l83Var2.b(0.0f);
                        break;
                    default:
                        np8 np8Var = i83Var.b;
                        if (np8Var != null) {
                            np8Var.M0 = new x07();
                            i83Var.h.a(i83Var.b.M0);
                            np8 np8Var2 = i83Var.b;
                            np8Var2.M0.z = np8Var2.getOrientation();
                            i83Var.b.k();
                            i83Var.b.requestLayout();
                            i83Var.b.E0.requestLayout();
                            i83Var.b.E0.invalidate();
                            i83Var.b.E0.post(new wc2(i83Var, (byte) 25));
                        }
                        ((ztb) i83Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.o());
        textView3.setBackground(fqd.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(oo6.M0(2131744138, null));
        textView3.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView3, hyg.e(-2, -1, q28.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: g83
            public final /* synthetic */ i83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                i83 i83Var = this.b;
                switch (b4) {
                    case 0:
                        ((ztb) i83Var).J.l0(-1, false, true);
                        break;
                    case 1:
                        i83Var.h.l(true);
                        l83 l83Var2 = i83Var.n;
                        l83Var2.setRotated(false);
                        l83Var2.setMirrored(false);
                        l83Var2.b(0.0f);
                        break;
                    default:
                        np8 np8Var = i83Var.b;
                        if (np8Var != null) {
                            np8Var.M0 = new x07();
                            i83Var.h.a(i83Var.b.M0);
                            np8 np8Var2 = i83Var.b;
                            np8Var2.M0.z = np8Var2.getOrientation();
                            i83Var.b.k();
                            i83Var.b.requestLayout();
                            i83Var.b.E0.requestLayout();
                            i83Var.b.E0.invalidate();
                            i83Var.b.E0.post(new wc2(i83Var, (byte) 25));
                        }
                        ((ztb) i83Var).J.l0(-1, false, true);
                        break;
                }
            }
        });
        new LinearLayout(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        np8 np8Var = this.b;
        if (np8Var == null) {
            return 1;
        }
        return (np8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentWidth() : this.b.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        np8 np8Var = this.b;
        if (np8Var == null) {
            return 1;
        }
        return (np8Var.getOrientation() == 90 || this.b.getOrientation() == 270) ? this.b.getContentHeight() : this.b.getContentWidth();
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
        float M = an.M(52.0f);
        a83 a83Var = this.h;
        a83Var.setTopPadding(M);
        a83Var.setBottomPadding(an.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(np8 np8Var) {
        if (np8Var == null) {
            return;
        }
        this.b = np8Var;
        setVisibility(0);
        this.I = false;
        a83 a83Var = this.h;
        a83Var.N = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        np8Var.getLocationOnScreen(this.y);
        x07 x07Var = np8Var.M0;
        if (x07Var == null) {
            x07Var = null;
        }
        a83Var.p(np8Var.getOrientation(), this.H, x07Var);
        float rotation = a83Var.getRotation();
        l83 l83Var = this.n;
        l83Var.setRotation(rotation);
        go goVar = this.c;
        if (x07Var != null) {
            l83Var.b(x07Var.d);
            l83Var.setRotated(x07Var.k != 0);
            l83Var.setMirrored(x07Var.l);
            goVar.g(x07Var.l, false);
        } else {
            l83Var.b(0.0f);
            l83Var.setRotated(false);
            l83Var.setMirrored(false);
            goVar.getClass();
            goVar.f(false, 0.0f);
        }
        a83Var.r(false);
        h83 h83Var = this.e;
        h83Var.setVisibility(0);
        h83Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        a83 a83Var = this.h;
        CropAreaView cropAreaView = a83Var.a;
        CropAreaView cropAreaView2 = a83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
