// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class st1 implements p22 {
    public final /* synthetic */ yv1 a;

    public st1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // p22
    public final void B0() {
        this.a.e0.W();
    }

    @Override // p22
    public final boolean K1() {
        return false;
    }

    @Override // p22
    public final void W(qzc qzcVar) {
        String p = n6f.p(qzcVar);
        yv1 yv1Var = this.a;
        if (yv1Var.e0 == null || qzcVar == null || TextUtils.isEmpty(p)) {
            return;
        }
        yv1Var.e0.setFieldText("@" + p + " ");
        yv1Var.e0.u1();
    }

    @Override // p22
    public final boolean a0() {
        return this.a.pa();
    }

    @Override // p22
    public final void k(o1 o1Var) {
        this.a.G6(o1Var);
    }

    @Override // p22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w51 w51Var;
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
        if (yv1Var.getParentActivity() == null || (w51Var = yv1Var.c2) == null) {
            return;
        }
        boolean z8 = w51Var.K0;
        xa7 xa7Var = w51Var.O2;
        yv1Var.M5 = xa7Var;
        if (xa7Var != null && (message = xa7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || w51Var.s1.getSelectedPhotos().isEmpty())) {
            w51 w51Var2 = yv1Var.c2;
            if (w51Var2 != null) {
                w51Var2.X(i);
            }
            yv1Var.db(i);
            return;
        }
        w51 w51Var3 = yv1Var.c2;
        if (w51Var3 != null && i != 8) {
            w51Var3.V(true);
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
                        uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        ufa ufaVar = new ufa();
                        ufaVar.b = uu6Var.h;
                        boolean d = uu6Var.d();
                        ufaVar.p = d;
                        boolean z9 = uu6Var.b;
                        if (z8 && d) {
                            ufaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = uu6Var.h) == null) {
                            String str2 = uu6Var.I;
                            if (str2 != null) {
                                ufaVar.c = str2;
                            }
                        } else {
                            ufaVar.c = str;
                            if (!z8 && uu6Var.c()) {
                                ufaVar.y = uu6Var.clone();
                            }
                        }
                        ufaVar.e = uu6Var.c;
                        ufaVar.f = uu6Var.g;
                        ufaVar.g = uu6Var.e;
                        ufaVar.o = z9;
                        ufaVar.q = uu6Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        ufaVar.z = uu6Var.m;
                        ufaVar.A = uu6Var.P;
                        CharSequence charSequence = uu6Var.a;
                        ufaVar.d = charSequence != null ? charSequence.toString() : null;
                        ufaVar.i = uu6Var.n;
                        ufaVar.j = uu6Var.r;
                        ufaVar.h = uu6Var.x;
                        ufaVar.k = uu6Var.s;
                        ufaVar.r = uu6Var.L;
                        ufaVar.t = vfa.h(uu6Var.a);
                        ufaVar.u = uu6Var.M;
                        ufaVar.w = uu6Var.N;
                        ufaVar.x = !z7 && uu6Var.c();
                        arrayList2.add(ufaVar);
                        uu6Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    yv1Var.N6(((ufa) arrayList2.get(0)).d, ((ufa) arrayList2.get(0)).i);
                    z5 = ((ufa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                xa7 xa7Var2 = yv1Var.M5;
                if (xa7Var2 == null || !xa7Var2.E5()) {
                    i5 = ceil;
                    i6 = i7;
                    vfa.W(yv1Var.getAccountInstance(), arrayList2, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, yv1Var.I5, i == 4 || z4, z, yv1Var.M5, null, z2, i2, i3, z5, null, yv1Var.h7(), j, z3, j2, yv1Var.t7(), yv1Var.D5, null, false);
                } else {
                    hd7 hd7Var = yv1Var.D5;
                    if (hd7Var == null) {
                        hd7Var = hd7.b(yv1Var.M5.k.suggested_post);
                    }
                    hd7 hd7Var2 = hd7Var;
                    j5 accountInstance = yv1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = yv1Var.q6;
                    xa7 xa7Var3 = yv1Var.M5;
                    int i12 = i7;
                    xa7 xa7Var4 = yv1Var.q4;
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
                    vfa.W(accountInstance, arrayList, j3, xa7Var3, xa7Var4, null, pv1Var, z6, z, null, null, z2, i2, i3, z5, null, yv1Var.h7(), j, z3, j2, yv1Var.t7(), hd7Var2, null, false);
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
            yv1Var.Fd(true);
        }
    }

    @Override // p22
    public final void p0() {
    }

    @Override // p22
    public final void K0(Object obj) {
    }

    @Override // p22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
