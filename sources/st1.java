// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class st1 implements q22 {
    public final /* synthetic */ bw1 a;

    public st1(bw1 bw1Var) {
        this.a = bw1Var;
    }

    @Override // q22
    public final void b0() {
        this.a.a0.V();
    }

    @Override // q22
    public final void o(p1 p1Var) {
        this.a.z6(p1Var);
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
        String p = bjc.p(user);
        bw1 bw1Var = this.a;
        if (bw1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        bw1Var.a0.setFieldText("@" + p + " ");
        bw1Var.a0.n1();
    }

    @Override // q22
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        e51 e51Var;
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
        bw1 bw1Var = this.a;
        if (bw1Var.getParentActivity() == null || (e51Var = bw1Var.Y1) == null) {
            return;
        }
        boolean z8 = e51Var.H0;
        e97 e97Var = e51Var.L2;
        bw1Var.H5 = e97Var;
        if (e97Var != null && (message = e97Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || e51Var.p1.getSelectedPhotos().isEmpty())) {
            e51 e51Var2 = bw1Var.Y1;
            if (e51Var2 != null) {
                e51Var2.Y(i);
            }
            bw1Var.Sa(i);
            return;
        }
        e51 e51Var3 = bw1Var.Y1;
        if (e51Var3 != null && i != 8) {
            e51Var3.W(true);
        }
        HashMap<Object, Object> selectedPhotos = bw1Var.Y1.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = bw1Var.Y1.p1.getSelectedPhotosOrder();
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
                        ws6 ws6Var = (ws6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        jea jeaVar = new jea();
                        jeaVar.b = ws6Var.h;
                        boolean d = ws6Var.d();
                        jeaVar.p = d;
                        boolean z9 = ws6Var.b;
                        if (z8 && d) {
                            jeaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = ws6Var.h) == null) {
                            String str2 = ws6Var.I;
                            if (str2 != null) {
                                jeaVar.c = str2;
                            }
                        } else {
                            jeaVar.c = str;
                            if (!z8 && ws6Var.c()) {
                                jeaVar.y = ws6Var.clone();
                            }
                        }
                        jeaVar.e = ws6Var.c;
                        jeaVar.f = ws6Var.g;
                        jeaVar.g = ws6Var.e;
                        jeaVar.o = z9;
                        jeaVar.q = ws6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        jeaVar.z = ws6Var.m;
                        jeaVar.A = ws6Var.P;
                        CharSequence charSequence = ws6Var.a;
                        jeaVar.d = charSequence != null ? charSequence.toString() : null;
                        jeaVar.i = ws6Var.n;
                        jeaVar.j = ws6Var.r;
                        jeaVar.h = ws6Var.x;
                        jeaVar.k = ws6Var.s;
                        jeaVar.r = ws6Var.L;
                        jeaVar.t = kea.h(ws6Var.a);
                        jeaVar.u = ws6Var.M;
                        jeaVar.w = ws6Var.N;
                        jeaVar.x = !z7 && ws6Var.c();
                        arrayList2.add(jeaVar);
                        ws6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    bw1Var.F6(((jea) arrayList2.get(0)).d, ((jea) arrayList2.get(0)).i);
                    z5 = ((jea) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                e97 e97Var2 = bw1Var.H5;
                if (e97Var2 == null || !e97Var2.q5()) {
                    i5 = ceil;
                    i6 = i7;
                    kea.W(bw1Var.getAccountInstance(), arrayList2, bw1Var.l6, bw1Var.F5, bw1Var.m4, null, bw1Var.D5, i == 4 || z4, z, bw1Var.H5, null, z2, i2, i3, z5, null, bw1Var.X6(), j, z3, j2, bw1Var.j7(), bw1Var.y5, null, false);
                } else {
                    qb7 qb7Var = bw1Var.y5;
                    if (qb7Var == null) {
                        qb7Var = qb7.b(bw1Var.H5.k.suggested_post);
                    }
                    qb7 qb7Var2 = qb7Var;
                    k5 accountInstance = bw1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = bw1Var.l6;
                    e97 e97Var3 = bw1Var.H5;
                    int i12 = i7;
                    e97 e97Var4 = bw1Var.m4;
                    qv1 qv1Var = bw1Var.D5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    kea.W(accountInstance, arrayList, j3, e97Var3, e97Var4, null, qv1Var, z6, z, null, null, z2, i2, i3, z5, null, bw1Var.X6(), j, z3, j2, bw1Var.j7(), qb7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            bw1Var.E4();
            bw1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = bw1Var.h4;
            if (i13 == -1) {
                bw1Var.h4 = i4;
                i13 = i4;
            }
            bw1Var.h4 = hashMap.size() + i13;
            bw1Var.nd(true);
        }
    }

    @Override // q22
    public final boolean x() {
        return this.a.ea();
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void L() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
