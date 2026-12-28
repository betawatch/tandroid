// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ue extends ye {
    public se k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final /* synthetic */ ze o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(ze zeVar) {
        super(zeVar);
        this.o = zeVar;
    }

    @Override // ye
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override // ye
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(h63.g);
        this.n = ofFloat;
        return ofFloat;
    }

    @Override // ye
    public final View f() {
        ze zeVar = this.o;
        this.k = new se(zeVar.getContext());
        FrameLayout frameLayout = new FrameLayout(zeVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, nqh.c(-1.0f, -1));
        final byte b = 0;
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: te
            public final /* synthetic */ ue b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ue ueVar = this.b;
                switch (b2) {
                    case 0:
                        ze zeVar2 = ueVar.o;
                        if (zeVar2.k1 && zeVar2.l1 && zeVar2.isShowing()) {
                            zeVar2.cancel();
                            break;
                        }
                        break;
                    default:
                        ze zeVar3 = ueVar.o;
                        new i7b(zeVar3.getContext(), zeVar3.S0).show();
                        break;
                }
            }
        });
        if (zeVar.a1 == null) {
            hg0 hg0Var = new hg0(b6f.w0, zeVar.S0, zeVar.getContext());
            zeVar.a1 = hg0Var;
            cxh.a(hg0Var);
            final byte b2 = 1;
            zeVar.a1.setOnClickListener(new View.OnClickListener(this) { // from class: te
                public final /* synthetic */ ue b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b22 = b2;
                    ue ueVar = this.b;
                    switch (b22) {
                        case 0:
                            ze zeVar2 = ueVar.o;
                            if (zeVar2.k1 && zeVar2.l1 && zeVar2.isShowing()) {
                                zeVar2.cancel();
                                break;
                            }
                            break;
                        default:
                            ze zeVar3 = ueVar.o;
                            new i7b(zeVar3.getContext(), zeVar3.S0).show();
                            break;
                    }
                }
            });
        }
        nm.F2(zeVar.b1);
        nm.F2(zeVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(zeVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(zeVar.a1, nqh.c(-2.0f, -2));
        this.l.addView(zeVar.b1, nqh.e(-2, -2, 17));
        this.l.addView(this.m, nqh.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        se seVar = this.k;
        l0 l0Var = new l0(this, (byte) 10);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(seVar, l0Var);
        zeVar.Z0 = this.l;
        return this.k;
    }

    @Override // ye
    public final float h() {
        if (this.k == null) {
            return 0.0f;
        }
        return (Color.alpha(r0.a) / 255.0f) * this.k.b;
    }

    @Override // ye
    public final View i() {
        return this.l;
    }

    @Override // ye
    public final View j() {
        return this.m;
    }

    @Override // ye
    public final void l(Window window, boolean z) {
        if (z) {
            nm.T(window);
            ze zeVar = this.o;
            Activity X = nm.X(zeVar.getContext());
            if (X == null || X.getWindow() == null) {
                return;
            }
            Window window2 = X.getWindow();
            p77 p77Var = new p77(window2.getDecorView());
            int i = Build.VERSION.SDK_INT;
            t2i k0gVar = i >= 35 ? new k0g(window2, p77Var) : i >= 30 ? new j0g(window2, p77Var) : i >= 26 ? new i0g(window2, p77Var) : new h0g(window2, p77Var);
            boolean z2 = true;
            nm.s3(window, k0gVar.c() || (window2.getDecorView().getSystemUiVisibility() & TLObject.FLAG_13) != 0);
            if (!k0gVar.b() && !nm.Q0(window2)) {
                z2 = false;
            }
            nm.n3(zeVar, z2);
        }
    }

    @Override // ye
    public final boolean m() {
        return Build.VERSION.SDK_INT >= 30 || !this.o.U0;
    }

    @Override // ye
    public final void n(int i) {
        ze zeVar = this.o;
        ViewGroup.LayoutParams layoutParams = zeVar.b1.getLayoutParams();
        if (layoutParams == null || layoutParams.width == i) {
            return;
        }
        layoutParams.width = i;
        zeVar.b1.requestLayout();
    }

    @Override // ye
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // ye
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        ze zeVar = this.o;
        float f = zeVar.Q0 ? zeVar.R0 : 0.0f;
        se seVar = this.k;
        seVar.a = ro2.p(-16777216, (int) (255.0f * f));
        seVar.invalidate();
        layoutParams.width = -1;
        layoutParams.height = -1;
        int i = layoutParams.flags & (-3);
        layoutParams.flags = i;
        layoutParams.dimAmount = z ? 0.0f : f;
        layoutParams.flags = (-2147483392) | i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            layoutParams.flags = i | (-2147417856);
        }
        nm.m(layoutParams);
        if (i2 >= 30) {
            asa.e(layoutParams);
        }
        zeVar.b1.getLayoutParams().width = zeVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = R.style.DialogNoAnimation;
        }
    }

    @Override // ye
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, new ValueAnimator[]{r0}, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(h63.g);
        this.n = ofFloat;
        ofFloat.start();
    }
}
