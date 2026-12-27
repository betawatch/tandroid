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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ji7 extends FrameLayout {
    public final t04 H;
    public final ArrayList I;
    public final fi7 J;
    public final go0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final qx1 c;
    public final lh7 d;
    public final hi7 e;
    public final nh7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public ji7(Context context, qx1 qx1Var, go0 go0Var, lh7 lh7Var, TLRPC.User user, TLRPC.Chat chat, int i, fi7 fi7Var, int i2, final boolean z) {
        super(context);
        byte b = 29;
        this.H = new t04(this, b);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = qx1Var;
        this.x = i;
        this.K = go0Var;
        this.n = user;
        this.r = chat;
        this.d = lh7Var;
        this.J = fi7Var;
        this.f = new nh7(this, context, fi7Var);
        hi7 hi7Var = new hi7(context, fi7Var);
        this.e = hi7Var;
        eo0 c = go0Var.c(hi7Var, null, false);
        c.q(d0g.k(fi7Var));
        c.V.e = true;
        c.r(an.M(8.0f));
        c.s(an.M(16.0f));
        hi7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && lh7Var.a != null) {
                this.e.a(0, oo6.M0(2131748186, null));
            } else if (i4 != 1 || lh7Var.b == null || z) {
                if (i4 == 2 && lh7Var.c != null && !z) {
                    this.e.a(2, oo6.M0(2131748189, null));
                }
            } else {
                this.e.a(1, oo6.M0(2131748190, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new oh7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, hyg.e(-1, 66, 87));
        addView(this.f, hyg.d(-1, -1.0f, q28.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new dq3(this, b));
        setOnTouchListener(new View.OnTouchListener() { // from class: mh7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    ji7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(xe2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(xe2.V).setListener(new op4((byte) 12, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof di7) {
                    di7 di7Var = (di7) view;
                    if (di7Var.a == 0) {
                        di7Var.k();
                        break;
                    }
                }
                i2++;
            }
            zu1 zu1Var = (zu1) this;
            qx1 qx1Var = zu1Var.L;
            fx1 fx1Var = null;
            qx1Var.ob = null;
            qx1Var.w5();
            lh7 lh7Var = qx1Var.C5;
            byte b = 1;
            if (lh7Var != null) {
                fx1 fx1Var2 = qx1Var.I5;
                if (fx1Var2 == null) {
                    fx1Var2 = lh7Var.d;
                    qx1Var.I5 = fx1Var2;
                }
                fx1 fx1Var3 = lh7Var.d;
                if (fx1Var3 == null) {
                    qx1Var.I5 = null;
                } else {
                    fx1Var = fx1Var2;
                }
                if (fx1Var != null && fx1Var.m && fx1Var3 != null && fx1Var3.m) {
                    if (!fx1Var3.g) {
                        if (!fx1Var3.h) {
                            z2 = !TextUtils.isEmpty(fx1Var3.i);
                        }
                    }
                    if (z2) {
                        fx1 fx1Var4 = qx1Var.C5.d;
                        qx1Var.I5 = fx1Var4;
                        fx1Var4.f = false;
                        if (qx1Var.wc == 2) {
                            qx1Var.tc(qx1Var.K5, fx1Var4);
                        }
                    }
                }
                fx1 fx1Var5 = qx1Var.I5;
                if (fx1Var5 != null) {
                    fx1Var5.f = false;
                    lh7 lh7Var2 = qx1Var.C5;
                    fx1Var5.b = lh7Var2.e;
                    fx1Var5.c = lh7Var2.f;
                    fx1Var5.f();
                    if (qx1Var.wc == 2) {
                        qx1Var.tc(qx1Var.K5, qx1Var.I5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    jh7 jh7Var = qx1Var.C5.b;
                    if (jh7Var != null) {
                        jh7Var.b(arrayList);
                    }
                    qx1Var.L6();
                }
            }
            if (qx1Var.ic && z) {
                an.i3(new yu1(zu1Var, b), 50L);
                qx1Var.ic = false;
            }
            Activity parentActivity = qx1Var.getParentActivity();
            i = ((e) qx1Var).classGuid;
            an.a3(parentActivity, i);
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
                di7 di7Var = (di7) view;
                if (di7Var.a == 1) {
                    di7Var.i();
                }
            }
            i++;
        }
    }
}
