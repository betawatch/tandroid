// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class j53 extends FrameLayout {
    public boolean H;
    public final hlb a;
    public final sn b;
    public final sn c;
    public final i53 d;
    public final FrameLayout e;
    public final g53 f;
    public final r53 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final s53 x;
    public fib y;

    public j53(Context context, hlb hlbVar) {
        super(context);
        this.r = 0.0f;
        final byte b = 2;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new s53();
        this.a = hlbVar;
        i53 i53Var = new i53(this, context);
        this.d = i53Var;
        i63 i63Var = i63.h;
        this.b = new sn(i53Var, 0L, 320L, i63Var);
        this.c = new sn(this, 0L, 360L, i63Var);
        final byte b2 = 0;
        g53 g53Var = new g53(this, context, b2);
        this.f = g53Var;
        g53Var.setListener(new oag(this));
        addView(g53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, euh.e(-1, -1, ex7.D1));
        r53 r53Var = new r53(context);
        this.h = r53Var;
        r53Var.setListener(new h53(this, b2));
        frameLayout.addView(r53Var, euh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, euh.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        final byte b3 = 1;
        eu2.t(textView, 1, 14.0f);
        textView.setBackground(yle.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(fj6.M0(2131752532, null));
        textView.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView, euh.e(-2, -1, ex7.z1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: f53
            public final /* synthetic */ j53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                j53 j53Var = this.b;
                switch (b4) {
                    case 0:
                        ((dlb) j53Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        j53Var.f.l(true);
                        r53 r53Var2 = j53Var.h;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        j53Var.d.invalidate();
                        break;
                    default:
                        fib fibVar = j53Var.y;
                        if (fibVar != null) {
                            fibVar.m0 = new tv6();
                            j53Var.f.a(j53Var.y.m0);
                            fib fibVar2 = j53Var.y;
                            fibVar2.m0.z = fibVar2.Q;
                        }
                        ((dlb) j53Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setBackground(yle.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(fj6.M0(2131751619, null));
        textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView2, euh.e(-2, -1, ex7.x1));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: f53
            public final /* synthetic */ j53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                j53 j53Var = this.b;
                switch (b4) {
                    case 0:
                        ((dlb) j53Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        j53Var.f.l(true);
                        r53 r53Var2 = j53Var.h;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        j53Var.d.invalidate();
                        break;
                    default:
                        fib fibVar = j53Var.y;
                        if (fibVar != null) {
                            fibVar.m0 = new tv6();
                            j53Var.f.a(j53Var.y.m0);
                            fib fibVar2 = j53Var.y;
                            fibVar2.m0.z = fibVar2.Q;
                        }
                        ((dlb) j53Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(nm.o());
        textView3.setBackground(yle.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(fj6.M0(2131744104, null));
        textView3.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView3, euh.e(-2, -1, ex7.B1));
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: f53
            public final /* synthetic */ j53 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                j53 j53Var = this.b;
                switch (b4) {
                    case 0:
                        ((dlb) j53Var).I.l0(-1, false, true);
                        break;
                    case 1:
                        j53Var.f.l(true);
                        r53 r53Var2 = j53Var.h;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        j53Var.d.invalidate();
                        break;
                    default:
                        fib fibVar = j53Var.y;
                        if (fibVar != null) {
                            fibVar.m0 = new tv6();
                            j53Var.f.a(j53Var.y.m0);
                            fib fibVar2 = j53Var.y;
                            fibVar2.m0.z = fibVar2.Q;
                        }
                        ((dlb) j53Var).I.l0(-1, false, true);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentHeight() {
        fib fibVar = this.y;
        if (fibVar == null) {
            return 1;
        }
        int i = fibVar.Q;
        hlb hlbVar = this.a;
        return (i == 90 || i == 270) ? hlbVar.getContentWidth() : hlbVar.getContentHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCurrentWidth() {
        fib fibVar = this.y;
        if (fibVar == null) {
            return 1;
        }
        int i = fibVar.Q;
        hlb hlbVar = this.a;
        return (i == 90 || i == 270) ? hlbVar.getContentHeight() : hlbVar.getContentWidth();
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
        i53 i53Var = this.d;
        i53Var.setAlpha(f);
        i53Var.invalidate();
        g53 g53Var = this.f;
        CropAreaView cropAreaView = g53Var.a;
        CropAreaView cropAreaView2 = g53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(fib fibVar) {
        if (fibVar == null) {
            return;
        }
        this.y = fibVar;
        this.H = false;
        g53 g53Var = this.f;
        g53Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        hlb hlbVar = this.a;
        hlbVar.getLocationOnScreen(iArr);
        tv6 tv6Var = fibVar.m0;
        if (tv6Var == null) {
            tv6Var = null;
        }
        g53Var.p(fibVar.Q, this.x, tv6Var);
        float rotation = g53Var.getRotation();
        r53 r53Var = this.h;
        r53Var.setRotation(rotation);
        sn snVar = this.b;
        if (tv6Var != null) {
            r53Var.b(tv6Var.d);
            r53Var.setRotated(tv6Var.k != 0);
            r53Var.setMirrored(tv6Var.l);
            snVar.g(tv6Var.l, false);
        } else {
            r53Var.b(0.0f);
            r53Var.setRotated(false);
            r53Var.setMirrored(false);
            snVar.getClass();
            snVar.f(false, 0.0f);
        }
        g53Var.r(false);
        this.c.f(true, r5.i);
        i53 i53Var = this.d;
        i53Var.setVisibility(0);
        i53Var.invalidate();
        hlbVar.setCropEditorDrawing(this);
    }
}
