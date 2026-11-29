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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class t77 extends FrameLayout {
    public final e14 E;
    public final ArrayList F;
    public final p77 G;
    public final lm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final zv1 c;
    public final w67 d;
    public final r77 e;
    public final y67 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public t77(Context context, zv1 zv1Var, lm0 lm0Var, w67 w67Var, TLRPC.User user, TLRPC.Chat chat, int i, p77 p77Var, int i2, final boolean z) {
        super(context);
        this.E = new e14(this, (byte) 28);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = zv1Var;
        this.x = i;
        this.H = lm0Var;
        this.n = user;
        this.r = chat;
        this.d = w67Var;
        this.G = p77Var;
        this.f = new y67(this, context, p77Var);
        r77 r77Var = new r77(context, p77Var);
        this.e = r77Var;
        jm0 c = lm0Var.c(r77Var, null, false);
        c.q(swd.k(p77Var));
        c.S.e = true;
        c.r(hm.L(8.0f));
        c.s(hm.L(16.0f));
        r77Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && w67Var.a != null) {
                this.e.a(0, nd6.M0(2131748269, null));
            } else if (i4 != 1 || w67Var.b == null || z) {
                if (i4 == 2 && w67Var.c != null && !z) {
                    this.e.a(2, nd6.M0(2131748272, null));
                }
            } else {
                this.e.a(1, nd6.M0(2131748273, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new z67(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, dve.e(-1, 66, 87));
        addView(this.f, dve.d(-1, -1.0f, op7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new gl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: x67
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    t77.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(fc2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(fc2.V).setListener(new kg4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof n77) {
                    n77 n77Var = (n77) view;
                    if (n77Var.a == 0) {
                        n77Var.k();
                        break;
                    }
                }
                i2++;
            }
            kt1 kt1Var = (kt1) this;
            zv1 zv1Var = kt1Var.I;
            ov1 ov1Var = null;
            zv1Var.db = null;
            zv1Var.p5();
            w67 w67Var = zv1Var.x5;
            if (w67Var != null) {
                ov1 ov1Var2 = zv1Var.D5;
                if (ov1Var2 == null) {
                    ov1Var2 = w67Var.d;
                    zv1Var.D5 = ov1Var2;
                }
                ov1 ov1Var3 = w67Var.d;
                if (ov1Var3 == null) {
                    zv1Var.D5 = null;
                } else {
                    ov1Var = ov1Var2;
                }
                if (ov1Var != null && ov1Var.m && ov1Var3 != null && ov1Var3.m) {
                    boolean z2 = true;
                    if (!ov1Var3.g) {
                        if (!ov1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(ov1Var3.i);
                        }
                        if (z2) {
                            ov1 ov1Var4 = zv1Var.x5.d;
                            zv1Var.D5 = ov1Var4;
                            ov1Var4.f = false;
                            if (zv1Var.ec == 2) {
                                zv1Var.fc(zv1Var.F5, ov1Var4);
                            }
                        }
                    }
                }
                ov1 ov1Var5 = zv1Var.D5;
                if (ov1Var5 != null) {
                    ov1Var5.f = false;
                    w67 w67Var2 = zv1Var.x5;
                    ov1Var5.b = w67Var2.e;
                    ov1Var5.c = w67Var2.f;
                    ov1Var5.f();
                    if (zv1Var.ec == 2) {
                        zv1Var.fc(zv1Var.F5, zv1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    u67 u67Var = zv1Var.x5.b;
                    if (u67Var != null) {
                        u67Var.b(arrayList);
                    }
                    zv1Var.D6();
                }
            }
            if (zv1Var.Qb && z) {
                hm.d3(new jt1(kt1Var, b), 50L);
                zv1Var.Qb = false;
            }
            Activity parentActivity = zv1Var.getParentActivity();
            i = ((e) zv1Var).classGuid;
            hm.V2(parentActivity, i);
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
                n77 n77Var = (n77) view;
                if (n77Var.a == 1) {
                    n77Var.i();
                }
            }
            i++;
        }
    }
}
