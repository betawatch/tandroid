// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ej8 extends qj8 {
    public final vr5 a;
    public final /* synthetic */ wj8 b;
    public final /* synthetic */ k97 c;
    public final /* synthetic */ ct6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public ej8(PhotoViewer photoViewer, wj8 wj8Var, k97 k97Var, ct6 ct6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = wj8Var;
        this.c = k97Var;
        this.d = ct6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        e0(lmcVar, z, i2, false, z2);
    }

    @Override // qj8, wj8
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        wj8 wj8Var = this.b;
        if (wj8Var != null) {
            return wj8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // qj8, wj8
    public final k97 V() {
        return this.c;
    }

    @Override // qj8, wj8
    public final void c(lmc lmcVar) {
        ct6 ct6Var = this.d;
        if (ct6Var.w || ct6Var.v || ct6Var.u || lmcVar != null || !TextUtils.isEmpty(ct6Var.a)) {
            e0(lmcVar, false, 0, true, false);
        }
    }

    public final void e0(lmc lmcVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            vv1 vv1Var = null;
            k97 k97Var = this.c;
            k97 k97Var2 = z2 ? k97Var : null;
            ct6 ct6Var = this.d;
            if (k97Var2 != null && !TextUtils.isEmpty(ct6Var.a)) {
                k97Var2.y1 = ct6Var.a;
                k97Var2.z1 = ct6Var.n;
            }
            if (z2 || k97Var == null) {
                gw1 gw1Var = photoViewer.k4;
                k97Var = gw1Var.F5;
                vv1Var = gw1Var.D5;
            }
            vv1 vv1Var2 = vv1Var;
            k97 k97Var3 = k97Var;
            if (!ct6Var.b) {
                k97 k97Var4 = k97Var2;
                if (ct6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = ct6Var.h;
                    String str2 = ct6Var.c;
                    long a = photoViewer.k4.a();
                    gw1 gw1Var2 = photoViewer.k4;
                    vea.Y(accountInstance, str, str2, null, a, k97Var3, gw1Var2.m4, vv1Var2, ct6Var.n, ct6Var.r, null, ct6Var.x, k97Var4, lmcVar, z, i, z3, ct6Var.a, gw1Var2.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                if (ct6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = ct6Var.I;
                    String str4 = ct6Var.c;
                    long a2 = photoViewer.k4.a();
                    gw1 gw1Var3 = photoViewer.k4;
                    vea.Y(accountInstance2, str3, str4, null, a2, k97Var3, gw1Var3.m4, vv1Var2, ct6Var.n, ct6Var.r, null, ct6Var.x, k97Var4, lmcVar, z, i, z3, ct6Var.a, gw1Var3.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            gw1 gw1Var4 = photoViewer.k4;
            if (lmcVar != null) {
                k5 accountInstance3 = gw1Var4.getAccountInstance();
                String str5 = ct6Var.I;
                long a3 = photoViewer.k4.a();
                gw1 gw1Var5 = photoViewer.k4;
                k97 k97Var5 = gw1Var5.m4;
                ArrayList arrayList = ct6Var.n;
                k97 k97Var6 = k97Var2;
                int i2 = ct6Var.x;
                boolean z4 = ct6Var.M;
                vea.a0(i2, i, a3, 0L, 0L, photoViewer.k4.j7(), accountInstance3, vv1Var2, k97Var3, k97Var5, k97Var6, photoViewer.k4.y5, gw1Var5.X6(), lmcVar, ct6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            k97 k97Var7 = k97Var2;
            k5 accountInstance4 = gw1Var4.getAccountInstance();
            String str6 = ct6Var.I;
            long a4 = photoViewer.k4.a();
            gw1 gw1Var6 = photoViewer.k4;
            k97 k97Var8 = gw1Var6.m4;
            ArrayList arrayList2 = ct6Var.n;
            int i3 = ct6Var.x;
            boolean z5 = ct6Var.M;
            vea.a0(i3, i, a4, 0L, 0L, photoViewer.k4.j7(), accountInstance4, vv1Var2, k97Var3, k97Var8, k97Var7, photoViewer.k4.y5, gw1Var6.X6(), null, ct6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // qj8, wj8
    public final boolean h() {
        return false;
    }

    @Override // qj8, wj8
    public final vr5 k(int i) {
        return this.a;
    }

    @Override // qj8, wj8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // qj8, wj8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
