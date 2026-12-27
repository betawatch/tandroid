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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class as9 extends d01 {
    public static final /* synthetic */ int u1 = 0;
    public final yt1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public xr9 t1;

    public as9(boolean z, Context context, bqd bqdVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, bqdVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = fqd.b5;
        paint.setColor(fqd.u0(i, bqdVar));
        G(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new wr9(this, context);
        yt1 yt1Var = new yt1((byte) 7, context, this);
        this.k1 = yt1Var;
        int i2 = this.v0;
        yt1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(yt1Var, hyg.e(-1, -1, q28.D1));
        yt1Var.setAdapter(new wp0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                F0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(int i, Context context, w51 w51Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), w51Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(qx1 qx1Var, hh7 hh7Var) {
        int currentAccount = qx1Var.getCurrentAccount();
        Activity parentActivity = qx1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        z0(currentAccount, parentActivity, hh7.E0(hh7Var.k), false, hh7.o3(hh7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(hh7.o3(hh7Var.k) ? hh7Var.T0() : hh7Var.i1()))), w51.b0(qx1Var), qx1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(qx1 qx1Var, hh7 hh7Var, bqd bqdVar) {
        if (qx1Var != null) {
            int currentAccount = qx1Var.getCurrentAccount();
            Activity parentActivity = qx1Var.getParentActivity();
            long a = qx1Var.a();
            if (parentActivity == null) {
                return;
            }
            t8d t8dVar = new t8d();
            byte[] bArr = hh7Var.R0;
            t8dVar.random_id = bArr;
            t8dVar.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(t8dVar, new pu0(parentActivity, bqdVar, a, bArr, qx1Var, hh7Var, currentAccount));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final w51 w51Var, final bqd bqdVar, byte[] bArr, String str, final ege egeVar) {
        k8d k8dVar;
        if (context != null) {
            byte b = 0;
            final boolean[] zArr = {false};
            if (z) {
                nhd nhdVar = new nhd();
                nhdVar.peer = wp7.w1(i).n1(j);
                nhdVar.id.addAll(arrayList);
                nhdVar.option = bArr;
                nhdVar.message = TextUtils.isEmpty(str) ? "" : str;
                k8dVar = nhdVar;
            } else if (z2) {
                p0d p0dVar = new p0d();
                p0dVar.peer = wp7.w1(i).n1(j);
                if (!arrayList.isEmpty()) {
                    p0dVar.id = ((Integer) arrayList.get(0)).intValue();
                }
                p0dVar.message = TextUtils.isEmpty(str) ? "" : str;
                p0dVar.option = bArr;
                k8dVar = p0dVar;
            } else {
                k8d k8dVar2 = new k8d();
                k8dVar2.peer = wp7.w1(i).n1(j);
                k8dVar2.id.addAll(arrayList);
                k8dVar2.option = bArr;
                k8dVar2.message = TextUtils.isEmpty(str) ? "" : str;
                k8dVar = k8dVar2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(k8dVar, new oc(b), new xfe() { // from class: ur9
                @Override // xfe
                public final void a(Object obj, Object obj2) {
                    f6c f6cVar = (f6c) obj;
                    boolean z3 = f6cVar instanceof h6c;
                    boolean[] zArr2 = zArr;
                    ege egeVar2 = egeVar;
                    if (!z3 && !(f6cVar instanceof g6c)) {
                        an.i3(new qr9((byte) 1, egeVar2, zArr2), 200L);
                        return;
                    }
                    as9 as9Var = new as9(false, context, bqdVar, j, z, z2, arrayList, null);
                    if (z3) {
                        as9Var.E0((h6c) f6cVar);
                    } else if (f6cVar instanceof g6c) {
                        g6c g6cVar = (g6c) f6cVar;
                        View[] viewPages = as9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof zr9) {
                            ((zr9) view).a(0);
                            as9Var.b.post(new eg9(viewPages, g6cVar, (byte) 15));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof zr9) {
                            ((zr9) view2).a(1);
                        }
                    }
                    as9Var.t1 = new sg8(zArr2, egeVar2, w51Var, false, (byte) 3);
                    as9Var.m(new qr9((byte) 0, egeVar2, zArr2));
                    as9Var.show();
                }
            });
        }
    }

    public final void E0(h6c h6cVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof zr9) {
            ((zr9) view).a(0);
            this.b.post(new eg9(viewPages, h6cVar, (byte) 14));
        }
        View view2 = viewPages[1];
        if (view2 instanceof zr9) {
            ((zr9) view2).a(1);
        }
    }

    public final void F0(lhc lhcVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof zr9) {
            ((zr9) view).a(0);
            this.b.post(new eg9(viewPages, lhcVar, (byte) 13));
        }
        View view2 = viewPages[1];
        if (view2 instanceof zr9) {
            ((zr9) view2).a(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(CharSequence charSequence, byte[] bArr, String str) {
        k8d k8dVar;
        if (this.n1) {
            t8d t8dVar = new t8d();
            t8dVar.random_id = this.r1;
            t8dVar.option = bArr;
            k8dVar = t8dVar;
        } else {
            boolean z = this.o1;
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                nhd nhdVar = new nhd();
                nhdVar.peer = wp7.w1(this.a).n1(j);
                if (arrayList != null) {
                    nhdVar.id.addAll(arrayList);
                }
                nhdVar.message = str != null ? str : "";
                nhdVar.option = bArr;
                k8dVar = nhdVar;
            } else if (this.p1) {
                p0d p0dVar = new p0d();
                p0dVar.peer = wp7.w1(this.a).n1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    p0dVar.id = ((Integer) arrayList.get(0)).intValue();
                }
                p0dVar.message = str != null ? str : "";
                p0dVar.option = bArr;
                k8dVar = p0dVar;
            } else {
                k8d k8dVar2 = new k8d();
                k8dVar2.peer = wp7.w1(this.a).n1(j);
                if (arrayList != null) {
                    k8dVar2.id.addAll(arrayList);
                }
                k8dVar2.message = str != null ? str : "";
                k8dVar2.option = bArr;
                k8dVar = k8dVar2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(k8dVar, new rw0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override // d01
    public final void m0() {
        int i;
        Paint paint = this.l1;
        super.m0();
        try {
            int u0 = fqd.u0(fqd.b5, this.K0);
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
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        gh1 gh1Var;
        yt1 yt1Var = this.k1;
        if ((yt1Var.getCurrentView() instanceof zr9) && (gh1Var = ((zr9) yt1Var.getCurrentView()).n) != null) {
            an.x1(gh1Var);
        }
        if (yt1Var.getCurrentPosition() > 0) {
            yt1Var.E(yt1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override // d01
    public final boolean z() {
        if (this.k1.getCurrentView() instanceof zr9) {
            return !((zr9) r2).f.canScrollVertically(-1);
        }
        return true;
    }

    public as9(Context context, bqd bqdVar, long j, byte[] bArr) {
        this(true, context, bqdVar, j, false, false, null, bArr);
    }
}
