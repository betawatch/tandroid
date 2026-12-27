// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gt8 extends st8 {
    public final qz5 a;
    public final /* synthetic */ yt8 b;
    public final /* synthetic */ vh7 c;
    public final /* synthetic */ t17 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public gt8(PhotoViewer photoViewer, yt8 yt8Var, vh7 vh7Var, t17 t17Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = yt8Var;
        this.c = vh7Var;
        this.d = t17Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        e0(sjeVar, z, i2, false, z2);
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yt8 yt8Var = this.b;
        if (yt8Var != null) {
            return yt8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // st8, yt8
    public final vh7 V() {
        return this.c;
    }

    @Override // st8, yt8
    public final void c(sje sjeVar) {
        t17 t17Var = this.d;
        if (t17Var.w || t17Var.v || t17Var.u || sjeVar != null || !TextUtils.isEmpty(t17Var.a)) {
            e0(sjeVar, false, 0, true, false);
        }
    }

    public final void e0(sje sjeVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            gx1 gx1Var = null;
            vh7 vh7Var = this.c;
            vh7 vh7Var2 = z2 ? vh7Var : null;
            t17 t17Var = this.d;
            if (vh7Var2 != null && !TextUtils.isEmpty(t17Var.a)) {
                vh7Var2.y1 = t17Var.a;
                vh7Var2.z1 = t17Var.n;
            }
            if (z2 || vh7Var == null) {
                rx1 rx1Var = photoViewer.n4;
                vh7Var = rx1Var.K5;
                gx1Var = rx1Var.I5;
            }
            gx1 gx1Var2 = gx1Var;
            vh7 vh7Var3 = vh7Var;
            if (!t17Var.b) {
                vh7 vh7Var4 = vh7Var2;
                if (t17Var.h != null) {
                    k5 accountInstance = photoViewer.n4.getAccountInstance();
                    String str = t17Var.h;
                    String str2 = t17Var.c;
                    long a = photoViewer.n4.a();
                    rx1 rx1Var2 = photoViewer.n4;
                    wpa.Y(accountInstance, str, str2, null, a, vh7Var3, rx1Var2.q4, gx1Var2, t17Var.n, t17Var.r, null, t17Var.x, vh7Var4, sjeVar, z, i, z3, t17Var.a, rx1Var2.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                if (t17Var.I != null) {
                    k5 accountInstance2 = photoViewer.n4.getAccountInstance();
                    String str3 = t17Var.I;
                    String str4 = t17Var.c;
                    long a2 = photoViewer.n4.a();
                    rx1 rx1Var3 = photoViewer.n4;
                    wpa.Y(accountInstance2, str3, str4, null, a2, vh7Var3, rx1Var3.q4, gx1Var2, t17Var.n, t17Var.r, null, t17Var.x, vh7Var4, sjeVar, z, i, z3, t17Var.a, rx1Var3.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                return;
            }
            rx1 rx1Var4 = photoViewer.n4;
            if (sjeVar != null) {
                k5 accountInstance3 = rx1Var4.getAccountInstance();
                String str5 = t17Var.I;
                long a3 = photoViewer.n4.a();
                rx1 rx1Var5 = photoViewer.n4;
                vh7 vh7Var5 = rx1Var5.q4;
                ArrayList arrayList = t17Var.n;
                vh7 vh7Var6 = vh7Var2;
                int i2 = t17Var.x;
                boolean z4 = t17Var.M;
                wpa.a0(i2, i, a3, 0L, 0L, photoViewer.n4.t7(), accountInstance3, gx1Var2, vh7Var3, vh7Var5, vh7Var6, photoViewer.n4.D5, rx1Var5.h7(), sjeVar, t17Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            vh7 vh7Var7 = vh7Var2;
            k5 accountInstance4 = rx1Var4.getAccountInstance();
            String str6 = t17Var.I;
            long a4 = photoViewer.n4.a();
            rx1 rx1Var6 = photoViewer.n4;
            vh7 vh7Var8 = rx1Var6.q4;
            ArrayList arrayList2 = t17Var.n;
            int i3 = t17Var.x;
            boolean z5 = t17Var.M;
            wpa.a0(i3, i, a4, 0L, 0L, photoViewer.n4.t7(), accountInstance4, gx1Var2, vh7Var3, vh7Var8, vh7Var7, photoViewer.n4.D5, rx1Var6.h7(), null, t17Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // st8, yt8
    public final boolean h() {
        return false;
    }

    @Override // st8, yt8
    public final qz5 k(int i) {
        return this.a;
    }

    @Override // st8, yt8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // st8, yt8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
