// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ak8 extends nk8 {
    public final ys5 a;
    public final /* synthetic */ uk8 b;
    public final /* synthetic */ ca7 c;
    public final /* synthetic */ vt6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public ak8(PhotoViewer photoViewer, uk8 uk8Var, ca7 ca7Var, vt6 vt6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = uk8Var;
        this.c = ca7Var;
        this.d = vt6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // nk8, uk8
    public final void L(int i, wmc wmcVar, boolean z, int i2, int i3, boolean z2) {
        e0(wmcVar, z, i2, false, z2);
    }

    @Override // nk8, uk8
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        uk8 uk8Var = this.b;
        if (uk8Var != null) {
            return uk8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // nk8, uk8
    public final ca7 V() {
        return this.c;
    }

    @Override // nk8, uk8
    public final void c(wmc wmcVar) {
        vt6 vt6Var = this.d;
        if (vt6Var.w || vt6Var.v || vt6Var.u || wmcVar != null || !TextUtils.isEmpty(vt6Var.a)) {
            e0(wmcVar, false, 0, true, false);
        }
    }

    public final void e0(wmc wmcVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            wv1 wv1Var = null;
            ca7 ca7Var = this.c;
            ca7 ca7Var2 = z2 ? ca7Var : null;
            vt6 vt6Var = this.d;
            if (ca7Var2 != null && !TextUtils.isEmpty(vt6Var.a)) {
                ca7Var2.y1 = vt6Var.a;
                ca7Var2.z1 = vt6Var.n;
            }
            if (z2 || ca7Var == null) {
                hw1 hw1Var = photoViewer.k4;
                ca7Var = hw1Var.F5;
                wv1Var = hw1Var.D5;
            }
            wv1 wv1Var2 = wv1Var;
            ca7 ca7Var3 = ca7Var;
            if (!vt6Var.b) {
                ca7 ca7Var4 = ca7Var2;
                if (vt6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = vt6Var.h;
                    String str2 = vt6Var.c;
                    long a = photoViewer.k4.a();
                    hw1 hw1Var2 = photoViewer.k4;
                    ifa.Y(accountInstance, str, str2, null, a, ca7Var3, hw1Var2.m4, wv1Var2, vt6Var.n, vt6Var.r, null, vt6Var.x, ca7Var4, wmcVar, z, i, z3, vt6Var.a, hw1Var2.Y6(), 0L, 0L, photoViewer.k4.k7(), photoViewer.k4.y5);
                    return;
                }
                if (vt6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = vt6Var.I;
                    String str4 = vt6Var.c;
                    long a2 = photoViewer.k4.a();
                    hw1 hw1Var3 = photoViewer.k4;
                    ifa.Y(accountInstance2, str3, str4, null, a2, ca7Var3, hw1Var3.m4, wv1Var2, vt6Var.n, vt6Var.r, null, vt6Var.x, ca7Var4, wmcVar, z, i, z3, vt6Var.a, hw1Var3.Y6(), 0L, 0L, photoViewer.k4.k7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            hw1 hw1Var4 = photoViewer.k4;
            if (wmcVar != null) {
                k5 accountInstance3 = hw1Var4.getAccountInstance();
                String str5 = vt6Var.I;
                long a3 = photoViewer.k4.a();
                hw1 hw1Var5 = photoViewer.k4;
                ca7 ca7Var5 = hw1Var5.m4;
                ArrayList arrayList = vt6Var.n;
                ca7 ca7Var6 = ca7Var2;
                int i2 = vt6Var.x;
                boolean z4 = vt6Var.M;
                ifa.a0(i2, i, a3, 0L, 0L, photoViewer.k4.k7(), accountInstance3, wv1Var2, ca7Var3, ca7Var5, ca7Var6, photoViewer.k4.y5, hw1Var5.Y6(), wmcVar, vt6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            ca7 ca7Var7 = ca7Var2;
            k5 accountInstance4 = hw1Var4.getAccountInstance();
            String str6 = vt6Var.I;
            long a4 = photoViewer.k4.a();
            hw1 hw1Var6 = photoViewer.k4;
            ca7 ca7Var8 = hw1Var6.m4;
            ArrayList arrayList2 = vt6Var.n;
            int i3 = vt6Var.x;
            boolean z5 = vt6Var.M;
            ifa.a0(i3, i, a4, 0L, 0L, photoViewer.k4.k7(), accountInstance4, wv1Var2, ca7Var3, ca7Var8, ca7Var7, photoViewer.k4.y5, hw1Var6.Y6(), null, vt6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // nk8, uk8
    public final boolean h() {
        return false;
    }

    @Override // nk8, uk8
    public final ys5 k(int i) {
        return this.a;
    }

    @Override // nk8, uk8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // nk8, uk8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
