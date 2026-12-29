// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ut1 implements q22 {
    public final /* synthetic */ yv1 a;

    public ut1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // q22
    public final void B0() {
        this.a.e0.X();
    }

    @Override // q22
    public final boolean L1() {
        return false;
    }

    @Override // q22
    public final void V(k2d k2dVar) {
        String p = faf.p(k2dVar);
        yv1 yv1Var = this.a;
        if (yv1Var.e0 == null || k2dVar == null || TextUtils.isEmpty(p)) {
            return;
        }
        yv1Var.e0.setFieldText("@" + p + " ");
        yv1Var.e0.u1();
    }

    @Override // q22
    public final boolean Z() {
        return this.a.pa();
    }

    @Override // q22
    public final void k(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x51 x51Var;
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
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() == null || (x51Var = yv1Var.c2) == null) {
            return;
        }
        boolean z8 = x51Var.K0;
        dc7 dc7Var = x51Var.O2;
        yv1Var.M5 = dc7Var;
        if (dc7Var != null && (message = dc7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || x51Var.s1.getSelectedPhotos().isEmpty())) {
            x51 x51Var2 = yv1Var.c2;
            if (x51Var2 != null) {
                x51Var2.Y(i);
            }
            yv1Var.db(i);
            return;
        }
        x51 x51Var3 = yv1Var.c2;
        if (x51Var3 != null && i != 8) {
            x51Var3.W(true);
        }
        HashMap<Object, Object> selectedPhotos = yv1Var.c2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = yv1Var.c2.s1.getSelectedPhotosOrder();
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
                        bw6 bw6Var = (bw6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        nha nhaVar = new nha();
                        nhaVar.b = bw6Var.h;
                        boolean d = bw6Var.d();
                        nhaVar.p = d;
                        boolean z9 = bw6Var.b;
                        if (z8 && d) {
                            nhaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = bw6Var.h) == null) {
                            String str2 = bw6Var.I;
                            if (str2 != null) {
                                nhaVar.c = str2;
                            }
                        } else {
                            nhaVar.c = str;
                            if (!z8 && bw6Var.c()) {
                                nhaVar.y = bw6Var.clone();
                            }
                        }
                        nhaVar.e = bw6Var.c;
                        nhaVar.f = bw6Var.g;
                        nhaVar.g = bw6Var.e;
                        nhaVar.o = z9;
                        nhaVar.q = bw6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        nhaVar.z = bw6Var.m;
                        nhaVar.A = bw6Var.P;
                        CharSequence charSequence = bw6Var.a;
                        nhaVar.d = charSequence != null ? charSequence.toString() : null;
                        nhaVar.i = bw6Var.n;
                        nhaVar.j = bw6Var.r;
                        nhaVar.h = bw6Var.x;
                        nhaVar.k = bw6Var.s;
                        nhaVar.r = bw6Var.L;
                        nhaVar.t = oha.h(bw6Var.a);
                        nhaVar.u = bw6Var.M;
                        nhaVar.w = bw6Var.N;
                        nhaVar.x = !z7 && bw6Var.c();
                        arrayList2.add(nhaVar);
                        bw6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    yv1Var.N6(((nha) arrayList2.get(0)).d, ((nha) arrayList2.get(0)).i);
                    z5 = ((nha) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                dc7 dc7Var2 = yv1Var.M5;
                if (dc7Var2 == null || !dc7Var2.F5()) {
                    i5 = ceil;
                    i6 = i7;
                    oha.W(yv1Var.getAccountInstance(), arrayList2, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, yv1Var.I5, i == 4 || z4, z, yv1Var.M5, null, z2, i2, i3, z5, null, yv1Var.h7(), j, z3, j2, yv1Var.t7(), yv1Var.D5, null, false);
                } else {
                    ne7 ne7Var = yv1Var.D5;
                    if (ne7Var == null) {
                        ne7Var = ne7.b(yv1Var.M5.k.suggested_post);
                    }
                    ne7 ne7Var2 = ne7Var;
                    j5 accountInstance = yv1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = yv1Var.q6;
                    dc7 dc7Var3 = yv1Var.M5;
                    int i12 = i7;
                    dc7 dc7Var4 = yv1Var.q4;
                    pv1 pv1Var = yv1Var.I5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    oha.W(accountInstance, arrayList, j3, dc7Var3, dc7Var4, null, pv1Var, z6, z, null, null, z2, i2, i3, z5, null, yv1Var.h7(), j, z3, j2, yv1Var.t7(), ne7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            yv1Var.K4();
            yv1Var.e0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = yv1Var.l4;
            if (i13 == -1) {
                yv1Var.l4 = i4;
                i13 = i4;
            }
            yv1Var.l4 = hashMap.size() + i13;
            yv1Var.Hd(true);
        }
    }

    @Override // q22
    public final void o0() {
    }

    @Override // q22
    public final void K0(Object obj) {
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
