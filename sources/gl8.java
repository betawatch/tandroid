// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gl8 extends ul8 {
    public final yt5 a;
    public final /* synthetic */ am8 b;
    public final /* synthetic */ db7 c;
    public final /* synthetic */ wu6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public gl8(PhotoViewer photoViewer, am8 am8Var, db7 db7Var, wu6 wu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = am8Var;
        this.c = db7Var;
        this.d = wu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // ul8, am8
    public final void L(int i, bpc bpcVar, boolean z, int i2, int i3, boolean z2) {
        e0(bpcVar, z, i2, false, z2);
    }

    @Override // ul8, am8
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        am8 am8Var = this.b;
        if (am8Var != null) {
            return am8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // ul8, am8
    public final db7 V() {
        return this.c;
    }

    @Override // ul8, am8
    public final void c(bpc bpcVar) {
        wu6 wu6Var = this.d;
        if (wu6Var.w || wu6Var.v || wu6Var.u || bpcVar != null || !TextUtils.isEmpty(wu6Var.a)) {
            e0(bpcVar, false, 0, true, false);
        }
    }

    public final void e0(bpc bpcVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            vv1 vv1Var = null;
            db7 db7Var = this.c;
            db7 db7Var2 = z2 ? db7Var : null;
            wu6 wu6Var = this.d;
            if (db7Var2 != null && !TextUtils.isEmpty(wu6Var.a)) {
                db7Var2.y1 = wu6Var.a;
                db7Var2.z1 = wu6Var.n;
            }
            if (z2 || db7Var == null) {
                gw1 gw1Var = photoViewer.k4;
                db7Var = gw1Var.F5;
                vv1Var = gw1Var.D5;
            }
            vv1 vv1Var2 = vv1Var;
            db7 db7Var3 = db7Var;
            if (!wu6Var.b) {
                db7 db7Var4 = db7Var2;
                if (wu6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = wu6Var.h;
                    String str2 = wu6Var.c;
                    long a = photoViewer.k4.a();
                    gw1 gw1Var2 = photoViewer.k4;
                    tga.Y(accountInstance, str, str2, null, a, db7Var3, gw1Var2.m4, vv1Var2, wu6Var.n, wu6Var.r, null, wu6Var.x, db7Var4, bpcVar, z, i, z3, wu6Var.a, gw1Var2.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
                    return;
                }
                if (wu6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = wu6Var.I;
                    String str4 = wu6Var.c;
                    long a2 = photoViewer.k4.a();
                    gw1 gw1Var3 = photoViewer.k4;
                    tga.Y(accountInstance2, str3, str4, null, a2, db7Var3, gw1Var3.m4, vv1Var2, wu6Var.n, wu6Var.r, null, wu6Var.x, db7Var4, bpcVar, z, i, z3, wu6Var.a, gw1Var3.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            gw1 gw1Var4 = photoViewer.k4;
            if (bpcVar != null) {
                k5 accountInstance3 = gw1Var4.getAccountInstance();
                String str5 = wu6Var.I;
                long a3 = photoViewer.k4.a();
                gw1 gw1Var5 = photoViewer.k4;
                db7 db7Var5 = gw1Var5.m4;
                ArrayList arrayList = wu6Var.n;
                db7 db7Var6 = db7Var2;
                int i2 = wu6Var.x;
                boolean z4 = wu6Var.M;
                tga.a0(i2, i, a3, 0L, 0L, photoViewer.k4.i7(), accountInstance3, vv1Var2, db7Var3, db7Var5, db7Var6, photoViewer.k4.y5, gw1Var5.W6(), bpcVar, wu6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            db7 db7Var7 = db7Var2;
            k5 accountInstance4 = gw1Var4.getAccountInstance();
            String str6 = wu6Var.I;
            long a4 = photoViewer.k4.a();
            gw1 gw1Var6 = photoViewer.k4;
            db7 db7Var8 = gw1Var6.m4;
            ArrayList arrayList2 = wu6Var.n;
            int i3 = wu6Var.x;
            boolean z5 = wu6Var.M;
            tga.a0(i3, i, a4, 0L, 0L, photoViewer.k4.i7(), accountInstance4, vv1Var2, db7Var3, db7Var8, db7Var7, photoViewer.k4.y5, gw1Var6.W6(), null, wu6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // ul8, am8
    public final boolean h() {
        return false;
    }

    @Override // ul8, am8
    public final yt5 k(int i) {
        return this.a;
    }

    @Override // ul8, am8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // ul8, am8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
