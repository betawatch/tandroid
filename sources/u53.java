// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public abstract class u53 extends FrameLayout {
    public boolean E;
    public final vjb a;
    public final gn b;
    public final gn c;
    public final t53 d;
    public final FrameLayout e;
    public final r53 f;
    public final c63 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final d63 x;
    public pgb y;

    public u53(Context context, vjb vjbVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new d63();
        this.a = vjbVar;
        t53 t53Var = new t53(this, context);
        this.d = t53Var;
        t63 t63Var = t63.h;
        this.b = new gn(t53Var, 0L, 320L, t63Var);
        this.c = new gn(this, 0L, 360L, t63Var);
        final byte b2 = 0;
        r53 r53Var = new r53(this, context, b2);
        this.f = r53Var;
        r53Var.setListener(new xu9((Object) this, (byte) 19));
        addView(r53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, k1f.e(-1, -1, dv7.D1));
        c63 c63Var = new c63(context);
        this.h = c63Var;
        c63Var.setListener(new s53(this, b2));
        frameLayout.addView(c63Var, k1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, k1f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        lu2.s(textView, 1, 14.0f);
        textView.setBackground(nwb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(kh6.M0(2131752563, null));
        textView.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView, k1f.e(-2, -1, dv7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: q53
            public final /* synthetic */ u53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                u53 u53Var = this.b;
                switch (b4) {
                    case 0:
                        ((rjb) u53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        u53Var.f.l(true);
                        c63 c63Var2 = u53Var.h;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        u53Var.d.invalidate();
                        break;
                    default:
                        pgb pgbVar = u53Var.y;
                        if (pgbVar != null) {
                            pgbVar.m0 = new zt6();
                            u53Var.f.a(u53Var.y.m0);
                            pgb pgbVar2 = u53Var.y;
                            pgbVar2.m0.z = pgbVar2.Q;
                        }
                        ((rjb) u53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setBackground(nwb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(kh6.M0(2131751654, null));
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView2, k1f.e(-2, -1, dv7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: q53
            public final /* synthetic */ u53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                u53 u53Var = this.b;
                switch (b4) {
                    case 0:
                        ((rjb) u53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        u53Var.f.l(true);
                        c63 c63Var2 = u53Var.h;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        u53Var.d.invalidate();
                        break;
                    default:
                        pgb pgbVar = u53Var.y;
                        if (pgbVar != null) {
                            pgbVar.m0 = new zt6();
                            u53Var.f.a(u53Var.y.m0);
                            pgb pgbVar2 = u53Var.y;
                            pgbVar2.m0.z = pgbVar2.Q;
                        }
                        ((rjb) u53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setBackground(nwb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(kh6.M0(2131744275, null));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView3, k1f.e(-2, -1, dv7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: q53
            public final /* synthetic */ u53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                u53 u53Var = this.b;
                switch (b4) {
                    case 0:
                        ((rjb) u53Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        u53Var.f.l(true);
                        c63 c63Var2 = u53Var.h;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        u53Var.d.invalidate();
                        break;
                    default:
                        pgb pgbVar = u53Var.y;
                        if (pgbVar != null) {
                            pgbVar.m0 = new zt6();
                            u53Var.f.a(u53Var.y.m0);
                            pgb pgbVar2 = u53Var.y;
                            pgbVar2.m0.z = pgbVar2.Q;
                        }
                        ((rjb) u53Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        pgb pgbVar = this.y;
        if (pgbVar == null) {
            return 1;
        }
        int i = pgbVar.Q;
        vjb vjbVar = this.a;
        return (i == 90 || i == 270) ? vjbVar.getContentWidth() : vjbVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        pgb pgbVar = this.y;
        if (pgbVar == null) {
            return 1;
        }
        int i = pgbVar.Q;
        vjb vjbVar = this.a;
        return (i == 90 || i == 270) ? vjbVar.getContentHeight() : vjbVar.getContentWidth();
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
        t53 t53Var = this.d;
        t53Var.setAlpha(f);
        t53Var.invalidate();
        r53 r53Var = this.f;
        CropAreaView cropAreaView = r53Var.a;
        CropAreaView cropAreaView2 = r53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(pgb pgbVar) {
        if (pgbVar == null) {
            return;
        }
        this.y = pgbVar;
        this.E = false;
        r53 r53Var = this.f;
        r53Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        vjb vjbVar = this.a;
        vjbVar.getLocationOnScreen(iArr);
        zt6 zt6Var = pgbVar.m0;
        if (zt6Var == null) {
            zt6Var = null;
        }
        r53Var.p(pgbVar.Q, this.x, zt6Var);
        float rotation = r53Var.getRotation();
        c63 c63Var = this.h;
        c63Var.setRotation(rotation);
        gn gnVar = this.b;
        if (zt6Var != null) {
            c63Var.b(zt6Var.d);
            c63Var.setRotated(zt6Var.k != 0);
            c63Var.setMirrored(zt6Var.l);
            gnVar.f(zt6Var.l, false);
        } else {
            c63Var.b(0.0f);
            c63Var.setRotated(false);
            c63Var.setMirrored(false);
            gnVar.getClass();
            gnVar.e(false, 0.0f);
        }
        r53Var.r(false);
        this.c.e(true, r5.i);
        t53 t53Var = this.d;
        t53Var.setVisibility(0);
        t53Var.invalidate();
        vjbVar.setCropEditorDrawing(this);
    }
}
