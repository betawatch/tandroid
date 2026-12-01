// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public abstract class r43 extends FrameLayout {
    public boolean E;
    public final kgb a;
    public final lm b;
    public final lm c;
    public final q43 d;
    public final FrameLayout e;
    public final o43 f;
    public final z43 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final a53 x;
    public ddb y;

    public r43(Context context, kgb kgbVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new a53();
        this.a = kgbVar;
        q43 q43Var = new q43(this, context);
        this.d = q43Var;
        q53 q53Var = q53.h;
        this.b = new lm(q43Var, 0L, 320L, q53Var);
        this.c = new lm(this, 0L, 360L, q53Var);
        final byte b2 = 0;
        o43 o43Var = new o43(this, context, b2);
        this.f = o43Var;
        o43Var.setListener(new l25(this));
        addView(o43Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, vxe.e(-1, -1, or7.D1));
        z43 z43Var = new z43(context);
        this.h = z43Var;
        z43Var.setListener(new p43(this, b2));
        frameLayout.addView(z43Var, vxe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, vxe.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        et2.s(textView, 1, 14.0f);
        textView.setBackground(etb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(ue6.M0(2131752562, null));
        textView.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView, vxe.e(-2, -1, or7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: n43
            public final /* synthetic */ r43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                r43 r43Var = this.b;
                switch (b4) {
                    case 0:
                        ((ggb) r43Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        r43Var.f.l(true);
                        z43 z43Var2 = r43Var.h;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        r43Var.d.invalidate();
                        break;
                    default:
                        ddb ddbVar = r43Var.y;
                        if (ddbVar != null) {
                            ddbVar.m0 = new jr6();
                            r43Var.f.a(r43Var.y.m0);
                            ddb ddbVar2 = r43Var.y;
                            ddbVar2.m0.z = ddbVar2.Q;
                        }
                        ((ggb) r43Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setBackground(etb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(ue6.M0(2131751653, null));
        textView2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView2, vxe.e(-2, -1, or7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: n43
            public final /* synthetic */ r43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                r43 r43Var = this.b;
                switch (b4) {
                    case 0:
                        ((ggb) r43Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        r43Var.f.l(true);
                        z43 z43Var2 = r43Var.h;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        r43Var.d.invalidate();
                        break;
                    default:
                        ddb ddbVar = r43Var.y;
                        if (ddbVar != null) {
                            ddbVar.m0 = new jr6();
                            r43Var.f.a(r43Var.y.m0);
                            ddb ddbVar2 = r43Var.y;
                            ddbVar2.m0.z = ddbVar2.Q;
                        }
                        ((ggb) r43Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setBackground(etb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(ue6.M0(2131744332, null));
        textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView3, vxe.e(-2, -1, or7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: n43
            public final /* synthetic */ r43 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                r43 r43Var = this.b;
                switch (b4) {
                    case 0:
                        ((ggb) r43Var).F.l0(-1, false, true);
                        break;
                    case 1:
                        r43Var.f.l(true);
                        z43 z43Var2 = r43Var.h;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        r43Var.d.invalidate();
                        break;
                    default:
                        ddb ddbVar = r43Var.y;
                        if (ddbVar != null) {
                            ddbVar.m0 = new jr6();
                            r43Var.f.a(r43Var.y.m0);
                            ddb ddbVar2 = r43Var.y;
                            ddbVar2.m0.z = ddbVar2.Q;
                        }
                        ((ggb) r43Var).F.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        ddb ddbVar = this.y;
        if (ddbVar == null) {
            return 1;
        }
        int i = ddbVar.Q;
        kgb kgbVar = this.a;
        return (i == 90 || i == 270) ? kgbVar.getContentWidth() : kgbVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        ddb ddbVar = this.y;
        if (ddbVar == null) {
            return 1;
        }
        int i = ddbVar.Q;
        kgb kgbVar = this.a;
        return (i == 90 || i == 270) ? kgbVar.getContentHeight() : kgbVar.getContentWidth();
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
        this.f.setBottomPadding(gl.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        q43 q43Var = this.d;
        q43Var.setAlpha(f);
        q43Var.invalidate();
        o43 o43Var = this.f;
        CropAreaView cropAreaView = o43Var.a;
        CropAreaView cropAreaView2 = o43Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(ddb ddbVar) {
        if (ddbVar == null) {
            return;
        }
        this.y = ddbVar;
        this.E = false;
        o43 o43Var = this.f;
        o43Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        kgb kgbVar = this.a;
        kgbVar.getLocationOnScreen(iArr);
        jr6 jr6Var = ddbVar.m0;
        if (jr6Var == null) {
            jr6Var = null;
        }
        o43Var.p(ddbVar.Q, this.x, jr6Var);
        float rotation = o43Var.getRotation();
        z43 z43Var = this.h;
        z43Var.setRotation(rotation);
        lm lmVar = this.b;
        if (jr6Var != null) {
            z43Var.b(jr6Var.d);
            z43Var.setRotated(jr6Var.k != 0);
            z43Var.setMirrored(jr6Var.l);
            lmVar.f(jr6Var.l, false);
        } else {
            z43Var.b(0.0f);
            z43Var.setRotated(false);
            z43Var.setMirrored(false);
            lmVar.getClass();
            lmVar.e(false, 0.0f);
        }
        o43Var.r(false);
        this.c.e(true, r5.i);
        q43 q43Var = this.d;
        q43Var.setVisibility(0);
        q43Var.invalidate();
        kgbVar.setCropEditorDrawing(this);
    }
}
