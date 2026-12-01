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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class b97 extends FrameLayout {
    public final f87 E;
    public final ArrayList F;
    public final x87 G;
    public final wl0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final ov1 c;
    public final d87 d;
    public final z87 e;
    public final g87 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public b97(Context context, ov1 ov1Var, wl0 wl0Var, d87 d87Var, TLRPC.User user, TLRPC.Chat chat, int i, x87 x87Var, int i2, final boolean z) {
        super(context);
        this.E = new f87(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = ov1Var;
        this.x = i;
        this.H = wl0Var;
        this.n = user;
        this.r = chat;
        this.d = d87Var;
        this.G = x87Var;
        this.f = new g87(this, context, x87Var);
        z87 z87Var = new z87(context, x87Var);
        this.e = z87Var;
        ul0 c = wl0Var.c(z87Var, null, false);
        c.q(izd.k(x87Var));
        c.S.e = true;
        c.r(gl.M(8.0f));
        c.s(gl.M(16.0f));
        z87Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && d87Var.a != null) {
                this.e.a(0, ue6.M0(2131748293, null));
            } else if (i4 != 1 || d87Var.b == null || z) {
                if (i4 == 2 && d87Var.c != null && !z) {
                    this.e.a(2, ue6.M0(2131748296, null));
                }
            } else {
                this.e.a(1, ue6.M0(2131748297, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new h87(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, vxe.e(-1, 66, 87));
        addView(this.f, vxe.d(-1, -1.0f, or7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new dl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: e87
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    b97.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(cc2.V).scaleY(1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007e, code lost:
    
        if (r3.k != null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0089, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0087, code lost:
    
        if (r3.l == null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        int i;
        if (this.s) {
            byte b = 0;
            this.s = false;
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(cc2.V).setListener(new eh4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof v87) {
                    v87 v87Var = (v87) view;
                    if (v87Var.a == 0) {
                        v87Var.k();
                        break;
                    }
                }
                i2++;
            }
            ys1 ys1Var = (ys1) this;
            ov1 ov1Var = ys1Var.I;
            dv1 dv1Var = null;
            ov1Var.eb = null;
            ov1Var.p5();
            d87 d87Var = ov1Var.x5;
            if (d87Var != null) {
                dv1 dv1Var2 = ov1Var.D5;
                if (dv1Var2 == null) {
                    dv1Var2 = d87Var.d;
                    ov1Var.D5 = dv1Var2;
                }
                dv1 dv1Var3 = d87Var.d;
                if (dv1Var3 == null) {
                    ov1Var.D5 = null;
                } else {
                    dv1Var = dv1Var2;
                }
                if (dv1Var != null && dv1Var.m && dv1Var3 != null && dv1Var3.m) {
                    boolean z2 = true;
                    if (!dv1Var3.g) {
                        if (!dv1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(dv1Var3.i);
                        }
                        if (z2) {
                            dv1 dv1Var4 = ov1Var.x5.d;
                            ov1Var.D5 = dv1Var4;
                            dv1Var4.f = false;
                            if (ov1Var.hc == 2) {
                                ov1Var.dc(ov1Var.F5, dv1Var4);
                            }
                        }
                    }
                }
                dv1 dv1Var5 = ov1Var.D5;
                if (dv1Var5 != null) {
                    dv1Var5.f = false;
                    d87 d87Var2 = ov1Var.x5;
                    dv1Var5.b = d87Var2.e;
                    dv1Var5.c = d87Var2.f;
                    dv1Var5.f();
                    if (ov1Var.hc == 2) {
                        ov1Var.dc(ov1Var.F5, ov1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    b87 b87Var = ov1Var.x5.b;
                    if (b87Var != null) {
                        b87Var.b(arrayList);
                    }
                    ov1Var.D6();
                }
            }
            if (ov1Var.Tb && z) {
                gl.e3(new xs1(ys1Var, b), 50L);
                ov1Var.Tb = false;
            }
            Activity parentActivity = ov1Var.getParentActivity();
            i = ((e) ov1Var).classGuid;
            gl.W2(parentActivity, i);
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
                v87 v87Var = (v87) view;
                if (v87Var.a == 1) {
                    v87Var.i();
                }
            }
            i++;
        }
    }
}
