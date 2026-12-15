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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class dc7 extends FrameLayout {
    public final ex3 E;
    public final ArrayList F;
    public final zb7 G;
    public final tm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final gw1 c;
    public final fb7 d;
    public final bc7 e;
    public final hb7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public dc7(Context context, gw1 gw1Var, tm0 tm0Var, fb7 fb7Var, TLRPC.User user, TLRPC.Chat chat, int i, zb7 zb7Var, int i2, final boolean z) {
        super(context);
        byte b = 29;
        this.E = new ex3(this, b);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = gw1Var;
        this.x = i;
        this.H = tm0Var;
        this.n = user;
        this.r = chat;
        this.d = fb7Var;
        this.G = zb7Var;
        this.f = new hb7(this, context, zb7Var);
        bc7 bc7Var = new bc7(context, zb7Var);
        this.e = bc7Var;
        rm0 c = tm0Var.c(bc7Var, null, false);
        c.q(s4e.k(zb7Var));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        bc7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && fb7Var.a != null) {
                this.e.a(0, ii6.M0(2131748265, null));
            } else if (i4 != 1 || fb7Var.b == null || z) {
                if (i4 == 2 && fb7Var.c != null && !z) {
                    this.e.a(2, ii6.M0(2131748268, null));
                }
            } else {
                this.e.a(1, ii6.M0(2131748269, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ib7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, j3f.e(-1, 66, 87));
        addView(this.f, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new bi3(this, b));
        setOnTouchListener(new View.OnTouchListener() { // from class: gb7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    dc7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(cd2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(cd2.V).setListener(new gj4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof xb7) {
                    xb7 xb7Var = (xb7) view;
                    if (xb7Var.a == 0) {
                        xb7Var.k();
                        break;
                    }
                }
                i2++;
            }
            rt1 rt1Var = (rt1) this;
            gw1 gw1Var = rt1Var.I;
            vv1 vv1Var = null;
            gw1Var.hb = null;
            gw1Var.o5();
            fb7 fb7Var = gw1Var.x5;
            if (fb7Var != null) {
                vv1 vv1Var2 = gw1Var.D5;
                if (vv1Var2 == null) {
                    vv1Var2 = fb7Var.d;
                    gw1Var.D5 = vv1Var2;
                }
                vv1 vv1Var3 = fb7Var.d;
                if (vv1Var3 == null) {
                    gw1Var.D5 = null;
                } else {
                    vv1Var = vv1Var2;
                }
                if (vv1Var != null && vv1Var.m && vv1Var3 != null && vv1Var3.m) {
                    boolean z2 = true;
                    if (!vv1Var3.g) {
                        if (!vv1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(vv1Var3.i);
                        }
                        if (z2) {
                            vv1 vv1Var4 = gw1Var.x5.d;
                            gw1Var.D5 = vv1Var4;
                            vv1Var4.f = false;
                            if (gw1Var.pc == 2) {
                                gw1Var.dc(gw1Var.F5, vv1Var4);
                            }
                        }
                    }
                }
                vv1 vv1Var5 = gw1Var.D5;
                if (vv1Var5 != null) {
                    vv1Var5.f = false;
                    fb7 fb7Var2 = gw1Var.x5;
                    vv1Var5.b = fb7Var2.e;
                    vv1Var5.c = fb7Var2.f;
                    vv1Var5.f();
                    if (gw1Var.pc == 2) {
                        gw1Var.dc(gw1Var.F5, gw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    db7 db7Var = gw1Var.x5.b;
                    if (db7Var != null) {
                        db7Var.b(arrayList);
                    }
                    gw1Var.C6();
                }
            }
            if (gw1Var.bc && z) {
                bm.g3(new qt1(rt1Var, b), 50L);
                gw1Var.bc = false;
            }
            Activity parentActivity = gw1Var.getParentActivity();
            i = ((e) gw1Var).classGuid;
            bm.Y2(parentActivity, i);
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
                xb7 xb7Var = (xb7) view;
                if (xb7Var.a == 1) {
                    xb7Var.i();
                }
            }
            i++;
        }
    }
}
