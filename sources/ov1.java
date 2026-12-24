// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ov1 implements u42 {
    public final /* synthetic */ yx1 a;

    public ov1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override // u42
    public final void B0(TLRPC.User user) {
        String p = uwc.p(user);
        yx1 yx1Var = this.a;
        if (yx1Var.e0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        yx1Var.e0.setFieldText("@" + p + " ");
        yx1Var.e0.u1();
    }

    @Override // u42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f71 f71Var;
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
        yx1 yx1Var = this.a;
        if (yx1Var.getParentActivity() == null || (f71Var = yx1Var.c2) == null) {
            return;
        }
        boolean z8 = f71Var.K0;
        fi7 fi7Var = f71Var.O2;
        yx1Var.L5 = fi7Var;
        if (fi7Var != null && (message = fi7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || f71Var.s1.getSelectedPhotos().isEmpty())) {
            f71 f71Var2 = yx1Var.c2;
            if (f71Var2 != null) {
                f71Var2.X(i);
            }
            yx1Var.Za(i);
            return;
        }
        f71 f71Var3 = yx1Var.c2;
        if (f71Var3 != null && i != 8) {
            f71Var3.V(true);
        }
        HashMap<Object, Object> selectedPhotos = yx1Var.c2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = yx1Var.c2.s1.getSelectedPhotosOrder();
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
                        a27 a27Var = (a27) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        dqa dqaVar = new dqa();
                        dqaVar.b = a27Var.h;
                        boolean d = a27Var.d();
                        dqaVar.p = d;
                        boolean z9 = a27Var.b;
                        if (z8 && d) {
                            dqaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = a27Var.h) == null) {
                            String str2 = a27Var.I;
                            if (str2 != null) {
                                dqaVar.c = str2;
                            }
                        } else {
                            dqaVar.c = str;
                            if (!z8 && a27Var.c()) {
                                dqaVar.y = a27Var.clone();
                            }
                        }
                        dqaVar.e = a27Var.c;
                        dqaVar.f = a27Var.g;
                        dqaVar.g = a27Var.e;
                        dqaVar.o = z9;
                        dqaVar.q = a27Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        dqaVar.z = a27Var.m;
                        dqaVar.A = a27Var.P;
                        CharSequence charSequence = a27Var.a;
                        dqaVar.d = charSequence != null ? charSequence.toString() : null;
                        dqaVar.i = a27Var.n;
                        dqaVar.j = a27Var.r;
                        dqaVar.h = a27Var.x;
                        dqaVar.k = a27Var.s;
                        dqaVar.r = a27Var.L;
                        dqaVar.t = eqa.h(a27Var.a);
                        dqaVar.u = a27Var.M;
                        dqaVar.w = a27Var.N;
                        dqaVar.x = !z7 && a27Var.c();
                        arrayList2.add(dqaVar);
                        a27Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    yx1Var.M6(((dqa) arrayList2.get(0)).d, ((dqa) arrayList2.get(0)).i);
                    z5 = ((dqa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                fi7 fi7Var2 = yx1Var.L5;
                if (fi7Var2 == null || !fi7Var2.D5()) {
                    i5 = ceil;
                    i6 = i7;
                    eqa.W(yx1Var.getAccountInstance(), arrayList2, yx1Var.p6, yx1Var.J5, yx1Var.q4, null, yx1Var.H5, i == 4 || z4, z, yx1Var.L5, null, z2, i2, i3, z5, null, yx1Var.e7(), j, z3, j2, yx1Var.q7(), yx1Var.C5, null, false);
                } else {
                    uk7 uk7Var = yx1Var.C5;
                    if (uk7Var == null) {
                        uk7Var = uk7.b(yx1Var.L5.k.suggested_post);
                    }
                    uk7 uk7Var2 = uk7Var;
                    k5 accountInstance = yx1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = yx1Var.p6;
                    fi7 fi7Var3 = yx1Var.L5;
                    int i12 = i7;
                    fi7 fi7Var4 = yx1Var.q4;
                    nx1 nx1Var = yx1Var.H5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    eqa.W(accountInstance, arrayList, j3, fi7Var3, fi7Var4, null, nx1Var, z6, z, null, null, z2, i2, i3, z5, null, yx1Var.e7(), j, z3, j2, yx1Var.q7(), uk7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            yx1Var.K4();
            yx1Var.e0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = yx1Var.l4;
            if (i13 == -1) {
                yx1Var.l4 = i4;
                i13 = i4;
            }
            yx1Var.l4 = hashMap.size() + i13;
            yx1Var.Ad(true);
        }
    }

    @Override // u42
    public final boolean K() {
        return this.a.la();
    }

    @Override // u42
    public final boolean N0() {
        return false;
    }

    @Override // u42
    public final void k0() {
        this.a.e0.W();
    }

    @Override // u42
    public final void u(o1 o1Var) {
        this.a.F6(o1Var);
    }

    @Override // u42
    public final void h0() {
    }

    @Override // u42
    public final void y0(Object obj) {
    }

    @Override // u42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
