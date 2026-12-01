// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ft1 implements d22 {
    public final /* synthetic */ ov1 a;

    public ft1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // d22
    public final void b0() {
        this.a.a0.V();
    }

    @Override // d22
    public final void p(p1 p1Var) {
        this.a.y6(p1Var);
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
        String p = ogc.p(user);
        ov1 ov1Var = this.a;
        if (ov1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        ov1Var.a0.setFieldText("@" + p + " ");
        ov1Var.a0.o1();
    }

    @Override // d22
    public final boolean x() {
        return this.a.da();
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        r41 r41Var;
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
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() == null || (r41Var = ov1Var.Y1) == null) {
            return;
        }
        boolean z8 = r41Var.H0;
        a87 a87Var = r41Var.L2;
        ov1Var.H5 = a87Var;
        if (a87Var != null && (message = a87Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || r41Var.p1.getSelectedPhotos().isEmpty())) {
            r41 r41Var2 = ov1Var.Y1;
            if (r41Var2 != null) {
                r41Var2.Y(i);
            }
            ov1Var.Ra(i);
            return;
        }
        r41 r41Var3 = ov1Var.Y1;
        if (r41Var3 != null && i != 8) {
            r41Var3.W(true);
        }
        HashMap<Object, Object> selectedPhotos = ov1Var.Y1.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ov1Var.Y1.p1.getSelectedPhotosOrder();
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
                        sr6 sr6Var = (sr6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        mca mcaVar = new mca();
                        mcaVar.b = sr6Var.h;
                        boolean d = sr6Var.d();
                        mcaVar.p = d;
                        boolean z9 = sr6Var.b;
                        if (z8 && d) {
                            mcaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = sr6Var.h) == null) {
                            String str2 = sr6Var.I;
                            if (str2 != null) {
                                mcaVar.c = str2;
                            }
                        } else {
                            mcaVar.c = str;
                            if (!z8 && sr6Var.c()) {
                                mcaVar.y = sr6Var.clone();
                            }
                        }
                        mcaVar.e = sr6Var.c;
                        mcaVar.f = sr6Var.g;
                        mcaVar.g = sr6Var.e;
                        mcaVar.o = z9;
                        mcaVar.q = sr6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        mcaVar.z = sr6Var.m;
                        mcaVar.A = sr6Var.P;
                        CharSequence charSequence = sr6Var.a;
                        mcaVar.d = charSequence != null ? charSequence.toString() : null;
                        mcaVar.i = sr6Var.n;
                        mcaVar.j = sr6Var.r;
                        mcaVar.h = sr6Var.x;
                        mcaVar.k = sr6Var.s;
                        mcaVar.r = sr6Var.L;
                        mcaVar.t = nca.h(sr6Var.a);
                        mcaVar.u = sr6Var.M;
                        mcaVar.w = sr6Var.N;
                        mcaVar.x = !z7 && sr6Var.c();
                        arrayList2.add(mcaVar);
                        sr6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    ov1Var.E6(((mca) arrayList2.get(0)).d, ((mca) arrayList2.get(0)).i);
                    z5 = ((mca) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                a87 a87Var2 = ov1Var.H5;
                if (a87Var2 == null || !a87Var2.o5()) {
                    i5 = ceil;
                    i6 = i7;
                    nca.W(ov1Var.getAccountInstance(), arrayList2, ov1Var.l6, ov1Var.F5, ov1Var.m4, null, ov1Var.D5, i == 4 || z4, z, ov1Var.H5, null, z2, i2, i3, z5, null, ov1Var.W6(), j, z3, j2, ov1Var.i7(), ov1Var.y5, null, false);
                } else {
                    la7 la7Var = ov1Var.y5;
                    if (la7Var == null) {
                        la7Var = la7.b(ov1Var.H5.k.suggested_post);
                    }
                    la7 la7Var2 = la7Var;
                    k5 accountInstance = ov1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = ov1Var.l6;
                    a87 a87Var3 = ov1Var.H5;
                    int i12 = i7;
                    a87 a87Var4 = ov1Var.m4;
                    dv1 dv1Var = ov1Var.D5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    nca.W(accountInstance, arrayList, j3, a87Var3, a87Var4, null, dv1Var, z6, z, null, null, z2, i2, i3, z5, null, ov1Var.W6(), j, z3, j2, ov1Var.i7(), la7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            ov1Var.D4();
            ov1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = ov1Var.h4;
            if (i13 == -1) {
                ov1Var.h4 = i4;
                i13 = i4;
            }
            ov1Var.h4 = hashMap.size() + i13;
            ov1Var.kd(true);
        }
    }

    @Override // d22
    public final void L() {
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
