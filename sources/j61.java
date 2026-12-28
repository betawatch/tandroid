// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j61 implements m7f, re, vz2, keb, we6, ti7, u57, nv2, OnSuccessListener, txa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j61(yn8 yn8Var, int i) {
        this.a = (byte) 5;
        this.c = yn8Var;
        this.b = i;
    }

    @Override // m7f
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                k61 k61Var = (k61) obj;
                ArrayList arrayList2 = k61Var.k;
                ArrayList arrayList3 = k61Var.j;
                if (z) {
                    k61Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    k61Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                k61Var.e.run();
                break;
            default:
                hk4 hk4Var = (hk4) obj;
                LongSparseIntArray longSparseIntArray = hk4Var.L;
                hk4Var.H = i;
                if (z) {
                    hk4Var.C0(hk4Var.J, arrayList, true);
                    hk4Var.J = arrayList;
                    for (int i3 = 0; i3 < hk4Var.J.size(); i3++) {
                        hk4Var.K.remove(hk4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!fj3.B(keyAt) && !hk4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    hk4Var.C0(hk4Var.K, arrayList, false);
                    hk4Var.K = arrayList;
                    for (int i6 = 0; i6 < hk4Var.K.size(); i6++) {
                        Long l = (Long) hk4Var.K.get(i6);
                        hk4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                hk4Var.u0();
                hk4Var.t0(false);
                hk4Var.K0();
                break;
        }
    }

    @Override // nv2
    public final void accept(Object obj) {
        ((ap8) obj).i0((n10) this.c, this.b);
    }

    @Override // ti7
    public final boolean b(TLRPC.TL_error tL_error) {
        g36 g36Var = (g36) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            g36Var.setOnDismissListener(new c36(g36Var, this.b, (byte) 1));
        }
        g36Var.dismiss();
        return false;
    }

    @Override // keb
    public final void c(boolean z) {
        zj3 zj3Var = (zj3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = zj3Var.b == 1;
        deb debVar = zj3Var.s;
        if (z2) {
            if (!debVar.z) {
                return;
            }
        } else if (!debVar.p) {
            return;
        }
        debVar.S(z2);
    }

    @Override // u57
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        long k;
        int i2;
        byte b = this.a;
        long j = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    oh9 u = dv5.u(nz6.a(c37Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        d47Var.t();
                        int l0 = d47Var.t.l0();
                        d47Var.t();
                        k = d47Var.t.k();
                        i2 = l0;
                    }
                    return d47Var.o(c37Var, u, i2, k);
                } catch (RuntimeException e) {
                    cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return bmh.b(e);
                }
            default:
                try {
                    dv5 a = w41.a((IBinder) obj);
                    bv5 p = dv5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(nz6.a(c37Var.c, bundle));
                    }
                    oh9 g = p.g();
                    if (!z) {
                        d47Var.t();
                        i3 = d47Var.t.l0();
                        d47Var.t();
                        j = d47Var.t.k();
                    }
                    return d47Var.o(c37Var, g, i3, j);
                } catch (RuntimeException e2) {
                    cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return bmh.b(e2);
                }
        }
    }

    @Override // txa
    public final void i(pxa pxaVar, float f, float f2) {
        vxa vxaVar = (vxa) this.c;
        if (vxaVar.d || vxaVar.e || vxaVar.f || !this.b) {
            return;
        }
        vxaVar.c(f, f2);
    }

    @Override // we6
    public final void invoke(Object obj) {
        ((no8) obj).E(((yn8) this.c).a, this.b ? 1 : 0);
    }

    @Override // vz2
    public final void l(long j) {
        uo uoVar = ((ud2) this.c).a.F3;
        if (uoVar != null) {
            uoVar.t(ki6.M((int) j, this.b), true, true);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = pvh.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((s81) obj).z0(z);
                break;
            case 2:
                yv1 yv1Var = (yv1) obj;
                rs1 rs1Var = yv1Var.e0;
                if (rs1Var != null) {
                    if (!z) {
                        rs1Var.I();
                        break;
                    } else {
                        yv1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                mg5 mg5Var = ((rf5) obj).b;
                mg5Var.S2.C(0, null);
                mg5Var.Y0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                kz9 kz9Var = (kz9) obj;
                kz9Var.c.C(0, null);
                kz9Var.M.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    public /* synthetic */ j61(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
