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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class rb7 extends FrameLayout {
    public final va7 E;
    public final ArrayList F;
    public final nb7 G;
    public final sm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final kw1 c;
    public final ta7 d;
    public final pb7 e;
    public final wa7 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public rb7(Context context, kw1 kw1Var, sm0 sm0Var, ta7 ta7Var, TLRPC.User user, TLRPC.Chat chat, int i, nb7 nb7Var, int i2, final boolean z) {
        super(context);
        this.E = new va7(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = kw1Var;
        this.x = i;
        this.H = sm0Var;
        this.n = user;
        this.r = chat;
        this.d = ta7Var;
        this.G = nb7Var;
        this.f = new wa7(this, context, nb7Var);
        pb7 pb7Var = new pb7(context, nb7Var);
        this.e = pb7Var;
        qm0 c = sm0Var.c(pb7Var, null, false);
        c.q(v2e.k(nb7Var));
        c.T.e = true;
        c.r(bm.M(8.0f));
        c.s(bm.M(16.0f));
        pb7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && ta7Var.a != null) {
                this.e.a(0, kh6.M0(2131748282, null));
            } else if (i4 != 1 || ta7Var.b == null || z) {
                if (i4 == 2 && ta7Var.c != null && !z) {
                    this.e.a(2, kh6.M0(2131748285, null));
                }
            } else {
                this.e.a(1, kh6.M0(2131748286, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new xa7(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, k1f.e(-1, 66, 87));
        addView(this.f, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new gm3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: ua7
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    rb7.this.a(true);
                }
                return true;
            }
        });
        this.s = true;
        setAlpha(0.0f);
        setScaleX(0.95f);
        setScaleY(0.95f);
        animate().alpha(1.0f).scaleX(1.0f).setDuration(250L).setInterpolator(zc2.V).scaleY(1.0f);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(zc2.V).setListener(new si4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof lb7) {
                    lb7 lb7Var = (lb7) view;
                    if (lb7Var.a == 0) {
                        lb7Var.k();
                        break;
                    }
                }
                i2++;
            }
            ut1 ut1Var = (ut1) this;
            kw1 kw1Var = ut1Var.I;
            zv1 zv1Var = null;
            kw1Var.eb = null;
            kw1Var.p5();
            ta7 ta7Var = kw1Var.x5;
            if (ta7Var != null) {
                zv1 zv1Var2 = kw1Var.D5;
                if (zv1Var2 == null) {
                    zv1Var2 = ta7Var.d;
                    kw1Var.D5 = zv1Var2;
                }
                zv1 zv1Var3 = ta7Var.d;
                if (zv1Var3 == null) {
                    kw1Var.D5 = null;
                } else {
                    zv1Var = zv1Var2;
                }
                if (zv1Var != null && zv1Var.m && zv1Var3 != null && zv1Var3.m) {
                    boolean z2 = true;
                    if (!zv1Var3.g) {
                        if (!zv1Var3.h) {
                            z2 = true ^ TextUtils.isEmpty(zv1Var3.i);
                        }
                        if (z2) {
                            zv1 zv1Var4 = kw1Var.x5.d;
                            kw1Var.D5 = zv1Var4;
                            zv1Var4.f = false;
                            if (kw1Var.mc == 2) {
                                kw1Var.fc(kw1Var.F5, zv1Var4);
                            }
                        }
                    }
                }
                zv1 zv1Var5 = kw1Var.D5;
                if (zv1Var5 != null) {
                    zv1Var5.f = false;
                    ta7 ta7Var2 = kw1Var.x5;
                    zv1Var5.b = ta7Var2.e;
                    zv1Var5.c = ta7Var2.f;
                    zv1Var5.f();
                    if (kw1Var.mc == 2) {
                        kw1Var.fc(kw1Var.F5, kw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    ra7 ra7Var = kw1Var.x5.b;
                    if (ra7Var != null) {
                        ra7Var.b(arrayList);
                    }
                    kw1Var.D6();
                }
            }
            if (kw1Var.Yb && z) {
                bm.g3(new tt1(ut1Var, b), 50L);
                kw1Var.Yb = false;
            }
            Activity parentActivity = kw1Var.getParentActivity();
            i = ((e) kw1Var).classGuid;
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
                lb7 lb7Var = (lb7) view;
                if (lb7Var.a == 1) {
                    lb7Var.i();
                }
            }
            i++;
        }
    }
}
