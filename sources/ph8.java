// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ph8 extends bi8 {
    public final hr5 a;
    public final /* synthetic */ hi8 b;
    public final /* synthetic */ u87 c;
    public final /* synthetic */ ms6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public ph8(PhotoViewer photoViewer, hi8 hi8Var, u87 u87Var, ms6 ms6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = hi8Var;
        this.c = u87Var;
        this.d = ms6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        e0(pkcVar, z, i2, false, z2);
    }

    @Override // bi8, hi8
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hi8 hi8Var = this.b;
        if (hi8Var != null) {
            return hi8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // bi8, hi8
    public final u87 V() {
        return this.c;
    }

    @Override // bi8, hi8
    public final void c(pkc pkcVar) {
        ms6 ms6Var = this.d;
        if (ms6Var.w || ms6Var.v || ms6Var.u || pkcVar != null || !TextUtils.isEmpty(ms6Var.a)) {
            e0(pkcVar, false, 0, true, false);
        }
    }

    public final void e0(pkc pkcVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            rv1 rv1Var = null;
            u87 u87Var = this.c;
            u87 u87Var2 = z2 ? u87Var : null;
            ms6 ms6Var = this.d;
            if (u87Var2 != null && !TextUtils.isEmpty(ms6Var.a)) {
                u87Var2.y1 = ms6Var.a;
                u87Var2.z1 = ms6Var.n;
            }
            if (z2 || u87Var == null) {
                cw1 cw1Var = photoViewer.k4;
                u87Var = cw1Var.F5;
                rv1Var = cw1Var.D5;
            }
            rv1 rv1Var2 = rv1Var;
            u87 u87Var3 = u87Var;
            if (!ms6Var.b) {
                u87 u87Var4 = u87Var2;
                if (ms6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = ms6Var.h;
                    String str2 = ms6Var.c;
                    long a = photoViewer.k4.a();
                    cw1 cw1Var2 = photoViewer.k4;
                    dda.Y(accountInstance, str, str2, null, a, u87Var3, cw1Var2.m4, rv1Var2, ms6Var.n, ms6Var.r, null, ms6Var.x, u87Var4, pkcVar, z, i, z3, ms6Var.a, cw1Var2.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                if (ms6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = ms6Var.I;
                    String str4 = ms6Var.c;
                    long a2 = photoViewer.k4.a();
                    cw1 cw1Var3 = photoViewer.k4;
                    dda.Y(accountInstance2, str3, str4, null, a2, u87Var3, cw1Var3.m4, rv1Var2, ms6Var.n, ms6Var.r, null, ms6Var.x, u87Var4, pkcVar, z, i, z3, ms6Var.a, cw1Var3.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            cw1 cw1Var4 = photoViewer.k4;
            if (pkcVar != null) {
                k5 accountInstance3 = cw1Var4.getAccountInstance();
                String str5 = ms6Var.I;
                long a3 = photoViewer.k4.a();
                cw1 cw1Var5 = photoViewer.k4;
                u87 u87Var5 = cw1Var5.m4;
                ArrayList arrayList = ms6Var.n;
                u87 u87Var6 = u87Var2;
                int i2 = ms6Var.x;
                boolean z4 = ms6Var.M;
                dda.a0(i2, i, a3, 0L, 0L, photoViewer.k4.j7(), accountInstance3, rv1Var2, u87Var3, u87Var5, u87Var6, photoViewer.k4.y5, cw1Var5.X6(), pkcVar, ms6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            u87 u87Var7 = u87Var2;
            k5 accountInstance4 = cw1Var4.getAccountInstance();
            String str6 = ms6Var.I;
            long a4 = photoViewer.k4.a();
            cw1 cw1Var6 = photoViewer.k4;
            u87 u87Var8 = cw1Var6.m4;
            ArrayList arrayList2 = ms6Var.n;
            int i3 = ms6Var.x;
            boolean z5 = ms6Var.M;
            dda.a0(i3, i, a4, 0L, 0L, photoViewer.k4.j7(), accountInstance4, rv1Var2, u87Var3, u87Var8, u87Var7, photoViewer.k4.y5, cw1Var6.X6(), null, ms6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // bi8, hi8
    public final boolean h() {
        return false;
    }

    @Override // bi8, hi8
    public final hr5 k(int i) {
        return this.a;
    }

    @Override // bi8, hi8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // bi8, hi8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
