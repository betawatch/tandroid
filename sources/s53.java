// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public abstract class s53 extends FrameLayout {
    public boolean E;
    public final qjb a;
    public final fn b;
    public final fn c;
    public final r53 d;
    public final FrameLayout e;
    public final p53 f;
    public final a63 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final b63 x;
    public kgb y;

    public s53(Context context, qjb qjbVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new b63();
        this.a = qjbVar;
        r53 r53Var = new r53(this, context);
        this.d = r53Var;
        r63 r63Var = r63.h;
        this.b = new fn(r53Var, 0L, 320L, r63Var);
        this.c = new fn(this, 0L, 360L, r63Var);
        final byte b2 = 0;
        p53 p53Var = new p53(this, context, b2);
        this.f = p53Var;
        p53Var.setListener(new a55(this));
        addView(p53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, b1f.e(-1, -1, ru7.D1));
        a63 a63Var = new a63(context);
        this.h = a63Var;
        a63Var.setListener(new q53(this, b2));
        frameLayout.addView(a63Var, b1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, b1f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        ku2.s(textView, 1, 14.0f);
        textView.setBackground(jwb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(jh6.M0(2131752564, null));
        textView.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        frameLayout2.addView(textView, b1f.e(-2, -1, ru7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: o53
            public final /* synthetic */ s53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                s53 s53Var = this.b;
                switch (b4) {
                    case 0:
                        ((mjb) s53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        s53Var.f.l(true);
                        a63 a63Var2 = s53Var.h;
                        a63Var2.setRotated(false);
                        a63Var2.setMirrored(false);
                        a63Var2.b(0.0f);
                        s53Var.d.invalidate();
                        break;
                    default:
                        kgb kgbVar = s53Var.y;
                        if (kgbVar != null) {
                            kgbVar.m0 = new nt6();
                            s53Var.f.a(s53Var.y.m0);
                            kgb kgbVar2 = s53Var.y;
                            kgbVar2.m0.z = kgbVar2.Q;
                        }
                        ((mjb) s53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setBackground(jwb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(jh6.M0(2131751655, null));
        textView2.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        frameLayout2.addView(textView2, b1f.e(-2, -1, ru7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: o53
            public final /* synthetic */ s53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                s53 s53Var = this.b;
                switch (b4) {
                    case 0:
                        ((mjb) s53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        s53Var.f.l(true);
                        a63 a63Var2 = s53Var.h;
                        a63Var2.setRotated(false);
                        a63Var2.setMirrored(false);
                        a63Var2.b(0.0f);
                        s53Var.d.invalidate();
                        break;
                    default:
                        kgb kgbVar = s53Var.y;
                        if (kgbVar != null) {
                            kgbVar.m0 = new nt6();
                            s53Var.f.a(s53Var.y.m0);
                            kgb kgbVar2 = s53Var.y;
                            kgbVar2.m0.z = kgbVar2.Q;
                        }
                        ((mjb) s53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(am.o());
        textView3.setBackground(jwb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(jh6.M0(2131744261, null));
        textView3.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        frameLayout2.addView(textView3, b1f.e(-2, -1, ru7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: o53
            public final /* synthetic */ s53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                s53 s53Var = this.b;
                switch (b4) {
                    case 0:
                        ((mjb) s53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        s53Var.f.l(true);
                        a63 a63Var2 = s53Var.h;
                        a63Var2.setRotated(false);
                        a63Var2.setMirrored(false);
                        a63Var2.b(0.0f);
                        s53Var.d.invalidate();
                        break;
                    default:
                        kgb kgbVar = s53Var.y;
                        if (kgbVar != null) {
                            kgbVar.m0 = new nt6();
                            s53Var.f.a(s53Var.y.m0);
                            kgb kgbVar2 = s53Var.y;
                            kgbVar2.m0.z = kgbVar2.Q;
                        }
                        ((mjb) s53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        kgb kgbVar = this.y;
        if (kgbVar == null) {
            return 1;
        }
        int i = kgbVar.Q;
        qjb qjbVar = this.a;
        return (i == 90 || i == 270) ? qjbVar.getContentWidth() : qjbVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        kgb kgbVar = this.y;
        if (kgbVar == null) {
            return 1;
        }
        int i = kgbVar.Q;
        qjb qjbVar = this.a;
        return (i == 90 || i == 270) ? qjbVar.getContentHeight() : qjbVar.getContentWidth();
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
        this.f.setBottomPadding(am.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        r53 r53Var = this.d;
        r53Var.setAlpha(f);
        r53Var.invalidate();
        p53 p53Var = this.f;
        CropAreaView cropAreaView = p53Var.a;
        CropAreaView cropAreaView2 = p53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(kgb kgbVar) {
        if (kgbVar == null) {
            return;
        }
        this.y = kgbVar;
        this.E = false;
        p53 p53Var = this.f;
        p53Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        qjb qjbVar = this.a;
        qjbVar.getLocationOnScreen(iArr);
        nt6 nt6Var = kgbVar.m0;
        if (nt6Var == null) {
            nt6Var = null;
        }
        p53Var.p(kgbVar.Q, this.x, nt6Var);
        float rotation = p53Var.getRotation();
        a63 a63Var = this.h;
        a63Var.setRotation(rotation);
        fn fnVar = this.b;
        if (nt6Var != null) {
            a63Var.b(nt6Var.d);
            a63Var.setRotated(nt6Var.k != 0);
            a63Var.setMirrored(nt6Var.l);
            fnVar.f(nt6Var.l, false);
        } else {
            a63Var.b(0.0f);
            a63Var.setRotated(false);
            a63Var.setMirrored(false);
            fnVar.getClass();
            fnVar.e(false, 0.0f);
        }
        p53Var.r(false);
        this.c.e(true, r5.i);
        r53 r53Var = this.d;
        r53Var.setVisibility(0);
        r53Var.invalidate();
        qjbVar.setCropEditorDrawing(this);
    }
}
