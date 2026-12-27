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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class a66 extends lfe implements m28 {
    public final dv6 M1;
    public final z56 N1;
    public final le O1;
    public final w56 P1;
    public int Q1;
    public int R1;
    public int S1;
    public int T1;
    public int U1;
    public int V1;
    public AnimatorSet W1;
    public final ArrayList X1;
    public final dv6 Y1;
    public boolean Z1;
    public float a2;
    public ValueAnimator b2;
    public ap5 c2;
    public int d2;
    public no5 e2;
    public tx3 f2;
    public ArrayList g2;
    public int h2;
    public final float i2;
    public final e j2;
    public final h6 k2;
    public int l2;
    public final py4 m2;
    public int n2;
    public final long o2;
    public boolean p2;
    public float q2;
    public boolean r2;
    public TLRPC.TL_chatInviteExported s2;

    public a66(Context context, int i, dv6 dv6Var, long j, e eVar, bqd bqdVar) {
        super(i, bqdVar, context);
        this.X1 = new ArrayList();
        this.Y1 = new dv6();
        this.a2 = 0.0f;
        this.k2 = new h6(this, (byte) 7);
        this.M1 = dv6Var;
        this.z1 = false;
        this.j2 = eVar;
        this.o2 = j;
        D();
        this.u1.O.setHint(oo6.M0(2131745332, null));
        this.i2 = ViewConfiguration.get(context).getScaledTouchSlop();
        w56 w56Var = new w56(this);
        this.P1 = w56Var;
        this.n1 = w56Var;
        uca ucaVar = this.m1;
        u56 u56Var = new u56(this);
        this.o1 = u56Var;
        ucaVar.setAdapter(u56Var);
        this.s1.e(false, false);
        this.s1.setVisibility(8);
        ArrayList arrayList = a03.r(i).i0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TLRPC.User b2 = wp7.w1(this.a).b2(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i2)).user_id));
            if (b2 != null && !b2.self && !b2.deleted) {
                this.X1.add(b2);
            }
        }
        z56 z56Var = new z56(this, context);
        this.N1 = z56Var;
        this.m1.setOnItemClickListener(new mj1(this, j, eVar, dv6Var, context));
        uca ucaVar2 = this.m1;
        t56 t56Var = new t56();
        t56Var.o = c93.f;
        t56Var.e = (short) 150;
        t56Var.c = (short) 150;
        t56Var.d = (short) 150;
        this.g0 = false;
        ucaVar2.setItemAnimator(t56Var);
        K0();
        le leVar = new le(this, context, (byte) 3);
        this.O1 = leVar;
        leVar.setVisibility(8);
        leVar.setClipChildren(false);
        leVar.addView(z56Var);
        this.b.addView(leVar);
        py4 py4Var = new py4(bqdVar, context, false);
        this.m2 = py4Var;
        py4Var.setImageResource(R.drawable.floating_check);
        py4Var.setOnClickListener(new xh(this, context, j, (byte) 4));
        py4Var.e(false, false);
        py4Var.setContentDescription(oo6.M0(2131747819, null));
        this.b.addView(py4Var, py4.b());
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).topMargin = an.M(20.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).leftMargin = an.M(4.0f);
        ((ViewGroup.MarginLayoutParams) this.s1.getLayoutParams()).rightMargin = an.M(4.0f);
    }

    @Override // lfe
    public final void A0(MotionEvent motionEvent, n7 n7Var) {
        e eVar;
        if (motionEvent.getAction() == 0) {
            this.q2 = this.w1;
            return;
        }
        if (motionEvent.getAction() != 1 || Math.abs(this.w1 - this.q2) >= this.i2 || this.p2) {
            return;
        }
        Activity X = an.X(getContext());
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
        } else {
            eVar = null;
        }
        if (eVar instanceof qx1) {
            boolean pa = ((qx1) eVar).pa();
            this.p2 = true;
            an.i3(new xe5(this, n7Var, (byte) 25), pa ? 200L : 0L);
        } else {
            this.p2 = true;
            s0(true);
            n7Var.requestFocus();
            an.h3(new r56(n7Var, (byte) 0));
        }
    }

    @Override // d01
    public final void C() {
        super.C();
        if (this.p2) {
            Activity X = an.X(getContext());
            if (X instanceof LaunchActivity) {
                LaunchActivity launchActivity = (LaunchActivity) X;
                e eVar = (e) launchActivity.O().getFragmentStack().get(launchActivity.O().getFragmentStack().size() - 1);
                if (eVar instanceof qx1) {
                    ((qx1) eVar).ta(true, true);
                }
            }
        }
    }

    @Override // lfe
    public final void C0(String str) {
        w56 w56Var = this.P1;
        if (w56Var.h != null) {
            Utilities.g.a(w56Var.h);
            w56Var.h = null;
        }
        w56Var.c.clear();
        w56Var.d.clear();
        w56Var.e.f(null, null);
        w56Var.e.g(null, true, false, false, false, 0L, false, 0, 0);
        w56Var.f();
        boolean isEmpty = TextUtils.isEmpty(str);
        uca ucaVar = w56Var.n.m1;
        if (isEmpty) {
            un9 adapter = ucaVar.getAdapter();
            a66 a66Var = w56Var.n;
            on9 on9Var = a66Var.o1;
            if (adapter != on9Var) {
                a66Var.m1.setAdapter(on9Var);
                return;
            }
            return;
        }
        un9 adapter2 = ucaVar.getAdapter();
        a66 a66Var2 = w56Var.n;
        on9 on9Var2 = a66Var2.n1;
        if (adapter2 != on9Var2) {
            a66Var2.m1.setAdapter(on9Var2);
        }
        w56Var.n.s1.e(true, false);
        iv3 iv3Var = Utilities.g;
        v56 v56Var = new v56(w56Var, str, (byte) 0);
        w56Var.h = v56Var;
        iv3Var.c(v56Var, 300L);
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
                ofFloat.addUpdateListener(new fh4((Object) this, (byte) 25));
                this.b2.addListener(new op4(b, this, z3));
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
            wp7 w1 = wp7.w1(this.a);
            long j = this.o2;
            TLRPC.Chat O0 = w1.O0(Long.valueOf(j));
            TLRPC.ChatFull P0 = wp7.w1(this.a).P0(j);
            if ((O0 == null || TextUtils.isEmpty(xg2.K(O0, false))) && (P0 == null || P0.exported_invite == null)) {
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

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r && this.f2 != null && this.g2.isEmpty()) {
            this.g2 = new ArrayList(wp7.w1(this.a).I);
            this.o1.f();
        }
    }

    @Override // lfe, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        q28.f(this.a).n(this, q28.r);
    }

    @Override // lfe
    public final jfe z0(Context context) {
        return new s56(this, context);
    }
}
