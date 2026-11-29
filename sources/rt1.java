// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rt1 implements m22 {
    public final /* synthetic */ zv1 a;

    public rt1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // m22
    public final void E0(TLRPC.User user) {
        String p = nec.p(user);
        zv1 zv1Var = this.a;
        if (zv1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        zv1Var.a0.setFieldText("@" + p + " ");
        zv1Var.a0.q1();
    }

    @Override // m22
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f51 f51Var;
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
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() == null || (f51Var = zv1Var.Y1) == null) {
            return;
        }
        boolean z8 = f51Var.A1;
        s67 s67Var = f51Var.E3;
        zv1Var.H5 = s67Var;
        if (s67Var != null && (message = s67Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || f51Var.d2.getSelectedPhotos().isEmpty())) {
            f51 f51Var2 = zv1Var.Y1;
            if (f51Var2 != null) {
                f51Var2.I(i);
            }
            zv1Var.Ta(i);
            return;
        }
        f51 f51Var3 = zv1Var.Y1;
        if (f51Var3 != null && i != 8) {
            f51Var3.a(true);
        }
        HashMap<Object, Object> selectedPhotos = zv1Var.Y1.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = zv1Var.Y1.d2.getSelectedPhotosOrder();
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
                        lq6 lq6Var = (lq6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        iaa iaaVar = new iaa();
                        iaaVar.b = lq6Var.h;
                        boolean d = lq6Var.d();
                        iaaVar.p = d;
                        boolean z9 = lq6Var.b;
                        if (z8 && d) {
                            iaaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = lq6Var.h) == null) {
                            String str2 = lq6Var.I;
                            if (str2 != null) {
                                iaaVar.c = str2;
                            }
                        } else {
                            iaaVar.c = str;
                            if (!z8 && lq6Var.c()) {
                                iaaVar.y = lq6Var.clone();
                            }
                        }
                        iaaVar.e = lq6Var.c;
                        iaaVar.f = lq6Var.g;
                        iaaVar.g = lq6Var.e;
                        iaaVar.o = z9;
                        iaaVar.q = lq6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        iaaVar.z = lq6Var.m;
                        iaaVar.A = lq6Var.P;
                        CharSequence charSequence = lq6Var.a;
                        iaaVar.d = charSequence != null ? charSequence.toString() : null;
                        iaaVar.i = lq6Var.n;
                        iaaVar.j = lq6Var.r;
                        iaaVar.h = lq6Var.x;
                        iaaVar.k = lq6Var.s;
                        iaaVar.r = lq6Var.L;
                        iaaVar.t = jaa.h(lq6Var.a);
                        iaaVar.u = lq6Var.M;
                        iaaVar.w = lq6Var.N;
                        iaaVar.x = !z7 && lq6Var.c();
                        arrayList2.add(iaaVar);
                        lq6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    zv1Var.F6(((iaa) arrayList2.get(0)).d, ((iaa) arrayList2.get(0)).i);
                    z5 = ((iaa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                s67 s67Var2 = zv1Var.H5;
                if (s67Var2 == null || !s67Var2.o5()) {
                    i5 = ceil;
                    i6 = i7;
                    jaa.W(zv1Var.getAccountInstance(), arrayList2, zv1Var.l6, zv1Var.F5, zv1Var.m4, null, zv1Var.D5, i == 4 || z4, z, zv1Var.H5, null, z2, i2, i3, z5, null, zv1Var.X6(), j, z3, j2, zv1Var.k7(), zv1Var.y5, null, false);
                } else {
                    e97 e97Var = zv1Var.y5;
                    if (e97Var == null) {
                        e97Var = e97.b(zv1Var.H5.k.suggested_post);
                    }
                    e97 e97Var2 = e97Var;
                    k5 accountInstance = zv1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = zv1Var.l6;
                    s67 s67Var3 = zv1Var.H5;
                    int i12 = i7;
                    s67 s67Var4 = zv1Var.m4;
                    ov1 ov1Var = zv1Var.D5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    jaa.W(accountInstance, arrayList, j3, s67Var3, s67Var4, null, ov1Var, z6, z, null, null, z2, i2, i3, z5, null, zv1Var.X6(), j, z3, j2, zv1Var.k7(), e97Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            zv1Var.E4();
            zv1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = zv1Var.h4;
            if (i13 == -1) {
                zv1Var.h4 = i4;
                i13 = i4;
            }
            zv1Var.h4 = hashMap.size() + i13;
            zv1Var.nd(true);
        }
    }

    @Override // m22
    public final boolean J() {
        return this.a.fa();
    }

    @Override // m22
    public final boolean O0() {
        return false;
    }

    @Override // m22
    public final void c1(vr0 vr0Var) {
        this.a.z6(vr0Var);
    }

    @Override // m22
    public final void m0() {
        this.a.a0.U();
    }

    @Override // m22
    public final void f0() {
    }

    @Override // m22
    public final void v0(Object obj) {
    }

    @Override // m22
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
