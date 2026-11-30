// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uf8 extends gg8 {
    public final pp5 a;
    public final /* synthetic */ mg8 b;
    public final /* synthetic */ a77 c;
    public final /* synthetic */ uq6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public uf8(PhotoViewer photoViewer, mg8 mg8Var, a77 a77Var, uq6 uq6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = mg8Var;
        this.c = a77Var;
        this.d = uq6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        e0(nicVar, z, i2, false, z2);
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        mg8 mg8Var = this.b;
        if (mg8Var != null) {
            return mg8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // gg8, mg8
    public final a77 V() {
        return this.c;
    }

    @Override // gg8, mg8
    public final void c(nic nicVar) {
        uq6 uq6Var = this.d;
        if (uq6Var.w || uq6Var.v || uq6Var.u || nicVar != null || !TextUtils.isEmpty(uq6Var.a)) {
            e0(nicVar, false, 0, true, false);
        }
    }

    public final void e0(nic nicVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            ru1 ru1Var = null;
            a77 a77Var = this.c;
            a77 a77Var2 = z2 ? a77Var : null;
            uq6 uq6Var = this.d;
            if (a77Var2 != null && !TextUtils.isEmpty(uq6Var.a)) {
                a77Var2.y1 = uq6Var.a;
                a77Var2.z1 = uq6Var.n;
            }
            if (z2 || a77Var == null) {
                cv1 cv1Var = photoViewer.k4;
                a77Var = cv1Var.F5;
                ru1Var = cv1Var.D5;
            }
            ru1 ru1Var2 = ru1Var;
            a77 a77Var3 = a77Var;
            if (!uq6Var.b) {
                a77 a77Var4 = a77Var2;
                if (uq6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = uq6Var.h;
                    String str2 = uq6Var.c;
                    long a = photoViewer.k4.a();
                    cv1 cv1Var2 = photoViewer.k4;
                    kba.Y(accountInstance, str, str2, null, a, a77Var3, cv1Var2.m4, ru1Var2, uq6Var.n, uq6Var.r, null, uq6Var.x, a77Var4, nicVar, z, i, z3, uq6Var.a, cv1Var2.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
                    return;
                }
                if (uq6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = uq6Var.I;
                    String str4 = uq6Var.c;
                    long a2 = photoViewer.k4.a();
                    cv1 cv1Var3 = photoViewer.k4;
                    kba.Y(accountInstance2, str3, str4, null, a2, a77Var3, cv1Var3.m4, ru1Var2, uq6Var.n, uq6Var.r, null, uq6Var.x, a77Var4, nicVar, z, i, z3, uq6Var.a, cv1Var3.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            cv1 cv1Var4 = photoViewer.k4;
            if (nicVar != null) {
                k5 accountInstance3 = cv1Var4.getAccountInstance();
                String str5 = uq6Var.I;
                long a3 = photoViewer.k4.a();
                cv1 cv1Var5 = photoViewer.k4;
                a77 a77Var5 = cv1Var5.m4;
                ArrayList arrayList = uq6Var.n;
                a77 a77Var6 = a77Var2;
                int i2 = uq6Var.x;
                boolean z4 = uq6Var.M;
                kba.a0(i2, i, a3, 0L, 0L, photoViewer.k4.i7(), accountInstance3, ru1Var2, a77Var3, a77Var5, a77Var6, photoViewer.k4.y5, cv1Var5.W6(), nicVar, uq6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            a77 a77Var7 = a77Var2;
            k5 accountInstance4 = cv1Var4.getAccountInstance();
            String str6 = uq6Var.I;
            long a4 = photoViewer.k4.a();
            cv1 cv1Var6 = photoViewer.k4;
            a77 a77Var8 = cv1Var6.m4;
            ArrayList arrayList2 = uq6Var.n;
            int i3 = uq6Var.x;
            boolean z5 = uq6Var.M;
            kba.a0(i3, i, a4, 0L, 0L, photoViewer.k4.i7(), accountInstance4, ru1Var2, a77Var3, a77Var8, a77Var7, photoViewer.k4.y5, cv1Var6.W6(), null, uq6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // gg8, mg8
    public final boolean h() {
        return false;
    }

    @Override // gg8, mg8
    public final pp5 k(int i) {
        return this.a;
    }

    @Override // gg8, mg8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // gg8, mg8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
