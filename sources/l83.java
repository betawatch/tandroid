// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class l83 extends FrameLayout {
    public boolean H;
    public final jub a;
    public final io b;
    public final io c;
    public final k83 d;
    public final FrameLayout e;
    public final i83 f;
    public final t83 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final u83 x;
    public crb y;

    public l83(Context context, jub jubVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new u83();
        this.a = jubVar;
        k83 k83Var = new k83(this, context);
        this.d = k83Var;
        k93 k93Var = k93.h;
        this.b = new io(k83Var, 0L, 320L, k93Var);
        this.c = new io(this, 0L, 360L, k93Var);
        final byte b2 = 0;
        i83 i83Var = new i83(this, context, b2);
        this.f = i83Var;
        i83Var.setListener(new wvd((Object) this, (byte) 23));
        addView(i83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, eff.e(-1, -1, v28.D1));
        t83 t83Var = new t83(context);
        this.h = t83Var;
        t83Var.setListener(new j83(this, b2));
        frameLayout.addView(t83Var, eff.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, eff.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        yw2.t(textView, 1, 14.0f);
        textView.setBackground(d7c.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(uo6.M0(2131752532, null));
        textView.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView, eff.e(-2, -1, v28.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: h83
            public final /* synthetic */ l83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                l83 l83Var = this.b;
                switch (b4) {
                    case 0:
                        ((fub) l83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        l83Var.f.l(true);
                        t83 t83Var2 = l83Var.h;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        l83Var.d.invalidate();
                        break;
                    default:
                        crb crbVar = l83Var.y;
                        if (crbVar != null) {
                            crbVar.m0 = new d17();
                            l83Var.f.a(l83Var.y.m0);
                            crb crbVar2 = l83Var.y;
                            crbVar2.m0.z = crbVar2.Q;
                        }
                        ((fub) l83Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setBackground(d7c.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(uo6.M0(2131751619, null));
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView2, eff.e(-2, -1, v28.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: h83
            public final /* synthetic */ l83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                l83 l83Var = this.b;
                switch (b4) {
                    case 0:
                        ((fub) l83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        l83Var.f.l(true);
                        t83 t83Var2 = l83Var.h;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        l83Var.d.invalidate();
                        break;
                    default:
                        crb crbVar = l83Var.y;
                        if (crbVar != null) {
                            crbVar.m0 = new d17();
                            l83Var.f.a(l83Var.y.m0);
                            crb crbVar2 = l83Var.y;
                            crbVar2.m0.z = crbVar2.Q;
                        }
                        ((fub) l83Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setBackground(d7c.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(uo6.M0(2131744138, null));
        textView3.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView3, eff.e(-2, -1, v28.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: h83
            public final /* synthetic */ l83 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                l83 l83Var = this.b;
                switch (b4) {
                    case 0:
                        ((fub) l83Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        l83Var.f.l(true);
                        t83 t83Var2 = l83Var.h;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        l83Var.d.invalidate();
                        break;
                    default:
                        crb crbVar = l83Var.y;
                        if (crbVar != null) {
                            crbVar.m0 = new d17();
                            l83Var.f.a(l83Var.y.m0);
                            crb crbVar2 = l83Var.y;
                            crbVar2.m0.z = crbVar2.Q;
                        }
                        ((fub) l83Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        crb crbVar = this.y;
        if (crbVar == null) {
            return 1;
        }
        int i = crbVar.Q;
        jub jubVar = this.a;
        return (i == 90 || i == 270) ? jubVar.getContentWidth() : jubVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        crb crbVar = this.y;
        if (crbVar == null) {
            return 1;
        }
        int i = crbVar.Q;
        jub jubVar = this.a;
        return (i == 90 || i == 270) ? jubVar.getContentHeight() : jubVar.getContentWidth();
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
        this.f.setBottomPadding(cn.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        k83 k83Var = this.d;
        k83Var.setAlpha(f);
        k83Var.invalidate();
        i83 i83Var = this.f;
        CropAreaView cropAreaView = i83Var.a;
        CropAreaView cropAreaView2 = i83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(crb crbVar) {
        if (crbVar == null) {
            return;
        }
        this.y = crbVar;
        this.H = false;
        i83 i83Var = this.f;
        i83Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        jub jubVar = this.a;
        jubVar.getLocationOnScreen(iArr);
        d17 d17Var = crbVar.m0;
        if (d17Var == null) {
            d17Var = null;
        }
        i83Var.p(crbVar.Q, this.x, d17Var);
        float rotation = i83Var.getRotation();
        t83 t83Var = this.h;
        t83Var.setRotation(rotation);
        io ioVar = this.b;
        if (d17Var != null) {
            t83Var.b(d17Var.d);
            t83Var.setRotated(d17Var.k != 0);
            t83Var.setMirrored(d17Var.l);
            ioVar.g(d17Var.l, false);
        } else {
            t83Var.b(0.0f);
            t83Var.setRotated(false);
            t83Var.setMirrored(false);
            ioVar.getClass();
            ioVar.f(false, 0.0f);
        }
        i83Var.r(false);
        this.c.f(true, r5.i);
        k83 k83Var = this.d;
        k83Var.setVisibility(0);
        k83Var.invalidate();
        jubVar.setCropEditorDrawing(this);
    }
}
