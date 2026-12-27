// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gv1 implements m42 {
    public final /* synthetic */ qx1 a;

    public gv1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
        String p = nee.p(user);
        qx1 qx1Var = this.a;
        if (qx1Var.e0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        qx1Var.e0.setFieldText("@" + p + " ");
        qx1Var.e0.u1();
    }

    @Override // m42
    public final boolean I() {
        return this.a.pa();
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        y61 y61Var;
        HashMap<Object, Object> hashMap;
        int i4;
        boolean z5;
        int i5;
        int i6;
        ArrayList arrayList;
        boolean z6;
        HashMap<Object, Object> hashMap2;
        boolean z7;
        String str;
        TLRPC.Message message;
        qx1 qx1Var = this.a;
        if (qx1Var.getParentActivity() == null || (y61Var = qx1Var.c2) == null) {
            return;
        }
        boolean z8 = y61Var.K0;
        hh7 hh7Var = y61Var.O2;
        qx1Var.M5 = hh7Var;
        if (hh7Var != null && (message = hh7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || y61Var.s1.getSelectedPhotos().isEmpty())) {
            y61 y61Var2 = qx1Var.c2;
            if (y61Var2 != null) {
                y61Var2.X(i);
            }
            qx1Var.db(i);
            return;
        }
        y61 y61Var3 = qx1Var.c2;
        if (y61Var3 != null && i != 8) {
            y61Var3.V(true);
        }
        HashMap<Object, Object> selectedPhotos = qx1Var.c2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = qx1Var.c2.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            hashMap = selectedPhotos;
            i4 = 0;
        } else {
            int ceil = (int) Math.ceil(selectedPhotos.size() / 10.0f);
            int i7 = 0;
            while (i7 < ceil) {
                int i8 = i7 * 10;
                int min = Math.min(10, selectedPhotos.size() - i8);
                ArrayList arrayList2 = new ArrayList();
                int i9 = 0;
                while (i9 < min) {
                    int i10 = i8 + i9;
                    if (i10 >= selectedPhotosOrder.size()) {
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                    } else {
                        f17 f17Var = (f17) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        woa woaVar = new woa();
                        woaVar.b = f17Var.h;
                        boolean d = f17Var.d();
                        woaVar.p = d;
                        boolean z9 = f17Var.b;
                        if (z8 && d) {
                            woaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = f17Var.h) == null) {
                            String str2 = f17Var.I;
                            if (str2 != null) {
                                woaVar.c = str2;
                            }
                        } else {
                            woaVar.c = str;
                            if (!z8 && f17Var.c()) {
                                woaVar.y = f17Var.clone();
                            }
                        }
                        woaVar.e = f17Var.c;
                        woaVar.f = f17Var.g;
                        woaVar.g = f17Var.e;
                        woaVar.o = z9;
                        woaVar.q = f17Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        woaVar.z = f17Var.m;
                        woaVar.A = f17Var.P;
                        CharSequence charSequence = f17Var.a;
                        woaVar.d = charSequence != null ? charSequence.toString() : null;
                        woaVar.i = f17Var.n;
                        woaVar.j = f17Var.r;
                        woaVar.h = f17Var.x;
                        woaVar.k = f17Var.s;
                        woaVar.r = f17Var.L;
                        woaVar.t = xoa.h(f17Var.a);
                        woaVar.u = f17Var.M;
                        woaVar.w = f17Var.N;
                        woaVar.x = !z7 && f17Var.c();
                        arrayList2.add(woaVar);
                        f17Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    qx1Var.N6(((woa) arrayList2.get(0)).d, ((woa) arrayList2.get(0)).i);
                    z5 = ((woa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                hh7 hh7Var2 = qx1Var.M5;
                if (hh7Var2 == null || !hh7Var2.D5()) {
                    i5 = ceil;
                    i6 = i7;
                    xoa.W(qx1Var.getAccountInstance(), arrayList2, qx1Var.q6, qx1Var.K5, qx1Var.q4, null, qx1Var.I5, i == 4 || z4, z, qx1Var.M5, null, z2, i2, i3, z5, null, qx1Var.h7(), j, z3, j2, qx1Var.t7(), qx1Var.D5, null, false);
                } else {
                    wj7 wj7Var = qx1Var.D5;
                    if (wj7Var == null) {
                        wj7Var = wj7.b(qx1Var.M5.k.suggested_post);
                    }
                    wj7 wj7Var2 = wj7Var;
                    k5 accountInstance = qx1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = qx1Var.q6;
                    hh7 hh7Var3 = qx1Var.M5;
                    int i12 = i7;
                    hh7 hh7Var4 = qx1Var.q4;
                    fx1 fx1Var = qx1Var.I5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    xoa.W(accountInstance, arrayList, j3, hh7Var3, hh7Var4, null, fx1Var, z6, z, null, null, z2, i2, i3, z5, null, qx1Var.h7(), j, z3, j2, qx1Var.t7(), wj7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            qx1Var.K4();
            qx1Var.e0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = qx1Var.l4;
            if (i13 == -1) {
                qx1Var.l4 = i4;
                i13 = i4;
            }
            qx1Var.l4 = hashMap.size() + i13;
            qx1Var.Fd(true);
        }
    }

    @Override // m42
    public final boolean J0() {
        return false;
    }

    @Override // m42
    public final void l0() {
        this.a.e0.W();
    }

    @Override // m42
    public final void s(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override // m42
    public final void N() {
    }

    @Override // m42
    public final void y0(Object obj) {
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
