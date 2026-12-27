// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class d83 extends FrameLayout {
    public boolean H;
    public final cub a;
    public final go b;
    public final go c;
    public final c83 d;
    public final FrameLayout e;
    public final a83 f;
    public final l83 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final m83 x;
    public vqb y;

    public d83(Context context, cub cubVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new m83();
        this.a = cubVar;
        c83 c83Var = new c83(this, context);
        this.d = c83Var;
        c93 c93Var = c93.h;
        this.b = new go(c83Var, 0L, 320L, c93Var);
        this.c = new go(this, 0L, 360L, c93Var);
        final byte b2 = 0;
        a83 a83Var = new a83(this, context, b2);
        this.f = a83Var;
        a83Var.setListener(new h3a((Object) this, (byte) 26));
        addView(a83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        l83 l83Var = new l83(context);
        this.h = l83Var;
        l83Var.setListener(new b83(this, b2));
        frameLayout.addView(l83Var, hyg.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, hyg.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        rw2.t(textView, 1, 14.0f);
        textView.setBackground(fqd.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(oo6.M0(2131752532, null));
        textView.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView, hyg.e(-2, -1, q28.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: z73
            public final /* synthetic */ d83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                d83 d83Var = this.b;
                switch (b4) {
                    case 0:
                        ((ytb) d83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        d83Var.f.l(true);
                        l83 l83Var2 = d83Var.h;
                        l83Var2.setRotated(false);
                        l83Var2.setMirrored(false);
                        l83Var2.b(0.0f);
                        d83Var.d.invalidate();
                        break;
                    default:
                        vqb vqbVar = d83Var.y;
                        if (vqbVar != null) {
                            vqbVar.m0 = new x07();
                            d83Var.f.a(d83Var.y.m0);
                            vqb vqbVar2 = d83Var.y;
                            vqbVar2.m0.z = vqbVar2.Q;
                        }
                        ((ytb) d83Var).I.l0(-1, false, true);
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
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: z73
            public final /* synthetic */ d83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                d83 d83Var = this.b;
                switch (b4) {
                    case 0:
                        ((ytb) d83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        d83Var.f.l(true);
                        l83 l83Var2 = d83Var.h;
                        l83Var2.setRotated(false);
                        l83Var2.setMirrored(false);
                        l83Var2.b(0.0f);
                        d83Var.d.invalidate();
                        break;
                    default:
                        vqb vqbVar = d83Var.y;
                        if (vqbVar != null) {
                            vqbVar.m0 = new x07();
                            d83Var.f.a(d83Var.y.m0);
                            vqb vqbVar2 = d83Var.y;
                            vqbVar2.m0.z = vqbVar2.Q;
                        }
                        ((ytb) d83Var).I.l0(-1, false, true);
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
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: z73
            public final /* synthetic */ d83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                d83 d83Var = this.b;
                switch (b4) {
                    case 0:
                        ((ytb) d83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        d83Var.f.l(true);
                        l83 l83Var2 = d83Var.h;
                        l83Var2.setRotated(false);
                        l83Var2.setMirrored(false);
                        l83Var2.b(0.0f);
                        d83Var.d.invalidate();
                        break;
                    default:
                        vqb vqbVar = d83Var.y;
                        if (vqbVar != null) {
                            vqbVar.m0 = new x07();
                            d83Var.f.a(d83Var.y.m0);
                            vqb vqbVar2 = d83Var.y;
                            vqbVar2.m0.z = vqbVar2.Q;
                        }
                        ((ytb) d83Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        vqb vqbVar = this.y;
        if (vqbVar == null) {
            return 1;
        }
        int i = vqbVar.Q;
        cub cubVar = this.a;
        return (i == 90 || i == 270) ? cubVar.getContentWidth() : cubVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        vqb vqbVar = this.y;
        if (vqbVar == null) {
            return 1;
        }
        int i = vqbVar.Q;
        cub cubVar = this.a;
        return (i == 90 || i == 270) ? cubVar.getContentHeight() : cubVar.getContentWidth();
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
        this.f.setBottomPadding(an.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        c83 c83Var = this.d;
        c83Var.setAlpha(f);
        c83Var.invalidate();
        a83 a83Var = this.f;
        CropAreaView cropAreaView = a83Var.a;
        CropAreaView cropAreaView2 = a83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(vqb vqbVar) {
        if (vqbVar == null) {
            return;
        }
        this.y = vqbVar;
        this.H = false;
        a83 a83Var = this.f;
        a83Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        cub cubVar = this.a;
        cubVar.getLocationOnScreen(iArr);
        x07 x07Var = vqbVar.m0;
        if (x07Var == null) {
            x07Var = null;
        }
        a83Var.p(vqbVar.Q, this.x, x07Var);
        float rotation = a83Var.getRotation();
        l83 l83Var = this.h;
        l83Var.setRotation(rotation);
        go goVar = this.b;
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
        this.c.f(true, r5.i);
        c83 c83Var = this.d;
        c83Var.setVisibility(0);
        c83Var.invalidate();
        cubVar.setCropEditorDrawing(this);
    }
}
