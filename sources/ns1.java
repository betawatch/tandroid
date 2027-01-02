// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ns1 implements z02 {
    public final /* synthetic */ ku1 a;

    public ns1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override // z02
    public final void J(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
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
        a9c a9cVar;
        ku1 ku1Var = this.a;
        if (ku1Var.getParentActivity() == null || (f51Var = ku1Var.c2) == null) {
            return;
        }
        boolean z8 = f51Var.K0;
        n57 n57Var = f51Var.O2;
        ku1Var.M5 = n57Var;
        if (n57Var != null && (a9cVar = n57Var.k) != null) {
            a9cVar.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || f51Var.s1.getSelectedPhotos().isEmpty())) {
            f51 f51Var2 = ku1Var.c2;
            if (f51Var2 != null) {
                f51Var2.X(i);
            }
            ku1Var.db(i);
            return;
        }
        f51 f51Var3 = ku1Var.c2;
        if (f51Var3 != null && i != 8) {
            f51Var3.V(true);
        }
        HashMap<Object, Object> selectedPhotos = ku1Var.c2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ku1Var.c2.s1.getSelectedPhotosOrder();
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
                        vp6 vp6Var = (vp6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        t6a t6aVar = new t6a();
                        t6aVar.b = vp6Var.h;
                        boolean d = vp6Var.d();
                        t6aVar.p = d;
                        boolean z9 = vp6Var.b;
                        if (z8 && d) {
                            t6aVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = vp6Var.h) == null) {
                            String str2 = vp6Var.I;
                            if (str2 != null) {
                                t6aVar.c = str2;
                            }
                        } else {
                            t6aVar.c = str;
                            if (!z8 && vp6Var.c()) {
                                t6aVar.y = vp6Var.clone();
                            }
                        }
                        t6aVar.e = vp6Var.c;
                        t6aVar.f = vp6Var.g;
                        t6aVar.g = vp6Var.e;
                        t6aVar.o = z9;
                        t6aVar.q = vp6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        t6aVar.z = vp6Var.m;
                        t6aVar.A = vp6Var.P;
                        CharSequence charSequence = vp6Var.a;
                        t6aVar.d = charSequence != null ? charSequence.toString() : null;
                        t6aVar.i = vp6Var.n;
                        t6aVar.j = vp6Var.r;
                        t6aVar.h = vp6Var.x;
                        t6aVar.k = vp6Var.s;
                        t6aVar.r = vp6Var.L;
                        t6aVar.t = u6a.h(vp6Var.a);
                        t6aVar.u = vp6Var.M;
                        t6aVar.w = vp6Var.N;
                        t6aVar.x = !z7 && vp6Var.c();
                        arrayList2.add(t6aVar);
                        vp6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    ku1Var.N6(((t6a) arrayList2.get(0)).d, ((t6a) arrayList2.get(0)).i);
                    z5 = ((t6a) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                n57 n57Var2 = ku1Var.M5;
                if (n57Var2 == null || !n57Var2.F5()) {
                    i5 = ceil;
                    i6 = i7;
                    u6a.W(ku1Var.getAccountInstance(), arrayList2, ku1Var.q6, ku1Var.K5, ku1Var.q4, null, ku1Var.I5, i == 4 || z4, z, ku1Var.M5, null, z2, i2, i3, z5, null, ku1Var.h7(), j, z3, j2, ku1Var.t7(), ku1Var.D5, null, false);
                } else {
                    s77 s77Var = ku1Var.D5;
                    if (s77Var == null) {
                        s77Var = s77.b(ku1Var.M5.k.suggested_post);
                    }
                    s77 s77Var2 = s77Var;
                    l5 accountInstance = ku1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = ku1Var.q6;
                    n57 n57Var3 = ku1Var.M5;
                    int i12 = i7;
                    n57 n57Var4 = ku1Var.q4;
                    bu1 bu1Var = ku1Var.I5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    u6a.W(accountInstance, arrayList, j3, n57Var3, n57Var4, null, bu1Var, z6, z, null, null, z2, i2, i3, z5, null, ku1Var.h7(), j, z3, j2, ku1Var.t7(), s77Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            ku1Var.K4();
            ku1Var.e0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = ku1Var.l4;
            if (i13 == -1) {
                ku1Var.l4 = i4;
                i13 = i4;
            }
            ku1Var.l4 = hashMap.size() + i13;
            ku1Var.Hd(true);
        }
    }

    @Override // z02
    public final void d1() {
        this.a.e0.W();
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
        String p = hif.p(w8dVar);
        ku1 ku1Var = this.a;
        if (ku1Var.e0 == null || w8dVar == null || TextUtils.isEmpty(p)) {
            return;
        }
        ku1Var.e0.setFieldText("@" + p + " ");
        ku1Var.e0.v1();
    }

    @Override // z02
    public final boolean s2() {
        return false;
    }

    @Override // z02
    public final boolean x0() {
        return this.a.pa();
    }

    @Override // z02
    public final void O0() {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
