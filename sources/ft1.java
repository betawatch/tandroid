// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        this.a.z6(p1Var);
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
        String p = rgc.p(user);
        ov1 ov1Var = this.a;
        if (ov1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        ov1Var.a0.setFieldText("@" + p + " ");
        ov1Var.a0.o1();
    }

    @Override // d22
    public final boolean x() {
        return this.a.ea();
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
        z77 z77Var = r41Var.L2;
        ov1Var.H5 = z77Var;
        if (z77Var != null && (message = z77Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || r41Var.p1.getSelectedPhotos().isEmpty())) {
            r41 r41Var2 = ov1Var.Y1;
            if (r41Var2 != null) {
                r41Var2.Y(i);
            }
            ov1Var.Sa(i);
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
                        rr6 rr6Var = (rr6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        nca ncaVar = new nca();
                        ncaVar.b = rr6Var.h;
                        boolean d = rr6Var.d();
                        ncaVar.p = d;
                        boolean z9 = rr6Var.b;
                        if (z8 && d) {
                            ncaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = rr6Var.h) == null) {
                            String str2 = rr6Var.I;
                            if (str2 != null) {
                                ncaVar.c = str2;
                            }
                        } else {
                            ncaVar.c = str;
                            if (!z8 && rr6Var.c()) {
                                ncaVar.y = rr6Var.clone();
                            }
                        }
                        ncaVar.e = rr6Var.c;
                        ncaVar.f = rr6Var.g;
                        ncaVar.g = rr6Var.e;
                        ncaVar.o = z9;
                        ncaVar.q = rr6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        ncaVar.z = rr6Var.m;
                        ncaVar.A = rr6Var.P;
                        CharSequence charSequence = rr6Var.a;
                        ncaVar.d = charSequence != null ? charSequence.toString() : null;
                        ncaVar.i = rr6Var.n;
                        ncaVar.j = rr6Var.r;
                        ncaVar.h = rr6Var.x;
                        ncaVar.k = rr6Var.s;
                        ncaVar.r = rr6Var.L;
                        ncaVar.t = oca.h(rr6Var.a);
                        ncaVar.u = rr6Var.M;
                        ncaVar.w = rr6Var.N;
                        ncaVar.x = !z7 && rr6Var.c();
                        arrayList2.add(ncaVar);
                        rr6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    ov1Var.F6(((nca) arrayList2.get(0)).d, ((nca) arrayList2.get(0)).i);
                    z5 = ((nca) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                z77 z77Var2 = ov1Var.H5;
                if (z77Var2 == null || !z77Var2.o5()) {
                    i5 = ceil;
                    i6 = i7;
                    oca.W(ov1Var.getAccountInstance(), arrayList2, ov1Var.l6, ov1Var.F5, ov1Var.m4, null, ov1Var.D5, i == 4 || z4, z, ov1Var.H5, null, z2, i2, i3, z5, null, ov1Var.X6(), j, z3, j2, ov1Var.j7(), ov1Var.y5, null, false);
                } else {
                    la7 la7Var = ov1Var.y5;
                    if (la7Var == null) {
                        la7Var = la7.b(ov1Var.H5.k.suggested_post);
                    }
                    la7 la7Var2 = la7Var;
                    k5 accountInstance = ov1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = ov1Var.l6;
                    z77 z77Var3 = ov1Var.H5;
                    int i12 = i7;
                    z77 z77Var4 = ov1Var.m4;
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
                    oca.W(accountInstance, arrayList, j3, z77Var3, z77Var4, null, dv1Var, z6, z, null, null, z2, i2, i3, z5, null, ov1Var.X6(), j, z3, j2, ov1Var.j7(), la7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            ov1Var.E4();
            ov1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = ov1Var.h4;
            if (i13 == -1) {
                ov1Var.h4 = i4;
                i13 = i4;
            }
            ov1Var.h4 = hashMap.size() + i13;
            ov1Var.ld(true);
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
