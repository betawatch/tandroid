// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ts1 implements q12 {
    public final /* synthetic */ cv1 a;

    public ts1(cv1 cv1Var) {
        this.a = cv1Var;
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
        String p = jfc.p(user);
        cv1 cv1Var = this.a;
        if (cv1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        cv1Var.a0.setFieldText("@" + p + " ");
        cv1Var.a0.o1();
    }

    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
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
        a77 a77Var = g41Var.E3;
        cv1Var.H5 = a77Var;
        if (a77Var != null && (message = a77Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || g41Var.d2.getSelectedPhotos().isEmpty())) {
            g41 g41Var2 = cv1Var.Y1;
            if (g41Var2 != null) {
                g41Var2.I(i);
            }
            cv1Var.Ra(i);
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
                        uq6 uq6Var = (uq6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        jba jbaVar = new jba();
                        jbaVar.b = uq6Var.h;
                        boolean d = uq6Var.d();
                        jbaVar.p = d;
                        boolean z9 = uq6Var.b;
                        if (z8 && d) {
                            jbaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = uq6Var.h) == null) {
                            String str2 = uq6Var.I;
                            if (str2 != null) {
                                jbaVar.c = str2;
                            }
                        } else {
                            jbaVar.c = str;
                            if (!z8 && uq6Var.c()) {
                                jbaVar.y = uq6Var.clone();
                            }
                        }
                        jbaVar.e = uq6Var.c;
                        jbaVar.f = uq6Var.g;
                        jbaVar.g = uq6Var.e;
                        jbaVar.o = z9;
                        jbaVar.q = uq6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        jbaVar.z = uq6Var.m;
                        jbaVar.A = uq6Var.P;
                        CharSequence charSequence = uq6Var.a;
                        jbaVar.d = charSequence != null ? charSequence.toString() : null;
                        jbaVar.i = uq6Var.n;
                        jbaVar.j = uq6Var.r;
                        jbaVar.h = uq6Var.x;
                        jbaVar.k = uq6Var.s;
                        jbaVar.r = uq6Var.L;
                        jbaVar.t = kba.h(uq6Var.a);
                        jbaVar.u = uq6Var.M;
                        jbaVar.w = uq6Var.N;
                        jbaVar.x = !z7 && uq6Var.c();
                        arrayList2.add(jbaVar);
                        uq6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    cv1Var.E6(((jba) arrayList2.get(0)).d, ((jba) arrayList2.get(0)).i);
                    z5 = ((jba) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                a77 a77Var2 = cv1Var.H5;
                if (a77Var2 == null || !a77Var2.o5()) {
                    i5 = ceil;
                    i6 = i7;
                    kba.W(cv1Var.getAccountInstance(), arrayList2, cv1Var.l6, cv1Var.F5, cv1Var.m4, null, cv1Var.D5, i == 4 || z4, z, cv1Var.H5, null, z2, i2, i3, z5, null, cv1Var.W6(), j, z3, j2, cv1Var.i7(), cv1Var.y5, null, false);
                } else {
                    k97 k97Var = cv1Var.y5;
                    if (k97Var == null) {
                        k97Var = k97.b(cv1Var.H5.k.suggested_post);
                    }
                    k97 k97Var2 = k97Var;
                    k5 accountInstance = cv1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = cv1Var.l6;
                    a77 a77Var3 = cv1Var.H5;
                    int i12 = i7;
                    a77 a77Var4 = cv1Var.m4;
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
                    kba.W(accountInstance, arrayList, j3, a77Var3, a77Var4, null, ru1Var, z6, z, null, null, z2, i2, i3, z5, null, cv1Var.W6(), j, z3, j2, cv1Var.i7(), k97Var2, null, false);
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
    public final boolean J() {
        return this.a.da();
    }

    @Override // q12
    public final boolean O0() {
        return false;
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        this.a.y6(vq0Var);
    }

    @Override // q12
    public final void m0() {
        this.a.a0.U();
    }

    @Override // q12
    public final void f0() {
    }

    @Override // q12
    public final void v0(Object obj) {
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
