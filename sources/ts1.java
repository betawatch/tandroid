// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ts1 implements q12 {
    public final /* synthetic */ cv1 a;

    public ts1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // q12
    public final boolean E0() {
        return false;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        this.a.y6(vq0Var);
    }

    @Override // q12
    public final void V() {
        this.a.a0.U();
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
        String p = cec.p(user);
        cv1 cv1Var = this.a;
        if (cv1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        cv1Var.a0.setFieldText("@" + p + " ");
        cv1Var.a0.o1();
    }

    @Override // q12
    public final boolean o() {
        return this.a.ea();
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        g41 g41Var;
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
        cv1 cv1Var = this.a;
        if (cv1Var.getParentActivity() == null || (g41Var = cv1Var.Y1) == null) {
            return;
        }
        boolean z8 = g41Var.A1;
        y57 y57Var = g41Var.E3;
        cv1Var.H5 = y57Var;
        if (y57Var != null && (message = y57Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || g41Var.d2.getSelectedPhotos().isEmpty())) {
            g41 g41Var2 = cv1Var.Y1;
            if (g41Var2 != null) {
                g41Var2.I(i);
            }
            cv1Var.Sa(i);
            return;
        }
        g41 g41Var3 = cv1Var.Y1;
        if (g41Var3 != null && i != 8) {
            g41Var3.a(true);
        }
        HashMap<Object, Object> selectedPhotos = cv1Var.Y1.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = cv1Var.Y1.d2.getSelectedPhotosOrder();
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
                        rp6 rp6Var = (rp6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        daa daaVar = new daa();
                        daaVar.b = rp6Var.h;
                        boolean d = rp6Var.d();
                        daaVar.p = d;
                        boolean z9 = rp6Var.b;
                        if (z8 && d) {
                            daaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = rp6Var.h) == null) {
                            String str2 = rp6Var.I;
                            if (str2 != null) {
                                daaVar.c = str2;
                            }
                        } else {
                            daaVar.c = str;
                            if (!z8 && rp6Var.c()) {
                                daaVar.y = rp6Var.clone();
                            }
                        }
                        daaVar.e = rp6Var.c;
                        daaVar.f = rp6Var.g;
                        daaVar.g = rp6Var.e;
                        daaVar.o = z9;
                        daaVar.q = rp6Var.j();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        daaVar.z = rp6Var.m;
                        daaVar.A = rp6Var.P;
                        CharSequence charSequence = rp6Var.a;
                        daaVar.d = charSequence != null ? charSequence.toString() : null;
                        daaVar.i = rp6Var.n;
                        daaVar.j = rp6Var.r;
                        daaVar.h = rp6Var.x;
                        daaVar.k = rp6Var.s;
                        daaVar.r = rp6Var.L;
                        daaVar.t = eaa.h(rp6Var.a);
                        daaVar.u = rp6Var.M;
                        daaVar.w = rp6Var.N;
                        daaVar.x = !z7 && rp6Var.c();
                        arrayList2.add(daaVar);
                        rp6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    cv1Var.E6(((daa) arrayList2.get(0)).d, ((daa) arrayList2.get(0)).i);
                    z5 = ((daa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                y57 y57Var2 = cv1Var.H5;
                if (y57Var2 == null || !y57Var2.o5()) {
                    i5 = ceil;
                    i6 = i7;
                    eaa.W(cv1Var.getAccountInstance(), arrayList2, cv1Var.l6, cv1Var.F5, cv1Var.m4, null, cv1Var.D5, i == 4 || z4, z, cv1Var.H5, null, z2, i2, i3, z5, null, cv1Var.W6(), j, z3, j2, cv1Var.j7(), cv1Var.y5, null, false);
                } else {
                    i87 i87Var = cv1Var.y5;
                    if (i87Var == null) {
                        i87Var = i87.b(cv1Var.H5.k.suggested_post);
                    }
                    i87 i87Var2 = i87Var;
                    k5 accountInstance = cv1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = cv1Var.l6;
                    y57 y57Var3 = cv1Var.H5;
                    int i12 = i7;
                    y57 y57Var4 = cv1Var.m4;
                    ru1 ru1Var = cv1Var.D5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    eaa.W(accountInstance, arrayList, j3, y57Var3, y57Var4, null, ru1Var, z6, z, null, null, z2, i2, i3, z5, null, cv1Var.W6(), j, z3, j2, cv1Var.j7(), i87Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            cv1Var.D4();
            cv1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = cv1Var.h4;
            if (i13 == -1) {
                cv1Var.h4 = i4;
                i13 = i4;
            }
            cv1Var.h4 = hashMap.size() + i13;
            cv1Var.ld(true);
        }
    }

    @Override // q12
    public final void R() {
    }

    @Override // q12
    public final void e0(Object obj) {
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
