// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class cd7 extends FrameLayout {
    public final hw6 H;
    public final ArrayList I;
    public final yc7 J;
    public final kn0 K;
    public ukc a;
    public final boolean b;
    public final yv1 c;
    public final hc7 d;
    public final ad7 e;
    public final os1 f;
    public ValueAnimator h;
    public final k2d n;
    public final bxb r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public cd7(Context context, yv1 yv1Var, kn0 kn0Var, hc7 hc7Var, k2d k2dVar, bxb bxbVar, int i, yc7 yc7Var, int i2, final boolean z) {
        super(context);
        byte b = 3;
        this.H = new hw6(this, b);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = yv1Var;
        this.x = i;
        this.K = kn0Var;
        this.n = k2dVar;
        this.r = bxbVar;
        this.d = hc7Var;
        this.J = yc7Var;
        this.f = new os1(this, context, yc7Var, b);
        ad7 ad7Var = new ad7(context, yc7Var);
        this.e = ad7Var;
        in0 c = kn0Var.c(ad7Var, null, false);
        c.q(awg.k(yc7Var));
        c.V.e = true;
        c.r(nm.M(8.0f));
        c.s(nm.M(16.0f));
        ad7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && hc7Var.a != null) {
                this.e.a(0, fj6.M0(2131748153, null));
            } else if (i4 != 1 || hc7Var.b == null || z) {
                if (i4 == 2 && hc7Var.c != null && !z) {
                    this.e.a(2, fj6.M0(2131748156, null));
                }
            } else {
                this.e.a(1, fj6.M0(2131748157, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ap0(b, context, this));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, euh.e(-1, 66, 87));
        addView(this.f, euh.d(-1, -1.0f, ex7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new fn3(this, (byte) 29));
        setOnTouchListener(new View.OnTouchListener() { // from class: ic7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    cd7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(rc2.V).scaleY(1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r3.k != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0087, code lost:
    
        if (r3.l != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        int i;
        boolean z2;
        if (this.s) {
            this.s = false;
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(rc2.V).setListener(new wl4(this, z, (byte) 12));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof wc7) {
                    wc7 wc7Var = (wc7) view;
                    if (wc7Var.a == 0) {
                        wc7Var.k();
                        break;
                    }
                }
                i2++;
            }
            ot1 ot1Var = (ot1) this;
            yv1 yv1Var = ot1Var.L;
            pv1 pv1Var = null;
            yv1Var.ob = null;
            yv1Var.w5();
            hc7 hc7Var = yv1Var.C5;
            byte b = 1;
            if (hc7Var != null) {
                pv1 pv1Var2 = yv1Var.I5;
                if (pv1Var2 == null) {
                    pv1Var2 = hc7Var.d;
                    yv1Var.I5 = pv1Var2;
                }
                pv1 pv1Var3 = hc7Var.d;
                if (pv1Var3 == null) {
                    yv1Var.I5 = null;
                } else {
                    pv1Var = pv1Var2;
                }
                if (pv1Var != null && pv1Var.m && pv1Var3 != null && pv1Var3.m) {
                    if (!pv1Var3.g) {
                        if (!pv1Var3.h) {
                            z2 = !TextUtils.isEmpty(pv1Var3.i);
                        }
                    }
                    if (z2) {
                        pv1 pv1Var4 = yv1Var.C5.d;
                        yv1Var.I5 = pv1Var4;
                        pv1Var4.f = false;
                        if (yv1Var.wc == 2) {
                            yv1Var.vc(yv1Var.K5, pv1Var4);
                        }
                    }
                }
                pv1 pv1Var5 = yv1Var.I5;
                if (pv1Var5 != null) {
                    pv1Var5.f = false;
                    hc7 hc7Var2 = yv1Var.C5;
                    pv1Var5.b = hc7Var2.e;
                    pv1Var5.c = hc7Var2.f;
                    pv1Var5.f();
                    if (yv1Var.wc == 2) {
                        yv1Var.vc(yv1Var.K5, yv1Var.I5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    fc7 fc7Var = yv1Var.C5.b;
                    if (fc7Var != null) {
                        fc7Var.b(arrayList);
                    }
                    yv1Var.L6();
                }
            }
            if (yv1Var.ic && z) {
                nm.i3(new nt1(ot1Var, b), 50L);
                yv1Var.ic = false;
            }
            Activity parentActivity = yv1Var.getParentActivity();
            i = ((e) yv1Var).classGuid;
            nm.a3(parentActivity, i);
        }
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(ukc ukcVar) {
        this.a = ukcVar;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                wc7 wc7Var = (wc7) view;
                if (wc7Var.a == 1) {
                    wc7Var.i();
                }
            }
            i++;
        }
    }
}
