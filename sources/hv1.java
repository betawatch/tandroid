// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hv1 implements n42 {
    public final /* synthetic */ rx1 a;

    public hv1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override // n42
    public final void E0(TLRPC.User user) {
        String p = zfe.p(user);
        rx1 rx1Var = this.a;
        if (rx1Var.e0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        rx1Var.e0.setFieldText("@" + p + " ");
        rx1Var.e0.u1();
    }

    @Override // n42
    public final boolean I() {
        return this.a.pa();
    }

    @Override // n42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        z61 z61Var;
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
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() == null || (z61Var = rx1Var.c2) == null) {
            return;
        }
        boolean z8 = z61Var.K0;
        vh7 vh7Var = z61Var.O2;
        rx1Var.M5 = vh7Var;
        if (vh7Var != null && (message = vh7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || z61Var.s1.getSelectedPhotos().isEmpty())) {
            z61 z61Var2 = rx1Var.c2;
            if (z61Var2 != null) {
                z61Var2.X(i);
            }
            rx1Var.db(i);
            return;
        }
        z61 z61Var3 = rx1Var.c2;
        if (z61Var3 != null && i != 8) {
            z61Var3.V(true);
        }
        HashMap<Object, Object> selectedPhotos = rx1Var.c2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = rx1Var.c2.s1.getSelectedPhotosOrder();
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
                        t17 t17Var = (t17) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        vpa vpaVar = new vpa();
                        vpaVar.b = t17Var.h;
                        boolean d = t17Var.d();
                        vpaVar.p = d;
                        boolean z9 = t17Var.b;
                        if (z8 && d) {
                            vpaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = t17Var.h) == null) {
                            String str2 = t17Var.I;
                            if (str2 != null) {
                                vpaVar.c = str2;
                            }
                        } else {
                            vpaVar.c = str;
                            if (!z8 && t17Var.c()) {
                                vpaVar.y = t17Var.clone();
                            }
                        }
                        vpaVar.e = t17Var.c;
                        vpaVar.f = t17Var.g;
                        vpaVar.g = t17Var.e;
                        vpaVar.o = z9;
                        vpaVar.q = t17Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        vpaVar.z = t17Var.m;
                        vpaVar.A = t17Var.P;
                        CharSequence charSequence = t17Var.a;
                        vpaVar.d = charSequence != null ? charSequence.toString() : null;
                        vpaVar.i = t17Var.n;
                        vpaVar.j = t17Var.r;
                        vpaVar.h = t17Var.x;
                        vpaVar.k = t17Var.s;
                        vpaVar.r = t17Var.L;
                        vpaVar.t = wpa.h(t17Var.a);
                        vpaVar.u = t17Var.M;
                        vpaVar.w = t17Var.N;
                        vpaVar.x = !z7 && t17Var.c();
                        arrayList2.add(vpaVar);
                        t17Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    rx1Var.N6(((vpa) arrayList2.get(0)).d, ((vpa) arrayList2.get(0)).i);
                    z5 = ((vpa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                vh7 vh7Var2 = rx1Var.M5;
                if (vh7Var2 == null || !vh7Var2.D5()) {
                    i5 = ceil;
                    i6 = i7;
                    wpa.W(rx1Var.getAccountInstance(), arrayList2, rx1Var.q6, rx1Var.K5, rx1Var.q4, null, rx1Var.I5, i == 4 || z4, z, rx1Var.M5, null, z2, i2, i3, z5, null, rx1Var.h7(), j, z3, j2, rx1Var.t7(), rx1Var.D5, null, false);
                } else {
                    kk7 kk7Var = rx1Var.D5;
                    if (kk7Var == null) {
                        kk7Var = kk7.b(rx1Var.M5.k.suggested_post);
                    }
                    kk7 kk7Var2 = kk7Var;
                    k5 accountInstance = rx1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = rx1Var.q6;
                    vh7 vh7Var3 = rx1Var.M5;
                    int i12 = i7;
                    vh7 vh7Var4 = rx1Var.q4;
                    gx1 gx1Var = rx1Var.I5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    wpa.W(accountInstance, arrayList, j3, vh7Var3, vh7Var4, null, gx1Var, z6, z, null, null, z2, i2, i3, z5, null, rx1Var.h7(), j, z3, j2, rx1Var.t7(), kk7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            rx1Var.K4();
            rx1Var.e0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = rx1Var.l4;
            if (i13 == -1) {
                rx1Var.l4 = i4;
                i13 = i4;
            }
            rx1Var.l4 = hashMap.size() + i13;
            rx1Var.Fd(true);
        }
    }

    @Override // n42
    public final boolean K0() {
        return false;
    }

    @Override // n42
    public final void m0() {
        this.a.e0.W();
    }

    @Override // n42
    public final void s(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override // n42
    public final void N() {
    }

    @Override // n42
    public final void z0(Object obj) {
    }

    @Override // n42
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
