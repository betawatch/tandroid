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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class hd7 extends FrameLayout {
    public final gx3 E;
    public final ArrayList F;
    public final dd7 G;
    public final sm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final zv1 c;
    public final jc7 d;
    public final fd7 e;
    public final lc7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public hd7(Context context, zv1 zv1Var, sm0 sm0Var, jc7 jc7Var, TLRPC.User user, TLRPC.Chat chat, int i, dd7 dd7Var, int i2, final boolean z) {
        super(context);
        byte b = 29;
        this.E = new gx3(this, b);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = zv1Var;
        this.x = i;
        this.H = sm0Var;
        this.n = user;
        this.r = chat;
        this.d = jc7Var;
        this.G = dd7Var;
        this.f = new lc7(this, context, dd7Var);
        fd7 fd7Var = new fd7(context, dd7Var);
        this.e = fd7Var;
        qm0 c = sm0Var.c(fd7Var, null, false);
        c.q(v7e.k(dd7Var));
        c.S.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        fd7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && jc7Var.a != null) {
                this.e.a(0, wi6.M0(2131748216, null));
            } else if (i4 != 1 || jc7Var.b == null || z) {
                if (i4 == 2 && jc7Var.c != null && !z) {
                    this.e.a(2, wi6.M0(2131748219, null));
                }
            } else {
                this.e.a(1, wi6.M0(2131748220, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new mc7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, o6f.e(-1, 66, 87));
        addView(this.f, o6f.d(-1, -1.0f, xw7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new zh3(this, b));
        setOnTouchListener(new View.OnTouchListener() { // from class: kc7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    hd7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(bd2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(bd2.V).setListener(new xk4((byte) 12, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof bd7) {
                    bd7 bd7Var = (bd7) view;
                    if (bd7Var.a == 0) {
                        bd7Var.k();
                        break;
                    }
                }
                i2++;
            }
            kt1 kt1Var = (kt1) this;
            zv1 zv1Var = kt1Var.I;
            ov1 ov1Var = null;
            zv1Var.jb = null;
            zv1Var.o5();
            jc7 jc7Var = zv1Var.y5;
            byte b = 1;
            if (jc7Var != null) {
                ov1 ov1Var2 = zv1Var.E5;
                if (ov1Var2 == null) {
                    ov1Var2 = jc7Var.d;
                    zv1Var.E5 = ov1Var2;
                }
                ov1 ov1Var3 = jc7Var.d;
                if (ov1Var3 == null) {
                    zv1Var.E5 = null;
                } else {
                    ov1Var = ov1Var2;
                }
                if (ov1Var != null && ov1Var.m && ov1Var3 != null && ov1Var3.m) {
                    if (!ov1Var3.g) {
                        if (!ov1Var3.h) {
                            z2 = !TextUtils.isEmpty(ov1Var3.i);
                        }
                    }
                    if (z2) {
                        ov1 ov1Var4 = zv1Var.y5.d;
                        zv1Var.E5 = ov1Var4;
                        ov1Var4.f = false;
                        if (zv1Var.sc == 2) {
                            zv1Var.gc(zv1Var.G5, ov1Var4);
                        }
                    }
                }
                ov1 ov1Var5 = zv1Var.E5;
                if (ov1Var5 != null) {
                    ov1Var5.f = false;
                    jc7 jc7Var2 = zv1Var.y5;
                    ov1Var5.b = jc7Var2.e;
                    ov1Var5.c = jc7Var2.f;
                    ov1Var5.f();
                    if (zv1Var.sc == 2) {
                        zv1Var.gc(zv1Var.G5, zv1Var.E5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    hc7 hc7Var = zv1Var.y5.b;
                    if (hc7Var != null) {
                        hc7Var.b(arrayList);
                    }
                    zv1Var.C6();
                }
            }
            if (zv1Var.ec && z) {
                bm.h3(new jt1(kt1Var, b), 50L);
                zv1Var.ec = false;
            }
            Activity parentActivity = zv1Var.getParentActivity();
            i = ((e) zv1Var).classGuid;
            bm.Z2(parentActivity, i);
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
                bd7 bd7Var = (bd7) view;
                if (bd7Var.a == 1) {
                    bd7Var.i();
                }
            }
            i++;
        }
    }
}
