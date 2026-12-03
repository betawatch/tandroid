// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tt1 implements r22 {
    public final /* synthetic */ cw1 a;

    public tt1(cw1 cw1Var) {
        this.a = cw1Var;
    }

    @Override // r22
    public final void b0() {
        this.a.a0.V();
    }

    @Override // r22
    public final void n(p1 p1Var) {
        this.a.z6(p1Var);
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
        String p = mhc.p(user);
        cw1 cw1Var = this.a;
        if (cw1Var.a0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        cw1Var.a0.setFieldText("@" + p + " ");
        cw1Var.a0.n1();
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        e51 e51Var;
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
        cw1 cw1Var = this.a;
        if (cw1Var.getParentActivity() == null || (e51Var = cw1Var.Y1) == null) {
            return;
        }
        boolean z8 = e51Var.H0;
        u87 u87Var = e51Var.L2;
        cw1Var.H5 = u87Var;
        if (u87Var != null && (message = u87Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || e51Var.p1.getSelectedPhotos().isEmpty())) {
            e51 e51Var2 = cw1Var.Y1;
            if (e51Var2 != null) {
                e51Var2.Y(i);
            }
            cw1Var.Sa(i);
            return;
        }
        e51 e51Var3 = cw1Var.Y1;
        if (e51Var3 != null && i != 8) {
            e51Var3.W(true);
        }
        HashMap<Object, Object> selectedPhotos = cw1Var.Y1.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = cw1Var.Y1.p1.getSelectedPhotosOrder();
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
                        ms6 ms6Var = (ms6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        cda cdaVar = new cda();
                        cdaVar.b = ms6Var.h;
                        boolean d = ms6Var.d();
                        cdaVar.p = d;
                        boolean z9 = ms6Var.b;
                        if (z8 && d) {
                            cdaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = ms6Var.h) == null) {
                            String str2 = ms6Var.I;
                            if (str2 != null) {
                                cdaVar.c = str2;
                            }
                        } else {
                            cdaVar.c = str;
                            if (!z8 && ms6Var.c()) {
                                cdaVar.y = ms6Var.clone();
                            }
                        }
                        cdaVar.e = ms6Var.c;
                        cdaVar.f = ms6Var.g;
                        cdaVar.g = ms6Var.e;
                        cdaVar.o = z9;
                        cdaVar.q = ms6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        cdaVar.z = ms6Var.m;
                        cdaVar.A = ms6Var.P;
                        CharSequence charSequence = ms6Var.a;
                        cdaVar.d = charSequence != null ? charSequence.toString() : null;
                        cdaVar.i = ms6Var.n;
                        cdaVar.j = ms6Var.r;
                        cdaVar.h = ms6Var.x;
                        cdaVar.k = ms6Var.s;
                        cdaVar.r = ms6Var.L;
                        cdaVar.t = dda.h(ms6Var.a);
                        cdaVar.u = ms6Var.M;
                        cdaVar.w = ms6Var.N;
                        cdaVar.x = !z7 && ms6Var.c();
                        arrayList2.add(cdaVar);
                        ms6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    cw1Var.F6(((cda) arrayList2.get(0)).d, ((cda) arrayList2.get(0)).i);
                    z5 = ((cda) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                u87 u87Var2 = cw1Var.H5;
                if (u87Var2 == null || !u87Var2.q5()) {
                    i5 = ceil;
                    i6 = i7;
                    dda.W(cw1Var.getAccountInstance(), arrayList2, cw1Var.l6, cw1Var.F5, cw1Var.m4, null, cw1Var.D5, i == 4 || z4, z, cw1Var.H5, null, z2, i2, i3, z5, null, cw1Var.X6(), j, z3, j2, cw1Var.j7(), cw1Var.y5, null, false);
                } else {
                    fb7 fb7Var = cw1Var.y5;
                    if (fb7Var == null) {
                        fb7Var = fb7.b(cw1Var.H5.k.suggested_post);
                    }
                    fb7 fb7Var2 = fb7Var;
                    k5 accountInstance = cw1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = cw1Var.l6;
                    u87 u87Var3 = cw1Var.H5;
                    int i12 = i7;
                    u87 u87Var4 = cw1Var.m4;
                    rv1 rv1Var = cw1Var.D5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    dda.W(accountInstance, arrayList, j3, u87Var3, u87Var4, null, rv1Var, z6, z, null, null, z2, i2, i3, z5, null, cw1Var.X6(), j, z3, j2, cw1Var.j7(), fb7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            cw1Var.E4();
            cw1Var.a0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = cw1Var.h4;
            if (i13 == -1) {
                cw1Var.h4 = i4;
                i13 = i4;
            }
            cw1Var.h4 = hashMap.size() + i13;
            cw1Var.md(true);
        }
    }

    @Override // r22
    public final boolean x() {
        return this.a.ea();
    }

    @Override // r22
    public final boolean z0() {
        return false;
    }

    @Override // r22
    public final void R() {
    }

    @Override // r22
    public final void e0(Object obj) {
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
