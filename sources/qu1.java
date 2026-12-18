// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qu1 implements x32 {
    public final /* synthetic */ zw1 a;

    public qu1(zw1 zw1Var) {
        this.a = zw1Var;
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
        String p = muc.p(user);
        zw1 zw1Var = this.a;
        if (zw1Var.d0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        zw1Var.d0.setFieldText("@" + p + " ");
        zw1Var.d0.q1();
    }

    @Override // x32
    public final boolean F() {
        return this.a.ia();
    }

    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f61 f61Var;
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
        zw1 zw1Var = this.a;
        if (zw1Var.getParentActivity() == null || (f61Var = zw1Var.b2) == null) {
            return;
        }
        boolean z8 = f61Var.K0;
        ug7 ug7Var = f61Var.O2;
        zw1Var.K5 = ug7Var;
        if (ug7Var != null && (message = ug7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || f61Var.s1.getSelectedPhotos().isEmpty())) {
            f61 f61Var2 = zw1Var.b2;
            if (f61Var2 != null) {
                f61Var2.X(i);
            }
            zw1Var.Wa(i);
            return;
        }
        f61 f61Var3 = zw1Var.b2;
        if (f61Var3 != null && i != 8) {
            f61Var3.V(true);
        }
        HashMap<Object, Object> selectedPhotos = zw1Var.b2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = zw1Var.b2.s1.getSelectedPhotosOrder();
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
                        p07 p07Var = (p07) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        moa moaVar = new moa();
                        moaVar.b = p07Var.h;
                        boolean d = p07Var.d();
                        moaVar.p = d;
                        boolean z9 = p07Var.b;
                        if (z8 && d) {
                            moaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = p07Var.h) == null) {
                            String str2 = p07Var.I;
                            if (str2 != null) {
                                moaVar.c = str2;
                            }
                        } else {
                            moaVar.c = str;
                            if (!z8 && p07Var.c()) {
                                moaVar.y = p07Var.clone();
                            }
                        }
                        moaVar.e = p07Var.c;
                        moaVar.f = p07Var.g;
                        moaVar.g = p07Var.e;
                        moaVar.o = z9;
                        moaVar.q = p07Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        moaVar.z = p07Var.m;
                        moaVar.A = p07Var.P;
                        CharSequence charSequence = p07Var.a;
                        moaVar.d = charSequence != null ? charSequence.toString() : null;
                        moaVar.i = p07Var.n;
                        moaVar.j = p07Var.r;
                        moaVar.h = p07Var.x;
                        moaVar.k = p07Var.s;
                        moaVar.r = p07Var.L;
                        moaVar.t = noa.h(p07Var.a);
                        moaVar.u = p07Var.M;
                        moaVar.w = p07Var.N;
                        moaVar.x = !z7 && p07Var.c();
                        arrayList2.add(moaVar);
                        p07Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    zw1Var.L6(((moa) arrayList2.get(0)).d, ((moa) arrayList2.get(0)).i);
                    z5 = ((moa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                ug7 ug7Var2 = zw1Var.K5;
                if (ug7Var2 == null || !ug7Var2.w5()) {
                    i5 = ceil;
                    i6 = i7;
                    noa.W(zw1Var.getAccountInstance(), arrayList2, zw1Var.o6, zw1Var.I5, zw1Var.p4, null, zw1Var.G5, i == 4 || z4, z, zw1Var.K5, null, z2, i2, i3, z5, null, zw1Var.d7(), j, z3, j2, zw1Var.p7(), zw1Var.B5, null, false);
                } else {
                    ij7 ij7Var = zw1Var.B5;
                    if (ij7Var == null) {
                        ij7Var = ij7.b(zw1Var.K5.k.suggested_post);
                    }
                    ij7 ij7Var2 = ij7Var;
                    k5 accountInstance = zw1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = zw1Var.o6;
                    ug7 ug7Var3 = zw1Var.K5;
                    int i12 = i7;
                    ug7 ug7Var4 = zw1Var.p4;
                    ow1 ow1Var = zw1Var.G5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    noa.W(accountInstance, arrayList, j3, ug7Var3, ug7Var4, null, ow1Var, z6, z, null, null, z2, i2, i3, z5, null, zw1Var.d7(), j, z3, j2, zw1Var.p7(), ij7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            zw1Var.K4();
            zw1Var.d0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = zw1Var.k4;
            if (i13 == -1) {
                zw1Var.k4 = i4;
                i13 = i4;
            }
            zw1Var.k4 = hashMap.size() + i13;
            zw1Var.ud(true);
        }
    }

    @Override // x32
    public final boolean J0() {
        return false;
    }

    @Override // x32
    public final void s0() {
        this.a.d0.V();
    }

    @Override // x32
    public final void u(o1 o1Var) {
        this.a.F6(o1Var);
    }

    @Override // x32
    public final void n0() {
    }

    @Override // x32
    public final void w0(Object obj) {
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
