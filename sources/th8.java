// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class th8 extends ei8 {
    public final vq5 a;
    public final /* synthetic */ ki8 b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ ds6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public th8(PhotoViewer photoViewer, ki8 ki8Var, z77 z77Var, ds6 ds6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ki8Var;
        this.c = z77Var;
        this.d = ds6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override // ei8, ki8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        e0(bmfVar, z, i2, false, z2);
    }

    @Override // ei8, ki8
    public final li8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ki8 ki8Var = this.b;
        if (ki8Var != null) {
            return ki8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // ei8, ki8
    public final z77 V() {
        return this.c;
    }

    @Override // ei8, ki8
    public final void c(bmf bmfVar) {
        ds6 ds6Var = this.d;
        if (ds6Var.w || ds6Var.v || ds6Var.u || bmfVar != null || !TextUtils.isEmpty(ds6Var.a)) {
            e0(bmfVar, false, 0, true, false);
        }
    }

    public final void e0(bmf bmfVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            nu1 nu1Var = null;
            z77 z77Var = this.c;
            z77 z77Var2 = z2 ? z77Var : null;
            ds6 ds6Var = this.d;
            if (z77Var2 != null && !TextUtils.isEmpty(ds6Var.a)) {
                z77Var2.y1 = ds6Var.a;
                z77Var2.z1 = ds6Var.n;
            }
            if (z2 || z77Var == null) {
                wu1 wu1Var = photoViewer.n4;
                z77Var = wu1Var.K5;
                nu1Var = wu1Var.I5;
            }
            nu1 nu1Var2 = nu1Var;
            z77 z77Var3 = z77Var;
            if (!ds6Var.b) {
                z77 z77Var4 = z77Var2;
                if (ds6Var.h != null) {
                    l5 accountInstance = photoViewer.n4.getAccountInstance();
                    String str = ds6Var.h;
                    String str2 = ds6Var.c;
                    long a = photoViewer.n4.a();
                    wu1 wu1Var2 = photoViewer.n4;
                    hba.Y(accountInstance, str, str2, null, a, z77Var3, wu1Var2.q4, nu1Var2, ds6Var.n, ds6Var.r, null, ds6Var.x, z77Var4, bmfVar, z, i, z3, ds6Var.a, wu1Var2.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                if (ds6Var.I != null) {
                    l5 accountInstance2 = photoViewer.n4.getAccountInstance();
                    String str3 = ds6Var.I;
                    String str4 = ds6Var.c;
                    long a2 = photoViewer.n4.a();
                    wu1 wu1Var3 = photoViewer.n4;
                    hba.Y(accountInstance2, str3, str4, null, a2, z77Var3, wu1Var3.q4, nu1Var2, ds6Var.n, ds6Var.r, null, ds6Var.x, z77Var4, bmfVar, z, i, z3, ds6Var.a, wu1Var3.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                return;
            }
            wu1 wu1Var4 = photoViewer.n4;
            if (bmfVar != null) {
                l5 accountInstance3 = wu1Var4.getAccountInstance();
                String str5 = ds6Var.I;
                long a3 = photoViewer.n4.a();
                wu1 wu1Var5 = photoViewer.n4;
                z77 z77Var5 = wu1Var5.q4;
                ArrayList arrayList = ds6Var.n;
                z77 z77Var6 = z77Var2;
                int i2 = ds6Var.x;
                boolean z4 = ds6Var.M;
                hba.a0(i2, i, a3, 0L, 0L, photoViewer.n4.t7(), accountInstance3, nu1Var2, z77Var3, z77Var5, z77Var6, photoViewer.n4.D5, wu1Var5.h7(), null, bmfVar, ds6Var.a, str5, null, arrayList, null, z, z3, z4);
                return;
            }
            z77 z77Var7 = z77Var2;
            l5 accountInstance4 = wu1Var4.getAccountInstance();
            String str6 = ds6Var.I;
            long a4 = photoViewer.n4.a();
            wu1 wu1Var6 = photoViewer.n4;
            z77 z77Var8 = wu1Var6.q4;
            ArrayList arrayList2 = ds6Var.n;
            int i3 = ds6Var.x;
            boolean z5 = ds6Var.M;
            hba.a0(i3, i, a4, 0L, 0L, photoViewer.n4.t7(), accountInstance4, nu1Var2, z77Var3, z77Var8, z77Var7, photoViewer.n4.D5, wu1Var6.h7(), null, null, ds6Var.a, str6, null, arrayList2, null, z, z3, z5);
        }
    }

    @Override // ei8, ki8
    public final boolean h() {
        return false;
    }

    @Override // ei8, ki8
    public final vq5 k(int i) {
        return this.a;
    }

    @Override // ei8, ki8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // ei8, ki8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
