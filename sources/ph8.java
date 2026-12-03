// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ph8 extends bi8 {
    public final gr5 a;
    public final /* synthetic */ hi8 b;
    public final /* synthetic */ t87 c;
    public final /* synthetic */ ls6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public ph8(PhotoViewer photoViewer, hi8 hi8Var, t87 t87Var, ls6 ls6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = hi8Var;
        this.c = t87Var;
        this.d = ls6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        e0(pkcVar, z, i2, false, z2);
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        hi8 hi8Var = this.b;
        if (hi8Var != null) {
            return hi8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // bi8, hi8
    public final t87 V() {
        return this.c;
    }

    @Override // bi8, hi8
    public final void c(pkc pkcVar) {
        ls6 ls6Var = this.d;
        if (ls6Var.w || ls6Var.v || ls6Var.u || pkcVar != null || !TextUtils.isEmpty(ls6Var.a)) {
            e0(pkcVar, false, 0, true, false);
        }
    }

    public final void e0(pkc pkcVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            qv1 qv1Var = null;
            t87 t87Var = this.c;
            t87 t87Var2 = z2 ? t87Var : null;
            ls6 ls6Var = this.d;
            if (t87Var2 != null && !TextUtils.isEmpty(ls6Var.a)) {
                t87Var2.y1 = ls6Var.a;
                t87Var2.z1 = ls6Var.n;
            }
            if (z2 || t87Var == null) {
                bw1 bw1Var = photoViewer.k4;
                t87Var = bw1Var.F5;
                qv1Var = bw1Var.D5;
            }
            qv1 qv1Var2 = qv1Var;
            t87 t87Var3 = t87Var;
            if (!ls6Var.b) {
                t87 t87Var4 = t87Var2;
                if (ls6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = ls6Var.h;
                    String str2 = ls6Var.c;
                    long a = photoViewer.k4.a();
                    bw1 bw1Var2 = photoViewer.k4;
                    dda.Y(accountInstance, str, str2, null, a, t87Var3, bw1Var2.m4, qv1Var2, ls6Var.n, ls6Var.r, null, ls6Var.x, t87Var4, pkcVar, z, i, z3, ls6Var.a, bw1Var2.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                if (ls6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = ls6Var.I;
                    String str4 = ls6Var.c;
                    long a2 = photoViewer.k4.a();
                    bw1 bw1Var3 = photoViewer.k4;
                    dda.Y(accountInstance2, str3, str4, null, a2, t87Var3, bw1Var3.m4, qv1Var2, ls6Var.n, ls6Var.r, null, ls6Var.x, t87Var4, pkcVar, z, i, z3, ls6Var.a, bw1Var3.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            bw1 bw1Var4 = photoViewer.k4;
            if (pkcVar != null) {
                k5 accountInstance3 = bw1Var4.getAccountInstance();
                String str5 = ls6Var.I;
                long a3 = photoViewer.k4.a();
                bw1 bw1Var5 = photoViewer.k4;
                t87 t87Var5 = bw1Var5.m4;
                ArrayList arrayList = ls6Var.n;
                t87 t87Var6 = t87Var2;
                int i2 = ls6Var.x;
                boolean z4 = ls6Var.M;
                dda.a0(i2, i, a3, 0L, 0L, photoViewer.k4.j7(), accountInstance3, qv1Var2, t87Var3, t87Var5, t87Var6, photoViewer.k4.y5, bw1Var5.X6(), pkcVar, ls6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            t87 t87Var7 = t87Var2;
            k5 accountInstance4 = bw1Var4.getAccountInstance();
            String str6 = ls6Var.I;
            long a4 = photoViewer.k4.a();
            bw1 bw1Var6 = photoViewer.k4;
            t87 t87Var8 = bw1Var6.m4;
            ArrayList arrayList2 = ls6Var.n;
            int i3 = ls6Var.x;
            boolean z5 = ls6Var.M;
            dda.a0(i3, i, a4, 0L, 0L, photoViewer.k4.j7(), accountInstance4, qv1Var2, t87Var3, t87Var8, t87Var7, photoViewer.k4.y5, bw1Var6.X6(), null, ls6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // bi8, hi8
    public final boolean h() {
        return false;
    }

    @Override // bi8, hi8
    public final gr5 k(int i) {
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
