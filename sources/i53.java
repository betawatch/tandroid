// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class i53 extends FrameLayout {
    public boolean H;
    public final mjb a;
    public final sn b;
    public final sn c;
    public final h53 d;
    public final FrameLayout e;
    public final f53 f;
    public final q53 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final r53 x;
    public kgb y;

    public i53(Context context, mjb mjbVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new r53();
        this.a = mjbVar;
        h53 h53Var = new h53(this, context);
        this.d = h53Var;
        h63 h63Var = h63.h;
        this.b = new sn(h53Var, 0L, 320L, h63Var);
        this.c = new sn(this, 0L, 360L, h63Var);
        final byte b2 = 0;
        f53 f53Var = new f53(this, context, b2);
        this.f = f53Var;
        f53Var.setListener(new u6g(this));
        addView(f53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, nqh.e(-1, -1, yv7.D1));
        q53 q53Var = new q53(context);
        this.h = q53Var;
        q53Var.setListener(new g53(this, b2));
        frameLayout.addView(q53Var, nqh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, nqh.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        du2.t(textView, 1, 14.0f);
        textView.setBackground(aje.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(ki6.M0(2131752532, null));
        textView.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView, nqh.e(-2, -1, yv7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: e53
            public final /* synthetic */ i53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                i53 i53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ijb) i53Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        i53Var.f.l(true);
                        q53 q53Var2 = i53Var.h;
                        q53Var2.setRotated(false);
                        q53Var2.setMirrored(false);
                        q53Var2.b(0.0f);
                        i53Var.d.invalidate();
                        break;
                    default:
                        kgb kgbVar = i53Var.y;
                        if (kgbVar != null) {
                            kgbVar.m0 = new nu6();
                            i53Var.f.a(i53Var.y.m0);
                            kgb kgbVar2 = i53Var.y;
                            kgbVar2.m0.z = kgbVar2.Q;
                        }
                        ((ijb) i53Var).I.l0(-1, false, true);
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
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: e53
            public final /* synthetic */ i53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                i53 i53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ijb) i53Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        i53Var.f.l(true);
                        q53 q53Var2 = i53Var.h;
                        q53Var2.setRotated(false);
                        q53Var2.setMirrored(false);
                        q53Var2.b(0.0f);
                        i53Var.d.invalidate();
                        break;
                    default:
                        kgb kgbVar = i53Var.y;
                        if (kgbVar != null) {
                            kgbVar.m0 = new nu6();
                            i53Var.f.a(i53Var.y.m0);
                            kgb kgbVar2 = i53Var.y;
                            kgbVar2.m0.z = kgbVar2.Q;
                        }
                        ((ijb) i53Var).I.l0(-1, false, true);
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
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: e53
            public final /* synthetic */ i53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                i53 i53Var = this.b;
                switch (b4) {
                    case 0:
                        ((ijb) i53Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        i53Var.f.l(true);
                        q53 q53Var2 = i53Var.h;
                        q53Var2.setRotated(false);
                        q53Var2.setMirrored(false);
                        q53Var2.b(0.0f);
                        i53Var.d.invalidate();
                        break;
                    default:
                        kgb kgbVar = i53Var.y;
                        if (kgbVar != null) {
                            kgbVar.m0 = new nu6();
                            i53Var.f.a(i53Var.y.m0);
                            kgb kgbVar2 = i53Var.y;
                            kgbVar2.m0.z = kgbVar2.Q;
                        }
                        ((ijb) i53Var).I.l0(-1, false, true);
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
        mjb mjbVar = this.a;
        return (i == 90 || i == 270) ? mjbVar.getContentWidth() : mjbVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        kgb kgbVar = this.y;
        if (kgbVar == null) {
            return 1;
        }
        int i = kgbVar.Q;
        mjb mjbVar = this.a;
        return (i == 90 || i == 270) ? mjbVar.getContentHeight() : mjbVar.getContentWidth();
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
        this.f.setBottomPadding(nm.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        h53 h53Var = this.d;
        h53Var.setAlpha(f);
        h53Var.invalidate();
        f53 f53Var = this.f;
        CropAreaView cropAreaView = f53Var.a;
        CropAreaView cropAreaView2 = f53Var.a;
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
        this.H = false;
        f53 f53Var = this.f;
        f53Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        mjb mjbVar = this.a;
        mjbVar.getLocationOnScreen(iArr);
        nu6 nu6Var = kgbVar.m0;
        if (nu6Var == null) {
            nu6Var = null;
        }
        f53Var.p(kgbVar.Q, this.x, nu6Var);
        float rotation = f53Var.getRotation();
        q53 q53Var = this.h;
        q53Var.setRotation(rotation);
        sn snVar = this.b;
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
        this.c.f(true, r5.i);
        h53 h53Var = this.d;
        h53Var.setVisibility(0);
        h53Var.invalidate();
        mjbVar.setCropEditorDrawing(this);
    }
}
