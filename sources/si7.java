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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class si7 extends FrameLayout {
    public final x04 H;
    public final ArrayList I;
    public final oi7 J;
    public final jo0 K;
    public TLRPC.Peer a;
    public final boolean b;
    public final wx1 c;
    public final uh7 d;
    public final qi7 e;
    public final wh7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public si7(Context context, wx1 wx1Var, jo0 jo0Var, uh7 uh7Var, TLRPC.User user, TLRPC.Chat chat, int i, oi7 oi7Var, int i2, final boolean z) {
        super(context);
        byte b = 29;
        this.H = new x04(this, b);
        this.I = new ArrayList(10);
        this.b = z;
        this.c = wx1Var;
        this.x = i;
        this.K = jo0Var;
        this.n = user;
        this.r = chat;
        this.d = uh7Var;
        this.J = oi7Var;
        this.f = new wh7(this, context, oi7Var);
        qi7 qi7Var = new qi7(context, oi7Var);
        this.e = qi7Var;
        ho0 c = jo0Var.c(qi7Var, null, false);
        c.q(che.k(oi7Var));
        c.V.e = true;
        c.r(cn.M(8.0f));
        c.s(cn.M(16.0f));
        qi7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && uh7Var.a != null) {
                this.e.a(0, uo6.M0(2131748186, null));
            } else if (i4 != 1 || uh7Var.b == null || z) {
                if (i4 == 2 && uh7Var.c != null && !z) {
                    this.e.a(2, uo6.M0(2131748189, null));
                }
            } else {
                this.e.a(1, uo6.M0(2131748190, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new xh7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, eff.e(-1, 66, 87));
        addView(this.f, eff.d(-1, -1.0f, v28.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new jq3(this, b));
        setOnTouchListener(new View.OnTouchListener() { // from class: vh7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    si7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(ff2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(ff2.V).setListener(new wp4((byte) 12, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof mi7) {
                    mi7 mi7Var = (mi7) view;
                    if (mi7Var.a == 0) {
                        mi7Var.k();
                        break;
                    }
                }
                i2++;
            }
            fv1 fv1Var = (fv1) this;
            wx1 wx1Var = fv1Var.L;
            lx1 lx1Var = null;
            wx1Var.nb = null;
            wx1Var.v5();
            uh7 uh7Var = wx1Var.B5;
            byte b = 1;
            if (uh7Var != null) {
                lx1 lx1Var2 = wx1Var.H5;
                if (lx1Var2 == null) {
                    lx1Var2 = uh7Var.d;
                    wx1Var.H5 = lx1Var2;
                }
                lx1 lx1Var3 = uh7Var.d;
                if (lx1Var3 == null) {
                    wx1Var.H5 = null;
                } else {
                    lx1Var = lx1Var2;
                }
                if (lx1Var != null && lx1Var.m && lx1Var3 != null && lx1Var3.m) {
                    if (!lx1Var3.g) {
                        if (!lx1Var3.h) {
                            z2 = !TextUtils.isEmpty(lx1Var3.i);
                        }
                    }
                    if (z2) {
                        lx1 lx1Var4 = wx1Var.B5.d;
                        wx1Var.H5 = lx1Var4;
                        lx1Var4.f = false;
                        if (wx1Var.vc == 2) {
                            wx1Var.qc(wx1Var.J5, lx1Var4);
                        }
                    }
                }
                lx1 lx1Var5 = wx1Var.H5;
                if (lx1Var5 != null) {
                    lx1Var5.f = false;
                    uh7 uh7Var2 = wx1Var.B5;
                    lx1Var5.b = uh7Var2.e;
                    lx1Var5.c = uh7Var2.f;
                    lx1Var5.f();
                    if (wx1Var.vc == 2) {
                        wx1Var.qc(wx1Var.J5, wx1Var.H5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    sh7 sh7Var = wx1Var.B5.b;
                    if (sh7Var != null) {
                        sh7Var.b(arrayList);
                    }
                    wx1Var.K6();
                }
            }
            if (wx1Var.hc && z) {
                cn.h3(new ev1(fv1Var, b), 50L);
                wx1Var.hc = false;
            }
            Activity parentActivity = wx1Var.getParentActivity();
            i = ((e) wx1Var).classGuid;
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
                mi7 mi7Var = (mi7) view;
                if (mi7Var.a == 1) {
                    mi7Var.i();
                }
            }
            i++;
        }
    }
}
