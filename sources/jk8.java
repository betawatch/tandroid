// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jk8 extends xk8 {
    public final zs5 a;
    public final /* synthetic */ dl8 b;
    public final /* synthetic */ pa7 c;
    public final /* synthetic */ hu6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public jk8(PhotoViewer photoViewer, dl8 dl8Var, pa7 pa7Var, hu6 hu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = dl8Var;
        this.c = pa7Var;
        this.d = hu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // xk8, dl8
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        e0(gncVar, z, i2, false, z2);
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        dl8 dl8Var = this.b;
        if (dl8Var != null) {
            return dl8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // xk8, dl8
    public final pa7 V() {
        return this.c;
    }

    @Override // xk8, dl8
    public final void c(gnc gncVar) {
        hu6 hu6Var = this.d;
        if (hu6Var.w || hu6Var.v || hu6Var.u || gncVar != null || !TextUtils.isEmpty(hu6Var.a)) {
            e0(gncVar, false, 0, true, false);
        }
    }

    public final void e0(gnc gncVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            zv1 zv1Var = null;
            pa7 pa7Var = this.c;
            pa7 pa7Var2 = z2 ? pa7Var : null;
            hu6 hu6Var = this.d;
            if (pa7Var2 != null && !TextUtils.isEmpty(hu6Var.a)) {
                pa7Var2.y1 = hu6Var.a;
                pa7Var2.z1 = hu6Var.n;
            }
            if (z2 || pa7Var == null) {
                kw1 kw1Var = photoViewer.k4;
                pa7Var = kw1Var.F5;
                zv1Var = kw1Var.D5;
            }
            zv1 zv1Var2 = zv1Var;
            pa7 pa7Var3 = pa7Var;
            if (!hu6Var.b) {
                pa7 pa7Var4 = pa7Var2;
                if (hu6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = hu6Var.h;
                    String str2 = hu6Var.c;
                    long a = photoViewer.k4.a();
                    kw1 kw1Var2 = photoViewer.k4;
                    qfa.Y(accountInstance, str, str2, null, a, pa7Var3, kw1Var2.m4, zv1Var2, hu6Var.n, hu6Var.r, null, hu6Var.x, pa7Var4, gncVar, z, i, z3, hu6Var.a, kw1Var2.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                if (hu6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = hu6Var.I;
                    String str4 = hu6Var.c;
                    long a2 = photoViewer.k4.a();
                    kw1 kw1Var3 = photoViewer.k4;
                    qfa.Y(accountInstance2, str3, str4, null, a2, pa7Var3, kw1Var3.m4, zv1Var2, hu6Var.n, hu6Var.r, null, hu6Var.x, pa7Var4, gncVar, z, i, z3, hu6Var.a, kw1Var3.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            kw1 kw1Var4 = photoViewer.k4;
            if (gncVar != null) {
                k5 accountInstance3 = kw1Var4.getAccountInstance();
                String str5 = hu6Var.I;
                long a3 = photoViewer.k4.a();
                kw1 kw1Var5 = photoViewer.k4;
                pa7 pa7Var5 = kw1Var5.m4;
                ArrayList arrayList = hu6Var.n;
                pa7 pa7Var6 = pa7Var2;
                int i2 = hu6Var.x;
                boolean z4 = hu6Var.M;
                qfa.a0(i2, i, a3, 0L, 0L, photoViewer.k4.j7(), accountInstance3, zv1Var2, pa7Var3, pa7Var5, pa7Var6, photoViewer.k4.y5, kw1Var5.X6(), gncVar, hu6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            pa7 pa7Var7 = pa7Var2;
            k5 accountInstance4 = kw1Var4.getAccountInstance();
            String str6 = hu6Var.I;
            long a4 = photoViewer.k4.a();
            kw1 kw1Var6 = photoViewer.k4;
            pa7 pa7Var8 = kw1Var6.m4;
            ArrayList arrayList2 = hu6Var.n;
            int i3 = hu6Var.x;
            boolean z5 = hu6Var.M;
            qfa.a0(i3, i, a4, 0L, 0L, photoViewer.k4.j7(), accountInstance4, zv1Var2, pa7Var3, pa7Var8, pa7Var7, photoViewer.k4.y5, kw1Var6.X6(), null, hu6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // xk8, dl8
    public final boolean h() {
        return false;
    }

    @Override // xk8, dl8
    public final zs5 k(int i) {
        return this.a;
    }

    @Override // xk8, dl8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // xk8, dl8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
