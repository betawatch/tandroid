// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ic9 extends ny0 {
    public static final /* synthetic */ int u1 = 0;
    public final lr1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public fc9 t1;

    public ic9(boolean z, Context context, ave aveVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, aveVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = eve.b5;
        paint.setColor(eve.u0(i, aveVar));
        G(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new ec9(this, context);
        lr1 lr1Var = new lr1((byte) 8, context, this);
        this.k1 = lr1Var;
        int i2 = this.v0;
        lr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(lr1Var, f2i.e(-1, -1, jq7.D1));
        lr1Var.setAdapter(new qo0((byte) 6, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                F0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(int i, Context context, d41 d41Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), d41Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(ku1 ku1Var, n57 n57Var) {
        int currentAccount = ku1Var.getCurrentAccount();
        Activity parentActivity = ku1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        z0(currentAccount, parentActivity, n57.E0(n57Var.k), false, n57.q3(n57Var.k), new ArrayList(Collections.singleton(Integer.valueOf(n57.q3(n57Var.k) ? n57Var.T0() : n57Var.j1()))), d41.b0(ku1Var), ku1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(ku1 ku1Var, n57 n57Var, ave aveVar) {
        if (ku1Var != null) {
            int currentAccount = ku1Var.getCurrentAccount();
            Activity parentActivity = ku1Var.getParentActivity();
            long a = ku1Var.a();
            if (parentActivity == null) {
                return;
            }
            fee feeVar = new fee();
            byte[] bArr = n57Var.R0;
            feeVar.random_id = bArr;
            feeVar.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(feeVar, new dt0(parentActivity, aveVar, a, bArr, ku1Var, n57Var, currentAccount));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final d41 d41Var, final ave aveVar, byte[] bArr, String str, final xjf xjfVar) {
        wde wdeVar;
        if (context != null) {
            byte b = 0;
            final boolean[] zArr = {false};
            if (z) {
                ane aneVar = new ane();
                aneVar.peer = rd7.w1(i).n1(j);
                aneVar.id.addAll(arrayList);
                aneVar.option = bArr;
                aneVar.message = TextUtils.isEmpty(str) ? "" : str;
                wdeVar = aneVar;
            } else if (z2) {
                c6e c6eVar = new c6e();
                c6eVar.peer = rd7.w1(i).n1(j);
                if (!arrayList.isEmpty()) {
                    c6eVar.id = ((Integer) arrayList.get(0)).intValue();
                }
                c6eVar.message = TextUtils.isEmpty(str) ? "" : str;
                c6eVar.option = bArr;
                wdeVar = c6eVar;
            } else {
                wde wdeVar2 = new wde();
                wdeVar2.peer = rd7.w1(i).n1(j);
                wdeVar2.id.addAll(arrayList);
                wdeVar2.option = bArr;
                wdeVar2.message = TextUtils.isEmpty(str) ? "" : str;
                wdeVar = wdeVar2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(wdeVar, new mc(b), new qjf() { // from class: dc9
                @Override // qjf
                public final void a(Object obj, Object obj2) {
                    arc arcVar = (arc) obj;
                    boolean z3 = arcVar instanceof crc;
                    boolean[] zArr2 = zArr;
                    xjf xjfVar2 = xjfVar;
                    if (!z3 && !(arcVar instanceof brc)) {
                        pm.i3(new zb9((byte) 1, xjfVar2, zArr2), 200L);
                        return;
                    }
                    ic9 ic9Var = new ic9(false, context, aveVar, j, z, z2, arrayList, null);
                    if (z3) {
                        ic9Var.E0((crc) arcVar);
                    } else if (arcVar instanceof brc) {
                        brc brcVar = (brc) arcVar;
                        View[] viewPages = ic9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof hc9) {
                            ((hc9) view).a(0);
                            ic9Var.b.post(new u09(viewPages, brcVar, (byte) 20));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof hc9) {
                            ((hc9) view2).a(1);
                        }
                    }
                    ic9Var.t1 = new lu6(zArr2, xjfVar2, d41Var, false, (byte) 12);
                    ic9Var.m(new zb9((byte) 0, xjfVar2, zArr2));
                    ic9Var.show();
                }
            });
        }
    }

    public final void E0(crc crcVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof hc9) {
            ((hc9) view).a(0);
            this.b.post(new u09(viewPages, crcVar, (byte) 19));
        }
        View view2 = viewPages[1];
        if (view2 instanceof hc9) {
            ((hc9) view2).a(1);
        }
    }

    public final void F0(rhd rhdVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof hc9) {
            ((hc9) view).a(0);
            this.b.post(new u09(viewPages, rhdVar, (byte) 18));
        }
        View view2 = viewPages[1];
        if (view2 instanceof hc9) {
            ((hc9) view2).a(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(CharSequence charSequence, byte[] bArr, String str) {
        wde wdeVar;
        if (this.n1) {
            fee feeVar = new fee();
            feeVar.random_id = this.r1;
            feeVar.option = bArr;
            wdeVar = feeVar;
        } else {
            boolean z = this.o1;
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                ane aneVar = new ane();
                aneVar.peer = rd7.w1(this.a).n1(j);
                if (arrayList != null) {
                    aneVar.id.addAll(arrayList);
                }
                aneVar.message = str != null ? str : "";
                aneVar.option = bArr;
                wdeVar = aneVar;
            } else if (this.p1) {
                c6e c6eVar = new c6e();
                c6eVar.peer = rd7.w1(this.a).n1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    c6eVar.id = ((Integer) arrayList.get(0)).intValue();
                }
                c6eVar.message = str != null ? str : "";
                c6eVar.option = bArr;
                wdeVar = c6eVar;
            } else {
                wde wdeVar2 = new wde();
                wdeVar2.peer = rd7.w1(this.a).n1(j);
                if (arrayList != null) {
                    wdeVar2.id.addAll(arrayList);
                }
                wdeVar2.message = str != null ? str : "";
                wdeVar2.option = bArr;
                wdeVar = wdeVar2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(wdeVar, new cv0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 16));
    }

    @Override // ny0
    public final void m0() {
        int i;
        Paint paint = this.l1;
        super.m0();
        try {
            int u0 = eve.u0(eve.b5, this.K0);
            if (paint.getColor() != u0) {
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.H0 >= 0 || (i = this.I0) != this.m1 || u0 == i) {
                return;
            }
            this.I0 = u0;
            this.m1 = u0;
            u0(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        ef1 ef1Var;
        lr1 lr1Var = this.k1;
        if ((lr1Var.getCurrentView() instanceof hc9) && (ef1Var = ((hc9) lr1Var.getCurrentView()).n) != null) {
            pm.x1(ef1Var);
        }
        if (lr1Var.getCurrentPosition() > 0) {
            lr1Var.E(lr1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override // ny0
    public final boolean z() {
        if (this.k1.getCurrentView() instanceof hc9) {
            return !((hc9) r2).f.canScrollVertically(-1);
        }
        return true;
    }

    public ic9(Context context, ave aveVar, long j, byte[] bArr) {
        this(true, context, aveVar, j, false, false, null, bArr);
    }
}
