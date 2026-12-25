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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class h66 extends jwc implements r28 {
    public final jv6 M1;
    public final g66 N1;
    public final le O1;
    public final d66 P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public AnimatorSet W1;
    public final ArrayList X1;
    public final jv6 Y1;
    public boolean Z1;
    public float a2;
    public ValueAnimator b2;
    public hp5 c2;
    public int d2;
    public uo5 e2;
    public yx3 f2;
    public ArrayList g2;
    public int h2;
    public final float i2;
    public final e j2;
    public final h6 k2;
    public int l2;
    public final uy4 m2;
    public int n2;
    public final long o2;
    public boolean p2;
    public float q2;
    public boolean r2;
    public TLRPC.TL_chatInviteExported s2;

    public h66(Context context, int i, jv6 jv6Var, long j, e eVar, z6c z6cVar) {
        super(i, z6cVar, context);
        this.X1 = new ArrayList();
        this.Y1 = new jv6();
        this.a2 = 0.0f;
        this.k2 = new h6(this, (byte) 7);
        this.M1 = jv6Var;
        this.z1 = false;
        this.j2 = eVar;
        this.o2 = j;
        E();
        this.u1.O.setHint(uo6.M0(2131745332, null));
        this.i2 = ViewConfiguration.get(context).getScaledTouchSlop();
        d66 d66Var = new d66(this);
        this.P1 = d66Var;
        this.n1 = d66Var;
        bda bdaVar = this.m1;
        b66 b66Var = new b66(this);
        this.o1 = b66Var;
        bdaVar.setAdapter(b66Var);
        this.s1.e(false, false);
        this.s1.setVisibility(8);
        ArrayList arrayList = h03.r(i).i0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (b2 != null && !b2.self && !b2.deleted) {
                this.X1.add(b2);
            }
        }
        g66 g66Var = new g66(this, context);
        this.N1 = g66Var;
        this.m1.setOnItemClickListener(new rj1(this, j, eVar, jv6Var, context));
        bda bdaVar2 = this.m1;
        a66 a66Var = new a66();
        a66Var.o = k93.f;
        a66Var.e = (short) 150;
        a66Var.c = (short) 150;
        a66Var.d = (short) 150;
        this.g0 = false;
        bdaVar2.setItemAnimator(a66Var);
        K0();
        le leVar = new le(this, context, (byte) 3);
        this.O1 = leVar;
        leVar.setVisibility(8);
        leVar.setClipChildren(false);
        leVar.addView(g66Var);
        this.b.addView(leVar);
        uy4 uy4Var = new uy4(z6cVar, context, false);
        this.m2 = uy4Var;
        uy4Var.setImageResource(R.drawable.floating_check);
        uy4Var.setOnClickListener(new yh(this, context, j, (byte) 4));
        uy4Var.e(false, false);
        uy4Var.setContentDescription(uo6.M0(2131747819, null));
        this.b.addView(uy4Var, uy4.b());
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).topMargin = cn.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).leftMargin = cn.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).rightMargin = cn.M(4.0f);
    }

    @Override // jwc
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        if (motionEvent.getAction() == 0) {
            this.q2 = this.w1;
            return;
        }
        if (motionEvent.getAction() != 1 || Math.abs(this.w1 - this.q2) >= this.i2 || this.p2) {
            return;
        }
        Activity X = cn.X(getContext());
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        if (eVar instanceof wx1) {
            boolean ma = ((wx1) eVar).ma();
            this.p2 = true;
            cn.h3(new af5(this, n7Var, (byte) 25), ma ? 200L : 0L);
        } else {
            this.p2 = true;
            r0(true);
            n7Var.requestFocus();
            cn.g3(new y56(n7Var, (byte) 0));
        }
    }

    @Override // jwc
    public final void C0(String str) {
        d66 d66Var = this.P1;
        if (d66Var.h != null) {
            Utilities.g.a(d66Var.h);
            d66Var.h = null;
        }
        d66Var.c.clear();
        d66Var.d.clear();
        d66Var.e.f(null, null);
        d66Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        d66Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        bda bdaVar = d66Var.n.m1;
        if (isEmpty) {
            zn9 adapter = bdaVar.getAdapter();
            h66 h66Var = d66Var.n;
            tn9 tn9Var = h66Var.o1;
            if (adapter != tn9Var) {
                h66Var.m1.setAdapter(tn9Var);
                return;
            }
            return;
        }
        zn9 adapter2 = bdaVar.getAdapter();
        h66 h66Var2 = d66Var.n;
        tn9 tn9Var2 = h66Var2.n1;
        if (adapter2 != tn9Var2) {
            h66Var2.m1.setAdapter(tn9Var2);
        }
        d66Var.n.s1.e(true, false);
        nv3 nv3Var = Utilities.g;
        c66 c66Var = new c66(d66Var, str, (byte) 0);
        d66Var.h = c66Var;
        nv3Var.c(c66Var, 300L);
    }

    @Override // h01
    public final void D() {
        super.D();
        if (this.p2) {
            Activity X = cn.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
                if (eVar instanceof wx1) {
                    ((wx1) eVar).qa(true, true);
                }
            }
        }
    }

    public boolean I0() {
        return true;
    }

    public final void J0(boolean z) {
        boolean z2 = true;
        boolean z3 = this.Y1.m() > 0;
        if (this.Z1 != z3) {
            ValueAnimator valueAnimator = this.b2;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.b2.cancel();
            }
            this.Z1 = z3;
            le leVar = this.O1;
            if (z3) {
                leVar.setVisibility(0);
            }
            byte b = 8;
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a2, z3 ? 1.0f : 0.0f);
                this.b2 = ofFloat;
                ofFloat.addUpdateListener(new lh4((Object) this, (byte) 25));
                this.b2.addListener(new wp4(b, this, z3));
                this.b2.setDuration(150L);
                this.b2.start();
            } else {
                this.a2 = z3 ? 1.0f : 0.0f;
                this.b.invalidate();
                if (!z3) {
                    leVar.setVisibility(8);
                }
            }
            if (!this.Z1 && this.f2 == null) {
                z2 = false;
            }
            this.m2.e(z2, z);
        }
    }

    public final void K0() {
        int i;
        this.R1 = -1;
        this.S1 = -1;
        this.Q1 = -1;
        this.T1 = -1;
        boolean z = true;
        this.V1 = 1;
        if (this.f2 == null) {
            cq7 w1 = cq7.w1(this.a);
            long j = this.o2;
            TLRPC.Chat O0 = w1.O0(Long.valueOf(j));
            TLRPC.ChatFull P0 = cq7.w1(this.a).P0(j);
            if ((O0 == null || TextUtils.isEmpty(fh2.K(O0, false))) && (P0 == null || P0.exported_invite == null)) {
                z = I0();
            }
            if (z) {
                int i2 = this.V1;
                this.V1 = i2 + 1;
                this.Q1 = i2;
            }
            ArrayList arrayList = this.X1;
            int size = arrayList.size();
            int i3 = this.V1;
            if (size != 0) {
                this.R1 = i3;
                i = arrayList.size() + i3;
                this.V1 = i;
                this.S1 = i;
            } else {
                i = i3 + 1;
                this.V1 = i;
                this.T1 = i3;
            }
        } else {
            int size2 = this.g2.size();
            int i4 = this.V1;
            if (size2 != 0) {
                this.R1 = i4;
                i = this.g2.size() + i4;
                this.V1 = i;
                this.S1 = i;
            } else {
                i = i4 + 1;
                this.V1 = i;
                this.T1 = i4;
            }
        }
        this.V1 = i + 1;
        this.U1 = i;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r && this.f2 != null && this.g2.isEmpty()) {
            this.g2 = new ArrayList(cq7.w1(this.a).I);
            this.o1.f();
        }
    }

    @Override // jwc, h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        v28.f(this.a).n(this, v28.r);
    }

    @Override // jwc
    public final hwc z0(Context context) {
        return new z56(this, context);
    }
}
