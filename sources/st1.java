// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
    public final void n(p1 p1Var) {
        this.a.z6(p1Var);
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
        String p = lhc.p(user);
        bw1 bw1Var = this.a;
        if (bw1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        bw1Var.a0.setFieldText("@" + p + " ");
        bw1Var.a0.o1();
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d51 d51Var;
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
        if (bw1Var.getParentActivity() == null || (d51Var = bw1Var.Y1) == null) {
            return;
        }
        boolean z8 = d51Var.H0;
        s87 s87Var = d51Var.L2;
        bw1Var.H5 = s87Var;
        if (s87Var != null && (message = s87Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || d51Var.p1.getSelectedPhotos().isEmpty())) {
            d51 d51Var2 = bw1Var.Y1;
            if (d51Var2 != null) {
                d51Var2.Y(i);
            }
            bw1Var.Sa(i);
            return;
        }
        d51 d51Var3 = bw1Var.Y1;
        if (d51Var3 != null && i != 8) {
            d51Var3.W(true);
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
                        ks6 ks6Var = (ks6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        bda bdaVar = new bda();
                        bdaVar.b = ks6Var.h;
                        boolean d = ks6Var.d();
                        bdaVar.p = d;
                        boolean z9 = ks6Var.b;
                        if (z8 && d) {
                            bdaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = ks6Var.h) == null) {
                            String str2 = ks6Var.I;
                            if (str2 != null) {
                                bdaVar.c = str2;
                            }
                        } else {
                            bdaVar.c = str;
                            if (!z8 && ks6Var.c()) {
                                bdaVar.y = ks6Var.clone();
                            }
                        }
                        bdaVar.e = ks6Var.c;
                        bdaVar.f = ks6Var.g;
                        bdaVar.g = ks6Var.e;
                        bdaVar.o = z9;
                        bdaVar.q = ks6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        bdaVar.z = ks6Var.m;
                        bdaVar.A = ks6Var.P;
                        CharSequence charSequence = ks6Var.a;
                        bdaVar.d = charSequence != null ? charSequence.toString() : null;
                        bdaVar.i = ks6Var.n;
                        bdaVar.j = ks6Var.r;
                        bdaVar.h = ks6Var.x;
                        bdaVar.k = ks6Var.s;
                        bdaVar.r = ks6Var.L;
                        bdaVar.t = cda.h(ks6Var.a);
                        bdaVar.u = ks6Var.M;
                        bdaVar.w = ks6Var.N;
                        bdaVar.x = !z7 && ks6Var.c();
                        arrayList2.add(bdaVar);
                        ks6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    bw1Var.F6(((bda) arrayList2.get(0)).d, ((bda) arrayList2.get(0)).i);
                    z5 = ((bda) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                s87 s87Var2 = bw1Var.H5;
                if (s87Var2 == null || !s87Var2.p5()) {
                    i5 = ceil;
                    i6 = i7;
                    cda.W(bw1Var.getAccountInstance(), arrayList2, bw1Var.l6, bw1Var.F5, bw1Var.m4, null, bw1Var.D5, i == 4 || z4, z, bw1Var.H5, null, z2, i2, i3, z5, null, bw1Var.X6(), j, z3, j2, bw1Var.j7(), bw1Var.y5, null, false);
                } else {
                    db7 db7Var = bw1Var.y5;
                    if (db7Var == null) {
                        db7Var = db7.b(bw1Var.H5.k.suggested_post);
                    }
                    db7 db7Var2 = db7Var;
                    k5 accountInstance = bw1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = bw1Var.l6;
                    s87 s87Var3 = bw1Var.H5;
                    int i12 = i7;
                    s87 s87Var4 = bw1Var.m4;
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
                    cda.W(accountInstance, arrayList, j3, s87Var3, s87Var4, null, qv1Var, z6, z, null, null, z2, i2, i3, z5, null, bw1Var.X6(), j, z3, j2, bw1Var.j7(), db7Var2, null, false);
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
            bw1Var.md(true);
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
    public final void R() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
