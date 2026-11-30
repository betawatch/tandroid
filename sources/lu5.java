// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class lu5 extends oec implements ap7 {
    public final ej6 N1;
    public final ku5 O1;
    public final xc P1;
    public final hu5 Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public int W1;
    public AnimatorSet X1;
    public final ArrayList Y1;
    public final ej6 Z1;
    public boolean a2;
    public float b2;
    public ValueAnimator c2;
    public xd5 d2;
    public int e2;
    public jd5 f2;
    public ou3 g2;
    public ArrayList h2;
    public int i2;
    public final float j2;
    public final e k2;
    public final g6 l2;
    public int m2;
    public final wq4 n2;
    public int o2;
    public final long p2;
    public boolean q2;
    public float r2;
    public boolean s2;
    public TLRPC.TL_chatInviteExported t2;

    public lu5(Context context, int i, ej6 ej6Var, long j, e eVar, kqb kqbVar) {
        super(i, kqbVar, context);
        this.Y1 = new ArrayList();
        this.Z1 = new ej6();
        this.b2 = 0.0f;
        this.l2 = new g6(this, (byte) 7);
        this.N1 = ej6Var;
        this.A1 = false;
        this.k2 = eVar;
        this.p2 = j;
        J();
        this.v1.L.setHint(sc6.M0(2131745490, null));
        this.j2 = ViewConfiguration.get(context).getScaledTouchSlop();
        hu5 hu5Var = new hu5(this);
        this.Q1 = hu5Var;
        this.o1 = hu5Var;
        ry9 ry9Var = this.n1;
        fu5 fu5Var = new fu5(this);
        this.p1 = fu5Var;
        ry9Var.setAdapter(fu5Var);
        this.t1.e(false, false);
        this.t1.setVisibility(8);
        ArrayList arrayList = uv2.r(i).f0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (X1 != null && !X1.self && !X1.deleted) {
                this.Y1.add(X1);
            }
        }
        ku5 ku5Var = new ku5(this, context);
        this.O1 = ku5Var;
        this.n1.setOnItemClickListener(new rg1(this, j, eVar, ej6Var, context));
        ry9 ry9Var2 = this.n1;
        eu5 eu5Var = new eu5();
        eu5Var.o = t43.f;
        eu5Var.e = (short) 150;
        eu5Var.c = (short) 150;
        eu5Var.d = (short) 150;
        this.f0 = false;
        ry9Var2.setItemAnimator(eu5Var);
        P0();
        xc xcVar = new xc(this, context, (byte) 3);
        this.P1 = xcVar;
        xcVar.setVisibility(8);
        xcVar.setClipChildren(false);
        xcVar.addView(ku5Var);
        this.b.addView(xcVar);
        wq4 wq4Var = new wq4(kqbVar, context, false);
        this.n2 = wq4Var;
        wq4Var.setImageResource(R.drawable.floating_check);
        wq4Var.setOnClickListener(new cg(this, context, j, (byte) 4));
        wq4Var.e(false, false);
        wq4Var.setContentDescription(sc6.M0(2131747973, null));
        this.b.addView(wq4Var, wq4.b());
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).topMargin = gl.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).leftMargin = gl.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.t1.getLayoutParams()).rightMargin = gl.M(4.0f);
    }

    @Override // oec
    public final mec E0(Context context) {
        return new du5(this, context);
    }

    @Override // oec
    public final void F0(MotionEvent motionEvent, l7 l7Var) {
        e eVar;
        if (motionEvent.getAction() == 0) {
            this.r2 = this.x1;
            return;
        }
        if (motionEvent.getAction() != 1 || Math.abs(this.x1 - this.r2) >= this.j2 || this.q2) {
            return;
        }
        Activity X = gl.X(getContext());
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        if (eVar instanceof cv1) {
            boolean ea = ((cv1) eVar).ea();
            this.q2 = true;
            gl.e3(new sh5(this, l7Var, (byte) 12), ea ? 200L : 0L);
        } else {
            this.q2 = true;
            w0(true);
            l7Var.requestFocus();
            gl.d3(new cu5(l7Var, (byte) 0));
        }
    }

    @Override // nx0
    public final void H() {
        super.H();
        if (this.q2) {
            Activity X = gl.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.N().getFragmentStack().get(launchActivity.N().getFragmentStack().size() - 1);
                if (eVar instanceof cv1) {
                    ((cv1) eVar).ia(true, true);
                }
            }
        }
    }

    @Override // oec
    public final void H0(String str) {
        hu5 hu5Var = this.Q1;
        if (hu5Var.h != null) {
            Utilities.g.a(hu5Var.h);
            hu5Var.h = null;
        }
        hu5Var.c.clear();
        hu5Var.d.clear();
        hu5Var.e.f(null, null);
        hu5Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        hu5Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        ry9 ry9Var = hu5Var.n.n1;
        if (isEmpty) {
            r99 adapter = ry9Var.getAdapter();
            lu5 lu5Var = hu5Var.n;
            k99 k99Var = lu5Var.p1;
            if (adapter != k99Var) {
                lu5Var.n1.setAdapter(k99Var);
                return;
            }
            return;
        }
        r99 adapter2 = ry9Var.getAdapter();
        lu5 lu5Var2 = hu5Var.n;
        k99 k99Var2 = lu5Var2.o1;
        if (adapter2 != k99Var2) {
            lu5Var2.n1.setAdapter(k99Var2);
        }
        hu5Var.n.t1.e(true, false);
        dp3 dp3Var = Utilities.g;
        gu5 gu5Var = new gu5(hu5Var, str, (byte) 0);
        hu5Var.h = gu5Var;
        dp3Var.d(gu5Var, 300L);
    }

    public boolean N0() {
        return true;
    }

    public final void O0(boolean z) {
        boolean z2 = true;
        boolean z3 = this.Z1.m() > 0;
        if (this.a2 != z3) {
            ValueAnimator valueAnimator = this.c2;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.c2.cancel();
            }
            this.a2 = z3;
            xc xcVar = this.P1;
            if (z3) {
                xcVar.setVisibility(0);
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b2, z3 ? 1.0f : 0.0f);
                this.c2 = ofFloat;
                ofFloat.addUpdateListener(new zh4((Object) this, (byte) 13));
                this.c2.addListener(new dg4((byte) 9, this, z3));
                this.c2.setDuration(150L);
                this.c2.start();
            } else {
                this.b2 = z3 ? 1.0f : 0.0f;
                this.b.invalidate();
                if (!z3) {
                    xcVar.setVisibility(8);
                }
            }
            if (!this.a2 && this.g2 == null) {
                z2 = false;
            }
            this.n2.e(z2, z);
        }
    }

    public final void P0() {
        int i;
        this.S1 = -1;
        this.T1 = -1;
        this.R1 = -1;
        this.U1 = -1;
        boolean z = true;
        this.W1 = 1;
        if (this.g2 == null) {
            ce7 s1 = ce7.s1(this.a);
            long j = this.p2;
            TLRPC.Chat M0 = s1.M0(Long.valueOf(j));
            TLRPC.ChatFull N0 = ce7.s1(this.a).N0(j);
            if ((M0 == null || TextUtils.isEmpty(fd2.K(M0, false))) && (N0 == null || N0.exported_invite == null)) {
                z = N0();
            }
            if (z) {
                int i2 = this.W1;
                this.W1 = i2 + 1;
                this.R1 = i2;
            }
            ArrayList arrayList = this.Y1;
            int size = arrayList.size();
            int i3 = this.W1;
            if (size != 0) {
                this.S1 = i3;
                i = arrayList.size() + i3;
                this.W1 = i;
                this.T1 = i;
            } else {
                i = i3 + 1;
                this.W1 = i;
                this.U1 = i3;
            }
        } else {
            int size2 = this.h2.size();
            int i4 = this.W1;
            if (size2 != 0) {
                this.S1 = i4;
                i = this.h2.size() + i4;
                this.W1 = i;
                this.T1 = i;
            } else {
                i = i4 + 1;
                this.W1 = i;
                this.U1 = i4;
            }
        }
        this.W1 = i + 1;
        this.V1 = i;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.r && this.g2 != null && this.h2.isEmpty()) {
            this.h2 = new ArrayList(ce7.s1(this.a).F);
            this.p1.f();
        }
    }

    @Override // oec, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        ep7.f(this.a).n(this, ep7.r);
    }
}
