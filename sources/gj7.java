// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class gj7 extends FrameLayout {
    public final z04 H;
    public final ArrayList I;
    public final cj7 J;
    public final ko0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final yx1 c;
    public final ji7 d;
    public final ej7 e;
    public final li7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public gj7(Context context, yx1 yx1Var, ko0 ko0Var, ji7 ji7Var, TLRPC.User user, TLRPC.Chat chat, int i, cj7 cj7Var, int i2, final boolean z) {
        super(context);
        this.H = new z04(this, (byte) 29);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = yx1Var;
        this.x = i;
        this.K = ko0Var;
        this.n = user;
        this.r = chat;
        this.d = ji7Var;
        this.J = cj7Var;
        this.f = new li7(this, context, cj7Var);
        ej7 ej7Var = new ej7(context, cj7Var);
        this.e = ej7Var;
        io0 c = ko0Var.c(ej7Var, null, false);
        c.q(fie.k(cj7Var));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        ej7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && ji7Var.a != null) {
                this.e.a(0, xo6.M0(2131748183, null));
            } else if (i4 != 1 || ji7Var.b == null || z) {
                if (i4 == 2 && ji7Var.c != null && !z) {
                    this.e.a(2, xo6.M0(2131748186, null));
                }
            } else {
                this.e.a(1, xo6.M0(2131748187, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new mi7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, mgf.e(-1, 66, 87));
        addView(this.f, mgf.d(-1, -1.0f, j38.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new lq3(this, (byte) 28));
        setOnTouchListener(new View.OnTouchListener() { // from class: ki7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    gj7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(gf2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(gf2.V).setListener(new yp4((byte) 12, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof aj7) {
                    aj7 aj7Var = (aj7) view;
                    if (aj7Var.a == 0) {
                        aj7Var.k();
                        break;
                    }
                }
                i2++;
            }
            hv1 hv1Var = (hv1) this;
            yx1 yx1Var = hv1Var.L;
            nx1 nx1Var = null;
            yx1Var.nb = null;
            yx1Var.v5();
            ji7 ji7Var = yx1Var.B5;
            byte b = 1;
            if (ji7Var != null) {
                nx1 nx1Var2 = yx1Var.H5;
                if (nx1Var2 == null) {
                    nx1Var2 = ji7Var.d;
                    yx1Var.H5 = nx1Var2;
                }
                nx1 nx1Var3 = ji7Var.d;
                if (nx1Var3 == null) {
                    yx1Var.H5 = null;
                } else {
                    nx1Var = nx1Var2;
                }
                if (nx1Var != null && nx1Var.m && nx1Var3 != null && nx1Var3.m) {
                    if (!nx1Var3.g) {
                        if (!nx1Var3.h) {
                            z2 = !TextUtils.isEmpty(nx1Var3.i);
                        }
                    }
                    if (z2) {
                        nx1 nx1Var4 = yx1Var.B5.d;
                        yx1Var.H5 = nx1Var4;
                        nx1Var4.f = false;
                        if (yx1Var.vc == 2) {
                            yx1Var.pc(yx1Var.J5, nx1Var4);
                        }
                    }
                }
                nx1 nx1Var5 = yx1Var.H5;
                if (nx1Var5 != null) {
                    nx1Var5.f = false;
                    ji7 ji7Var2 = yx1Var.B5;
                    nx1Var5.b = ji7Var2.e;
                    nx1Var5.c = ji7Var2.f;
                    nx1Var5.f();
                    if (yx1Var.vc == 2) {
                        yx1Var.pc(yx1Var.J5, yx1Var.H5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    hi7 hi7Var = yx1Var.B5.b;
                    if (hi7Var != null) {
                        hi7Var.b(arrayList);
                    }
                    yx1Var.K6();
                }
            }
            if (yx1Var.hc && z) {
                cn.h3(new gv1(hv1Var, b), 50L);
                yx1Var.hc = false;
            }
            Activity parentActivity = yx1Var.getParentActivity();
            i = ((e) yx1Var).classGuid;
            cn.Z2(parentActivity, i);
        }
    }

    public abstract void b();

    public abstract void c(boolean z);

    public void setSendAsPeer(TLRPC.Peer peer) {
        this.a = peer;
        int i = 0;
        while (true) {
            View[] viewArr = this.f.e;
            if (i >= viewArr.length) {
                return;
            }
            View view = viewArr[i];
            if (view != null) {
                aj7 aj7Var = (aj7) view;
                if (aj7Var.a == 1) {
                    aj7Var.i();
                }
            }
            i++;
        }
    }
}
