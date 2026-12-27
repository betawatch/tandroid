// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gs8 extends ss8 {
    public final oz5 a;
    public final /* synthetic */ ys8 b;
    public final /* synthetic */ hh7 c;
    public final /* synthetic */ f17 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public gs8(PhotoViewer photoViewer, ys8 ys8Var, hh7 hh7Var, f17 f17Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ys8Var;
        this.c = hh7Var;
        this.d = f17Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override // ss8, ys8
    public final void L(int i, die dieVar, boolean z, int i2, int i3, boolean z2) {
        e0(dieVar, z, i2, false, z2);
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ys8 ys8Var = this.b;
        if (ys8Var != null) {
            return ys8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // ss8, ys8
    public final hh7 V() {
        return this.c;
    }

    @Override // ss8, ys8
    public final void c(die dieVar) {
        f17 f17Var = this.d;
        if (f17Var.w || f17Var.v || f17Var.u || dieVar != null || !TextUtils.isEmpty(f17Var.a)) {
            e0(dieVar, false, 0, true, false);
        }
    }

    public final void e0(die dieVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            fx1 fx1Var = null;
            hh7 hh7Var = this.c;
            hh7 hh7Var2 = z2 ? hh7Var : null;
            f17 f17Var = this.d;
            if (hh7Var2 != null && !TextUtils.isEmpty(f17Var.a)) {
                hh7Var2.y1 = f17Var.a;
                hh7Var2.z1 = f17Var.n;
            }
            if (z2 || hh7Var == null) {
                qx1 qx1Var = photoViewer.n4;
                hh7Var = qx1Var.K5;
                fx1Var = qx1Var.I5;
            }
            fx1 fx1Var2 = fx1Var;
            hh7 hh7Var3 = hh7Var;
            if (!f17Var.b) {
                hh7 hh7Var4 = hh7Var2;
                if (f17Var.h != null) {
                    k5 accountInstance = photoViewer.n4.getAccountInstance();
                    String str = f17Var.h;
                    String str2 = f17Var.c;
                    long a = photoViewer.n4.a();
                    qx1 qx1Var2 = photoViewer.n4;
                    xoa.Y(accountInstance, str, str2, null, a, hh7Var3, qx1Var2.q4, fx1Var2, f17Var.n, f17Var.r, null, f17Var.x, hh7Var4, dieVar, z, i, z3, f17Var.a, qx1Var2.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                if (f17Var.I != null) {
                    k5 accountInstance2 = photoViewer.n4.getAccountInstance();
                    String str3 = f17Var.I;
                    String str4 = f17Var.c;
                    long a2 = photoViewer.n4.a();
                    qx1 qx1Var3 = photoViewer.n4;
                    xoa.Y(accountInstance2, str3, str4, null, a2, hh7Var3, qx1Var3.q4, fx1Var2, f17Var.n, f17Var.r, null, f17Var.x, hh7Var4, dieVar, z, i, z3, f17Var.a, qx1Var3.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                return;
            }
            qx1 qx1Var4 = photoViewer.n4;
            if (dieVar != null) {
                k5 accountInstance3 = qx1Var4.getAccountInstance();
                String str5 = f17Var.I;
                long a3 = photoViewer.n4.a();
                qx1 qx1Var5 = photoViewer.n4;
                hh7 hh7Var5 = qx1Var5.q4;
                ArrayList arrayList = f17Var.n;
                hh7 hh7Var6 = hh7Var2;
                int i2 = f17Var.x;
                boolean z4 = f17Var.M;
                xoa.a0(i2, i, a3, 0L, 0L, photoViewer.n4.t7(), accountInstance3, fx1Var2, hh7Var3, hh7Var5, hh7Var6, photoViewer.n4.D5, qx1Var5.h7(), dieVar, f17Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            hh7 hh7Var7 = hh7Var2;
            k5 accountInstance4 = qx1Var4.getAccountInstance();
            String str6 = f17Var.I;
            long a4 = photoViewer.n4.a();
            qx1 qx1Var6 = photoViewer.n4;
            hh7 hh7Var8 = qx1Var6.q4;
            ArrayList arrayList2 = f17Var.n;
            int i3 = f17Var.x;
            boolean z5 = f17Var.M;
            xoa.a0(i3, i, a4, 0L, 0L, photoViewer.n4.t7(), accountInstance4, fx1Var2, hh7Var3, hh7Var8, hh7Var7, photoViewer.n4.D5, qx1Var6.h7(), null, f17Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // ss8, ys8
    public final boolean h() {
        return false;
    }

    @Override // ss8, ys8
    public final oz5 k(int i) {
        return this.a;
    }

    @Override // ss8, ys8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // ss8, ys8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
