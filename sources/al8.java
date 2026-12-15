// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class al8 extends ol8 {
    public final tt5 a;
    public final /* synthetic */ ul8 b;
    public final /* synthetic */ xa7 c;
    public final /* synthetic */ qu6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public al8(PhotoViewer photoViewer, ul8 ul8Var, xa7 xa7Var, qu6 qu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ul8Var;
        this.c = xa7Var;
        this.d = qu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // ol8, ul8
    public final void L(int i, qoc qocVar, boolean z, int i2, int i3, boolean z2) {
        e0(qocVar, z, i2, false, z2);
    }

    @Override // ol8, ul8
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ul8 ul8Var = this.b;
        if (ul8Var != null) {
            return ul8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // ol8, ul8
    public final xa7 V() {
        return this.c;
    }

    @Override // ol8, ul8
    public final void c(qoc qocVar) {
        qu6 qu6Var = this.d;
        if (qu6Var.w || qu6Var.v || qu6Var.u || qocVar != null || !TextUtils.isEmpty(qu6Var.a)) {
            e0(qocVar, false, 0, true, false);
        }
    }

    public final void e0(qoc qocVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            vv1 vv1Var = null;
            xa7 xa7Var = this.c;
            xa7 xa7Var2 = z2 ? xa7Var : null;
            qu6 qu6Var = this.d;
            if (xa7Var2 != null && !TextUtils.isEmpty(qu6Var.a)) {
                xa7Var2.y1 = qu6Var.a;
                xa7Var2.z1 = qu6Var.n;
            }
            if (z2 || xa7Var == null) {
                gw1 gw1Var = photoViewer.k4;
                xa7Var = gw1Var.F5;
                vv1Var = gw1Var.D5;
            }
            vv1 vv1Var2 = vv1Var;
            xa7 xa7Var3 = xa7Var;
            if (!qu6Var.b) {
                xa7 xa7Var4 = xa7Var2;
                if (qu6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = qu6Var.h;
                    String str2 = qu6Var.c;
                    long a = photoViewer.k4.a();
                    gw1 gw1Var2 = photoViewer.k4;
                    nga.Y(accountInstance, str, str2, null, a, xa7Var3, gw1Var2.m4, vv1Var2, qu6Var.n, qu6Var.r, null, qu6Var.x, xa7Var4, qocVar, z, i, z3, qu6Var.a, gw1Var2.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
                    return;
                }
                if (qu6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = qu6Var.I;
                    String str4 = qu6Var.c;
                    long a2 = photoViewer.k4.a();
                    gw1 gw1Var3 = photoViewer.k4;
                    nga.Y(accountInstance2, str3, str4, null, a2, xa7Var3, gw1Var3.m4, vv1Var2, qu6Var.n, qu6Var.r, null, qu6Var.x, xa7Var4, qocVar, z, i, z3, qu6Var.a, gw1Var3.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            gw1 gw1Var4 = photoViewer.k4;
            if (qocVar != null) {
                k5 accountInstance3 = gw1Var4.getAccountInstance();
                String str5 = qu6Var.I;
                long a3 = photoViewer.k4.a();
                gw1 gw1Var5 = photoViewer.k4;
                xa7 xa7Var5 = gw1Var5.m4;
                ArrayList arrayList = qu6Var.n;
                xa7 xa7Var6 = xa7Var2;
                int i2 = qu6Var.x;
                boolean z4 = qu6Var.M;
                nga.a0(i2, i, a3, 0L, 0L, photoViewer.k4.i7(), accountInstance3, vv1Var2, xa7Var3, xa7Var5, xa7Var6, photoViewer.k4.y5, gw1Var5.W6(), qocVar, qu6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            xa7 xa7Var7 = xa7Var2;
            k5 accountInstance4 = gw1Var4.getAccountInstance();
            String str6 = qu6Var.I;
            long a4 = photoViewer.k4.a();
            gw1 gw1Var6 = photoViewer.k4;
            xa7 xa7Var8 = gw1Var6.m4;
            ArrayList arrayList2 = qu6Var.n;
            int i3 = qu6Var.x;
            boolean z5 = qu6Var.M;
            nga.a0(i3, i, a4, 0L, 0L, photoViewer.k4.i7(), accountInstance4, vv1Var2, xa7Var3, xa7Var8, xa7Var7, photoViewer.k4.y5, gw1Var6.W6(), null, qu6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // ol8, ul8
    public final boolean h() {
        return false;
    }

    @Override // ol8, ul8
    public final tt5 k(int i) {
        return this.a;
    }

    @Override // ol8, ul8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // ol8, ul8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
