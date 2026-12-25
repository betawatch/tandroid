// default package

import android.text.Editable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mv1 implements s42 {
    public final /* synthetic */ wx1 a;

    public mv1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
        String p = lvc.p(user);
        wx1 wx1Var = this.a;
        if (wx1Var.e0 == null || user == null || TextUtils.isEmpty(p)) {
            return;
        }
        wx1Var.e0.setFieldText("@" + p + " ");
        wx1Var.e0.u1();
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d71 d71Var;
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
        wx1 wx1Var = this.a;
        if (wx1Var.getParentActivity() == null || (d71Var = wx1Var.c2) == null) {
            return;
        }
        boolean z8 = d71Var.K0;
        qh7 qh7Var = d71Var.O2;
        wx1Var.L5 = qh7Var;
        if (qh7Var != null && (message = qh7Var.k) != null) {
            message.invert_media = z3;
        }
        if (i != 8 && i != 7 && (i != 4 || d71Var.s1.getSelectedPhotos().isEmpty())) {
            d71 d71Var2 = wx1Var.c2;
            if (d71Var2 != null) {
                d71Var2.X(i);
            }
            wx1Var.ab(i);
            return;
        }
        d71 d71Var3 = wx1Var.c2;
        if (d71Var3 != null && i != 8) {
            d71Var3.V(true);
        }
        HashMap<Object, Object> selectedPhotos = wx1Var.c2.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = wx1Var.c2.s1.getSelectedPhotosOrder();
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
                        l17 l17Var = (l17) selectedPhotos.get(selectedPhotosOrder.get(i10));
                        dpa dpaVar = new dpa();
                        dpaVar.b = l17Var.h;
                        boolean d = l17Var.d();
                        dpaVar.p = d;
                        boolean z9 = l17Var.b;
                        if (z8 && d) {
                            dpaVar.p = false;
                            z9 = false;
                        }
                        if (z9 || (str = l17Var.h) == null) {
                            String str2 = l17Var.I;
                            if (str2 != null) {
                                dpaVar.c = str2;
                            }
                        } else {
                            dpaVar.c = str;
                            if (!z8 && l17Var.c()) {
                                dpaVar.y = l17Var.clone();
                            }
                        }
                        dpaVar.e = l17Var.c;
                        dpaVar.f = l17Var.g;
                        dpaVar.g = l17Var.e;
                        dpaVar.o = z9;
                        dpaVar.q = l17Var.i();
                        hashMap2 = selectedPhotos;
                        z7 = z8;
                        dpaVar.z = l17Var.m;
                        dpaVar.A = l17Var.P;
                        CharSequence charSequence = l17Var.a;
                        dpaVar.d = charSequence != null ? charSequence.toString() : null;
                        dpaVar.i = l17Var.n;
                        dpaVar.j = l17Var.r;
                        dpaVar.h = l17Var.x;
                        dpaVar.k = l17Var.s;
                        dpaVar.r = l17Var.L;
                        dpaVar.t = epa.h(l17Var.a);
                        dpaVar.u = l17Var.M;
                        dpaVar.w = l17Var.N;
                        dpaVar.x = !z7 && l17Var.c();
                        arrayList2.add(dpaVar);
                        l17Var.e();
                    }
                    i9++;
                    z8 = z7;
                    selectedPhotos = hashMap2;
                }
                HashMap<Object, Object> hashMap3 = selectedPhotos;
                boolean z10 = z8;
                if (i7 == 0) {
                    wx1Var.M6(((dpa) arrayList2.get(0)).d, ((dpa) arrayList2.get(0)).i);
                    z5 = ((dpa) arrayList2.get(0)).t;
                } else {
                    z5 = false;
                }
                qh7 qh7Var2 = wx1Var.L5;
                if (qh7Var2 == null || !qh7Var2.D5()) {
                    i5 = ceil;
                    i6 = i7;
                    epa.W(wx1Var.getAccountInstance(), arrayList2, wx1Var.p6, wx1Var.J5, wx1Var.q4, null, wx1Var.H5, i == 4 || z4, z, wx1Var.L5, null, z2, i2, i3, z5, null, wx1Var.e7(), j, z3, j2, wx1Var.q7(), wx1Var.C5, null, false);
                } else {
                    fk7 fk7Var = wx1Var.C5;
                    if (fk7Var == null) {
                        fk7Var = fk7.b(wx1Var.L5.k.suggested_post);
                    }
                    fk7 fk7Var2 = fk7Var;
                    k5 accountInstance = wx1Var.getAccountInstance();
                    int i11 = ceil;
                    long j3 = wx1Var.p6;
                    qh7 qh7Var3 = wx1Var.L5;
                    int i12 = i7;
                    qh7 qh7Var4 = wx1Var.q4;
                    lx1 lx1Var = wx1Var.H5;
                    if (i == 4 || z4) {
                        arrayList = arrayList2;
                        z6 = true;
                    } else {
                        arrayList = arrayList2;
                        z6 = false;
                    }
                    i5 = i11;
                    i6 = i12;
                    epa.W(accountInstance, arrayList, j3, qh7Var3, qh7Var4, null, lx1Var, z6, z, null, null, z2, i2, i3, z5, null, wx1Var.e7(), j, z3, j2, wx1Var.q7(), fk7Var2, null, false);
                }
                i7 = i6 + 1;
                z8 = z10;
                selectedPhotos = hashMap3;
                ceil = i5;
            }
            hashMap = selectedPhotos;
            i4 = 0;
            wx1Var.K4();
            wx1Var.e0.setFieldText("");
        }
        if (i2 != 0) {
            int i13 = wx1Var.l4;
            if (i13 == -1) {
                wx1Var.l4 = i4;
                i13 = i4;
            }
            wx1Var.l4 = hashMap.size() + i13;
            wx1Var.Bd(true);
        }
    }

    @Override // s42
    public final boolean K() {
        return this.a.ma();
    }

    @Override // s42
    public final boolean M0() {
        return false;
    }

    @Override // s42
    public final void j0() {
        this.a.e0.W();
    }

    @Override // s42
    public final void u(o1 o1Var) {
        this.a.F6(o1Var);
    }

    @Override // s42
    public final void g0() {
    }

    @Override // s42
    public final void x0(Object obj) {
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
