// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ks8 extends ws8 {
    public final vz5 a;
    public final /* synthetic */ ct8 b;
    public final /* synthetic */ qh7 c;
    public final /* synthetic */ l17 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public ks8(PhotoViewer photoViewer, ct8 ct8Var, qh7 qh7Var, l17 l17Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ct8Var;
        this.c = qh7Var;
        this.d = l17Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        e0(bzcVar, z, i2, false, z2);
    }

    @Override // ws8, ct8
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ct8 ct8Var = this.b;
        if (ct8Var != null) {
            return ct8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // ws8, ct8
    public final qh7 V() {
        return this.c;
    }

    @Override // ws8, ct8
    public final void c(bzc bzcVar) {
        l17 l17Var = this.d;
        if (l17Var.w || l17Var.v || l17Var.u || bzcVar != null || !TextUtils.isEmpty(l17Var.a)) {
            e0(bzcVar, false, 0, true, false);
        }
    }

    public final void e0(bzc bzcVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            lx1 lx1Var = null;
            qh7 qh7Var = this.c;
            qh7 qh7Var2 = z2 ? qh7Var : null;
            l17 l17Var = this.d;
            if (qh7Var2 != null && !TextUtils.isEmpty(l17Var.a)) {
                qh7Var2.y1 = l17Var.a;
                qh7Var2.z1 = l17Var.n;
            }
            if (z2 || qh7Var == null) {
                wx1 wx1Var = photoViewer.n4;
                qh7Var = wx1Var.J5;
                lx1Var = wx1Var.H5;
            }
            lx1 lx1Var2 = lx1Var;
            qh7 qh7Var3 = qh7Var;
            if (!l17Var.b) {
                qh7 qh7Var4 = qh7Var2;
                if (l17Var.h != null) {
                    k5 accountInstance = photoViewer.n4.getAccountInstance();
                    String str = l17Var.h;
                    String str2 = l17Var.c;
                    long a = photoViewer.n4.a();
                    wx1 wx1Var2 = photoViewer.n4;
                    epa.Y(accountInstance, str, str2, null, a, qh7Var3, wx1Var2.q4, lx1Var2, l17Var.n, l17Var.r, null, l17Var.x, qh7Var4, bzcVar, z, i, z3, l17Var.a, wx1Var2.e7(), 0L, 0L, photoViewer.n4.q7(), photoViewer.n4.C5);
                    return;
                }
                if (l17Var.I != null) {
                    k5 accountInstance2 = photoViewer.n4.getAccountInstance();
                    String str3 = l17Var.I;
                    String str4 = l17Var.c;
                    long a2 = photoViewer.n4.a();
                    wx1 wx1Var3 = photoViewer.n4;
                    epa.Y(accountInstance2, str3, str4, null, a2, qh7Var3, wx1Var3.q4, lx1Var2, l17Var.n, l17Var.r, null, l17Var.x, qh7Var4, bzcVar, z, i, z3, l17Var.a, wx1Var3.e7(), 0L, 0L, photoViewer.n4.q7(), photoViewer.n4.C5);
                    return;
                }
                return;
            }
            wx1 wx1Var4 = photoViewer.n4;
            if (bzcVar != null) {
                k5 accountInstance3 = wx1Var4.getAccountInstance();
                String str5 = l17Var.I;
                long a3 = photoViewer.n4.a();
                wx1 wx1Var5 = photoViewer.n4;
                qh7 qh7Var5 = wx1Var5.q4;
                ArrayList arrayList = l17Var.n;
                qh7 qh7Var6 = qh7Var2;
                int i2 = l17Var.x;
                boolean z4 = l17Var.M;
                epa.a0(i2, i, a3, 0L, 0L, photoViewer.n4.q7(), accountInstance3, lx1Var2, qh7Var3, qh7Var5, qh7Var6, photoViewer.n4.C5, wx1Var5.e7(), bzcVar, l17Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            qh7 qh7Var7 = qh7Var2;
            k5 accountInstance4 = wx1Var4.getAccountInstance();
            String str6 = l17Var.I;
            long a4 = photoViewer.n4.a();
            wx1 wx1Var6 = photoViewer.n4;
            qh7 qh7Var8 = wx1Var6.q4;
            ArrayList arrayList2 = l17Var.n;
            int i3 = l17Var.x;
            boolean z5 = l17Var.M;
            epa.a0(i3, i, a4, 0L, 0L, photoViewer.n4.q7(), accountInstance4, lx1Var2, qh7Var3, qh7Var8, qh7Var7, photoViewer.n4.C5, wx1Var6.e7(), null, l17Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // ws8, ct8
    public final boolean h() {
        return false;
    }

    @Override // ws8, ct8
    public final vz5 k(int i) {
        return this.a;
    }

    @Override // ws8, ct8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // ws8, ct8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
