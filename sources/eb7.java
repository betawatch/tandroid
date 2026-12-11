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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class eb7 extends FrameLayout {
    public final ow3 E;
    public final ArrayList F;
    public final ab7 G;
    public final tm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final hw1 c;
    public final ga7 d;
    public final cb7 e;
    public final ia7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public eb7(Context context, hw1 hw1Var, tm0 tm0Var, ga7 ga7Var, TLRPC.User user, TLRPC.Chat chat, int i, ab7 ab7Var, int i2, final boolean z) {
        super(context);
        this.E = new ow3(this, (byte) 29);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = hw1Var;
        this.x = i;
        this.H = tm0Var;
        this.n = user;
        this.r = chat;
        this.d = ga7Var;
        this.G = ab7Var;
        this.f = new ia7(this, context, ab7Var);
        cb7 cb7Var = new cb7(context, ab7Var);
        this.e = cb7Var;
        rm0 c = tm0Var.c(cb7Var, null, false);
        c.q(o2e.k(ab7Var));
        c.T.e = true;
        c.r(am.M(8.0f));
        c.s(am.M(16.0f));
        cb7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && ga7Var.a != null) {
                this.e.a(0, jh6.M0(2131748274, null));
            } else if (i4 != 1 || ga7Var.b == null || z) {
                if (i4 == 2 && ga7Var.c != null && !z) {
                    this.e.a(2, jh6.M0(2131748277, null));
                }
            } else {
                this.e.a(1, jh6.M0(2131748278, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new ja7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, b1f.e(-1, 66, 87));
        addView(this.f, b1f.d(-1, -1.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new fm3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: ha7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    eb7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(xc2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(xc2.V).setListener(new ri4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof ya7) {
                    ya7 ya7Var = (ya7) view;
                    if (ya7Var.a == 0) {
                        ya7Var.k();
                        break;
                    }
                }
                i2++;
            }
            rt1 rt1Var = (rt1) this;
            hw1 hw1Var = rt1Var.I;
            wv1 wv1Var = null;
            hw1Var.ib = null;
            hw1Var.q5();
            ga7 ga7Var = hw1Var.x5;
            if (ga7Var != null) {
                wv1 wv1Var2 = hw1Var.D5;
                if (wv1Var2 == null) {
                    wv1Var2 = ga7Var.d;
                    hw1Var.D5 = wv1Var2;
                }
                wv1 wv1Var3 = ga7Var.d;
                if (wv1Var3 == null) {
                    hw1Var.D5 = null;
                } else {
                    wv1Var = wv1Var2;
                }
                if (wv1Var != null && wv1Var.m && wv1Var3 != null && wv1Var3.m) {
                    boolean z2 = true;
                    if (!wv1Var3.g) {
                        if (!wv1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(wv1Var3.i);
                        }
                        if (z2) {
                            wv1 wv1Var4 = hw1Var.x5.d;
                            hw1Var.D5 = wv1Var4;
                            wv1Var4.f = false;
                            if (hw1Var.qc == 2) {
                                hw1Var.gc(hw1Var.F5, wv1Var4);
                            }
                        }
                    }
                }
                wv1 wv1Var5 = hw1Var.D5;
                if (wv1Var5 != null) {
                    wv1Var5.f = false;
                    ga7 ga7Var2 = hw1Var.x5;
                    wv1Var5.b = ga7Var2.e;
                    wv1Var5.c = ga7Var2.f;
                    wv1Var5.f();
                    if (hw1Var.qc == 2) {
                        hw1Var.gc(hw1Var.F5, hw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    ea7 ea7Var = hw1Var.x5.b;
                    if (ea7Var != null) {
                        ea7Var.b(arrayList);
                    }
                    hw1Var.E6();
                }
            }
            if (hw1Var.cc && z) {
                am.g3(new qt1(rt1Var, b), 50L);
                hw1Var.cc = false;
            }
            Activity parentActivity = hw1Var.getParentActivity();
            i = ((e) hw1Var).classGuid;
            am.Y2(parentActivity, i);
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
                ya7 ya7Var = (ya7) view;
                if (ya7Var.a == 1) {
                    ya7Var.i();
                }
            }
            i++;
        }
    }
}
