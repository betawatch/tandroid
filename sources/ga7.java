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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class ga7 extends FrameLayout {
    public final k97 E;
    public final ArrayList F;
    public final ca7 G;
    public final jm0 H;
    public TLRPC.Peer a;
    public final boolean b;
    public final bw1 c;
    public final i97 d;
    public final ea7 e;
    public final l97 f;
    public ValueAnimator h;
    public final TLRPC.User n;
    public final TLRPC.Chat r;
    public boolean s;
    public boolean w;
    public final int x;
    public boolean y;

    public ga7(Context context, bw1 bw1Var, jm0 jm0Var, i97 i97Var, TLRPC.User user, TLRPC.Chat chat, int i, ca7 ca7Var, int i2, final boolean z) {
        super(context);
        this.E = new k97(this, (byte) 0);
        this.F = new ArrayList(10);
        this.b = z;
        this.c = bw1Var;
        this.x = i;
        this.H = jm0Var;
        this.n = user;
        this.r = chat;
        this.d = i97Var;
        this.G = ca7Var;
        this.f = new l97(this, context, ca7Var);
        ea7 ea7Var = new ea7(context, ca7Var);
        this.e = ea7Var;
        hm0 c = jm0Var.c(ea7Var, null, false);
        c.q(x1e.k(ca7Var));
        c.S.e = true;
        c.r(pl.M(8.0f));
        c.s(pl.M(16.0f));
        ea7Var.setBackground(c);
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            if (i4 == 0 && i97Var.a != null) {
                this.e.a(0, ag6.M0(2131748290, null));
            } else if (i4 != 1 || i97Var.b == null || z) {
                if (i4 == 2 && i97Var.c != null && !z) {
                    this.e.a(2, ag6.M0(2131748293, null));
                }
            } else {
                this.e.a(1, ag6.M0(2131748294, null));
            }
            if (i4 == i2) {
                i3 = this.e.a.size() - 1;
            }
        }
        this.f.setAdapter(new m97(this, context));
        this.f.setPosition(i3);
        this.e.setSelectedTab(i3);
        addView(this.e, j0f.e(-1, 66, 87));
        addView(this.f, j0f.d(-1, -1.0f, rt7.D1, 0.0f, 0.0f, 0.0f, 66.0f));
        this.e.setOnTabClick(new wl3(this, (byte) 27));
        setOnTouchListener(new View.OnTouchListener() { // from class: j97
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1 && !z) {
                    ga7.this.a(true);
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
            animate().alpha(0.0f).scaleX(0.95f).scaleY(0.95f).setDuration(250L).setInterpolator(pc2.V).setListener(new ki4((byte) 13, this, z));
            int i2 = 0;
            while (true) {
                View[] viewArr = this.f.e;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view instanceof aa7) {
                    aa7 aa7Var = (aa7) view;
                    if (aa7Var.a == 0) {
                        aa7Var.k();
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
            i97 i97Var = bw1Var.x5;
            if (i97Var != null) {
                qv1 qv1Var2 = bw1Var.D5;
                if (qv1Var2 == null) {
                    qv1Var2 = i97Var.d;
                    bw1Var.D5 = qv1Var2;
                }
                qv1 qv1Var3 = i97Var.d;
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
                            if (bw1Var.mc == 2) {
                                bw1Var.ec(bw1Var.F5, qv1Var4);
                            }
                        }
                    }
                }
                qv1 qv1Var5 = bw1Var.D5;
                if (qv1Var5 != null) {
                    qv1Var5.f = false;
                    i97 i97Var2 = bw1Var.x5;
                    qv1Var5.b = i97Var2.e;
                    qv1Var5.c = i97Var2.f;
                    qv1Var5.f();
                    if (bw1Var.mc == 2) {
                        bw1Var.ec(bw1Var.F5, bw1Var.D5);
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    g97 g97Var = bw1Var.x5.b;
                    if (g97Var != null) {
                        g97Var.b(arrayList);
                    }
                    bw1Var.D6();
                }
            }
            if (bw1Var.Yb && z) {
                pl.f3(new kt1(lt1Var, b), 50L);
                bw1Var.Yb = false;
            }
            Activity parentActivity = bw1Var.getParentActivity();
            i = ((e) bw1Var).classGuid;
            pl.X2(parentActivity, i);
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
                aa7 aa7Var = (aa7) view;
                if (aa7Var.a == 1) {
                    aa7Var.i();
                }
            }
            i++;
        }
    }
}
