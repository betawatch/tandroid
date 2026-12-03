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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class u97 extends FrameLayout {
    public final y87 E;
    public final ArrayList F;
    public final q97 G;
    public final im0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final bw1 c;
    public final w87 d;
    public final s97 e;
    public final z87 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public u97(Context context, bw1 bw1Var, im0 im0Var, w87 w87Var, TLRPC.User user, TLRPC.Chat chat, int i, q97 q97Var, int i2, final boolean z) {
        super(context);
        this.E = new y87(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = bw1Var;
        this.x = i;
        this.H = im0Var;
        this.n = user;
        this.r = chat;
        this.d = w87Var;
        this.G = q97Var;
        this.f = new z87(this, context, q97Var);
        s97 s97Var = new s97(context, q97Var);
        this.e = s97Var;
        gm0 c = im0Var.c(s97Var, null, false);
        c.q(h0e.k(q97Var));
        c.S.e = true;
        c.r(ol.M(8.0f));
        c.s(ol.M(16.0f));
        s97Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && w87Var.a != null) {
                this.e.a(0, of6.M0(2131748290, null));
            } else if (i4 != 1 || w87Var.b == null || z) {
                if (i4 == 2 && w87Var.c != null && !z) {
                    this.e.a(2, of6.M0(2131748293, null));
                }
            } else {
                this.e.a(1, of6.M0(2131748294, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new a97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, sye.e(-1, 66, 87));
        addView(this.f, sye.d(-1, -1.0f, ds7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new wl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: x87
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    u97.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(pc2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(pc2.V).setListener(new zh4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof o97) {
                    o97 o97Var = (o97) view;
                    if (o97Var.a == 0) {
                        o97Var.k();
                        break;
                    }
                }
                i2++;
            }
            lt1 lt1Var = (lt1) this;
            bw1 bw1Var = lt1Var.I;
            qv1 qv1Var = null;
            bw1Var.eb = null;
            bw1Var.p5();
            w87 w87Var = bw1Var.x5;
            if (w87Var != null) {
                qv1 qv1Var2 = bw1Var.D5;
                if (qv1Var2 == null) {
                    qv1Var2 = w87Var.d;
                    bw1Var.D5 = qv1Var2;
                }
                qv1 qv1Var3 = w87Var.d;
                if (qv1Var3 == null) {
                    bw1Var.D5 = null;
                } else {
                    qv1Var = qv1Var2;
                }
                if (qv1Var != null && qv1Var.m && qv1Var3 != null && qv1Var3.m) {
                    boolean z2 = true;
                    if (!qv1Var3.g) {
                        if (!qv1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(qv1Var3.i);
                        }
                        if (z2) {
                            qv1 qv1Var4 = bw1Var.x5.d;
                            bw1Var.D5 = qv1Var4;
                            qv1Var4.f = false;
                            if (bw1Var.hc == 2) {
                                bw1Var.ec(bw1Var.F5, qv1Var4);
                            }
                        }
                    }
                }
                qv1 qv1Var5 = bw1Var.D5;
                if (qv1Var5 != null) {
                    qv1Var5.f = false;
                    w87 w87Var2 = bw1Var.x5;
                    qv1Var5.b = w87Var2.e;
                    qv1Var5.c = w87Var2.f;
                    qv1Var5.f();
                    if (bw1Var.hc == 2) {
                        bw1Var.ec(bw1Var.F5, bw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    u87 u87Var = bw1Var.x5.b;
                    if (u87Var != null) {
                        u87Var.b(arrayList);
                    }
                    bw1Var.D6();
                }
            }
            if (bw1Var.Tb && z) {
                ol.e3(new kt1(lt1Var, b), 50L);
                bw1Var.Tb = false;
            }
            Activity parentActivity = bw1Var.getParentActivity();
            i = ((e) bw1Var).classGuid;
            ol.W2(parentActivity, i);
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
                o97 o97Var = (o97) view;
                if (o97Var.a == 1) {
                    o97Var.i();
                }
            }
            i++;
        }
    }
}
