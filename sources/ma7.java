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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class ma7 extends FrameLayout {
    public final q97 E;
    public final ArrayList F;
    public final ia7 G;
    public final nm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final gw1 c;
    public final o97 d;
    public final ka7 e;
    public final r97 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public ma7(Context context, gw1 gw1Var, nm0 nm0Var, o97 o97Var, TLRPC.User user, TLRPC.Chat chat, int i, ia7 ia7Var, int i2, final boolean z) {
        super(context);
        this.E = new q97(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = gw1Var;
        this.x = i;
        this.H = nm0Var;
        this.n = user;
        this.r = chat;
        this.d = o97Var;
        this.G = ia7Var;
        this.f = new r97(this, context, ia7Var);
        ka7 ka7Var = new ka7(context, ia7Var);
        this.e = ka7Var;
        lm0 c = nm0Var.c(ka7Var, null, false);
        c.q(c2e.k(ia7Var));
        c.T.e = true;
        c.r(ul.M(8.0f));
        c.s(ul.M(16.0f));
        ka7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && o97Var.a != null) {
                this.e.a(0, fg6.M0(2131748291, null));
            } else if (i4 != 1 || o97Var.b == null || z) {
                if (i4 == 2 && o97Var.c != null && !z) {
                    this.e.a(2, fg6.M0(2131748294, null));
                }
            } else {
                this.e.a(1, fg6.M0(2131748295, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new s97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, n0f.e(-1, 66, 87));
        addView(this.f, n0f.d(-1, -1.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new cm3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: p97
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    ma7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(uc2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(uc2.V).setListener(new oi4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof ga7) {
                    ga7 ga7Var = (ga7) view;
                    if (ga7Var.a == 0) {
                        ga7Var.k();
                        break;
                    }
                }
                i2++;
            }
            qt1 qt1Var = (qt1) this;
            gw1 gw1Var = qt1Var.I;
            vv1 vv1Var = null;
            gw1Var.eb = null;
            gw1Var.p5();
            o97 o97Var = gw1Var.x5;
            if (o97Var != null) {
                vv1 vv1Var2 = gw1Var.D5;
                if (vv1Var2 == null) {
                    vv1Var2 = o97Var.d;
                    gw1Var.D5 = vv1Var2;
                }
                vv1 vv1Var3 = o97Var.d;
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
                            if (gw1Var.mc == 2) {
                                gw1Var.fc(gw1Var.F5, vv1Var4);
                            }
                        }
                    }
                }
                vv1 vv1Var5 = gw1Var.D5;
                if (vv1Var5 != null) {
                    vv1Var5.f = false;
                    o97 o97Var2 = gw1Var.x5;
                    vv1Var5.b = o97Var2.e;
                    vv1Var5.c = o97Var2.f;
                    vv1Var5.f();
                    if (gw1Var.mc == 2) {
                        gw1Var.fc(gw1Var.F5, gw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    m97 m97Var = gw1Var.x5.b;
                    if (m97Var != null) {
                        m97Var.b(arrayList);
                    }
                    gw1Var.D6();
                }
            }
            if (gw1Var.Yb && z) {
                ul.f3(new pt1(qt1Var, b), 50L);
                gw1Var.Yb = false;
            }
            Activity parentActivity = gw1Var.getParentActivity();
            i = ((e) gw1Var).classGuid;
            ul.X2(parentActivity, i);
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
                ga7 ga7Var = (ga7) view;
                if (ga7Var.a == 1) {
                    ga7Var.i();
                }
            }
            i++;
        }
    }
}
