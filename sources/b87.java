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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class b87 extends FrameLayout {
    public final l04 E;
    public final ArrayList F;
    public final x77 G;
    public final ll0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final cv1 c;
    public final e77 d;
    public final z77 e;
    public final g77 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public b87(Context context, cv1 cv1Var, ll0 ll0Var, e77 e77Var, TLRPC.User user, TLRPC.Chat chat, int i, x77 x77Var, int i2, final boolean z) {
        super(context);
        this.E = new l04(this, (byte) 28);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = cv1Var;
        this.x = i;
        this.H = ll0Var;
        this.n = user;
        this.r = chat;
        this.d = e77Var;
        this.G = x77Var;
        this.f = new g77(this, context, x77Var);
        z77 z77Var = new z77(context, x77Var);
        this.e = z77Var;
        jl0 c = ll0Var.c(z77Var, null, false);
        c.q(cyd.k(x77Var));
        c.S.e = true;
        c.r(hl.M(8.0f));
        c.s(hl.M(16.0f));
        z77Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && e77Var.a != null) {
                this.e.a(0, xd6.M0(2131748293, null));
            } else if (i4 != 1 || e77Var.b == null || z) {
                if (i4 == 2 && e77Var.c != null && !z) {
                    this.e.a(2, xd6.M0(2131748296, null));
                }
            } else {
                this.e.a(1, xd6.M0(2131748297, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new h77(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, rwe.e(-1, 66, 87));
        addView(this.f, rwe.d(-1, -1.0f, lq7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new lk3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: f77
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    b87.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(jb2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(jb2.V).setListener(new jg4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof v77) {
                    v77 v77Var = (v77) view;
                    if (v77Var.a == 0) {
                        v77Var.k();
                        break;
                    }
                }
                i2++;
            }
            ms1 ms1Var = (ms1) this;
            cv1 cv1Var = ms1Var.I;
            ru1 ru1Var = null;
            cv1Var.eb = null;
            cv1Var.o5();
            e77 e77Var = cv1Var.x5;
            if (e77Var != null) {
                ru1 ru1Var2 = cv1Var.D5;
                if (ru1Var2 == null) {
                    ru1Var2 = e77Var.d;
                    cv1Var.D5 = ru1Var2;
                }
                ru1 ru1Var3 = e77Var.d;
                if (ru1Var3 == null) {
                    cv1Var.D5 = null;
                } else {
                    ru1Var = ru1Var2;
                }
                if (ru1Var != null && ru1Var.m && ru1Var3 != null && ru1Var3.m) {
                    boolean z2 = true;
                    if (!ru1Var3.g) {
                        if (!ru1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(ru1Var3.i);
                        }
                        if (z2) {
                            ru1 ru1Var4 = cv1Var.x5.d;
                            cv1Var.D5 = ru1Var4;
                            ru1Var4.f = false;
                            if (cv1Var.hc == 2) {
                                cv1Var.dc(cv1Var.F5, ru1Var4);
                            }
                        }
                    }
                }
                ru1 ru1Var5 = cv1Var.D5;
                if (ru1Var5 != null) {
                    ru1Var5.f = false;
                    e77 e77Var2 = cv1Var.x5;
                    ru1Var5.b = e77Var2.e;
                    ru1Var5.c = e77Var2.f;
                    ru1Var5.f();
                    if (cv1Var.hc == 2) {
                        cv1Var.dc(cv1Var.F5, cv1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    c77 c77Var = cv1Var.x5.b;
                    if (c77Var != null) {
                        c77Var.b(arrayList);
                    }
                    cv1Var.C6();
                }
            }
            if (cv1Var.Tb && z) {
                hl.e3(new ls1(ms1Var, b), 50L);
                cv1Var.Tb = false;
            }
            Activity parentActivity = cv1Var.getParentActivity();
            i = ((e) cv1Var).classGuid;
            hl.W2(parentActivity, i);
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
                v77 v77Var = (v77) view;
                if (v77Var.a == 1) {
                    v77Var.i();
                }
            }
            i++;
        }
    }
}
