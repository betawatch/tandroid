// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements lmc, vd, r03, lgb, ue6, zi7, w57, ew2, OnSuccessListener, kza {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c61(ko8 ko8Var, int i) {
        this.a = (byte) 5;
        this.c = ko8Var;
        this.b = i;
    }

    @Override // lmc
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                d61 d61Var = (d61) obj;
                ArrayList arrayList2 = d61Var.k;
                ArrayList arrayList3 = d61Var.j;
                if (z) {
                    d61Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    d61Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                d61Var.e.run();
                break;
            default:
                nj4 nj4Var = (nj4) obj;
                LongSparseIntArray longSparseIntArray = nj4Var.I;
                nj4Var.E = i;
                if (z) {
                    nj4Var.v0(nj4Var.G, arrayList, true);
                    nj4Var.G = arrayList;
                    for (int i3 = 0; i3 < nj4Var.G.size(); i3++) {
                        nj4Var.H.remove(nj4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!si3.B(keyAt) && !nj4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    nj4Var.v0(nj4Var.H, arrayList, false);
                    nj4Var.H = arrayList;
                    for (int i6 = 0; i6 < nj4Var.H.size(); i6++) {
                        Long l = (Long) nj4Var.H.get(i6);
                        nj4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                nj4Var.n0();
                nj4Var.m0(false);
                nj4Var.D0();
                break;
        }
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((lp8) obj).i0((y00) this.c, this.b);
    }

    @Override // zi7
    public final boolean b(TLRPC.TL_error tL_error) {
        y26 y26Var = (y26) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            y26Var.setOnDismissListener(new u26(y26Var, this.b, b));
        }
        y26Var.dismiss();
        return false;
    }

    @Override // kza
    public final void e(fza fzaVar, float f, float f2) {
        nza nzaVar = (nza) this.c;
        if (nzaVar.d || nzaVar.e || nzaVar.f || !this.b) {
            return;
        }
        nzaVar.c(f, f2);
    }

    @Override // lgb
    public final void i(boolean z) {
        lj3 lj3Var = (lj3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = lj3Var.b == 1;
        egb egbVar = lj3Var.s;
        if (z2) {
            if (!egbVar.z) {
                return;
            }
        } else if (!egbVar.p) {
            return;
        }
        egbVar.S(z2);
    }

    @Override // ue6
    public final void invoke(Object obj) {
        ((yo8) obj).D(((ko8) this.c).a, this.b ? 1 : 0);
    }

    @Override // w57
    public final Object k(g47 g47Var, d37 d37Var, int i) {
        long n;
        int i2;
        byte b = this.a;
        long j = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    li9 u = bv5.u(nz6.a(d37Var.c, (Bundle) obj));
                    if (z) {
                        n = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        g47Var.t();
                        int l0 = g47Var.t.l0();
                        g47Var.t();
                        n = g47Var.t.n();
                        i2 = l0;
                    }
                    return g47Var.o(d37Var, u, i2, n);
                } catch (RuntimeException e) {
                    nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return rye.b(e);
                }
            default:
                try {
                    bv5 a = o41.a((IBinder) obj);
                    yu5 p = bv5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(nz6.a(d37Var.c, bundle));
                    }
                    li9 f = p.f();
                    if (!z) {
                        g47Var.t();
                        i3 = g47Var.t.l0();
                        g47Var.t();
                        j = g47Var.t.n();
                    }
                    return g47Var.o(d37Var, f, i3, j);
                } catch (RuntimeException e2) {
                    nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return rye.b(e2);
                }
        }
    }

    @Override // r03
    public final void m(long j) {
        io ioVar = ((ee2) this.c).a.C3;
        if (ioVar != null) {
            ioVar.t(ki6.M((int) j, this.b), true, true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((l81) obj).s0(z);
                break;
            case 2:
                gw1 gw1Var = (gw1) obj;
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null) {
                    if (!z) {
                        ws1Var.H();
                        break;
                    } else {
                        gw1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                xf5 xf5Var = ((ze5) obj).b;
                xf5Var.P2.C(0, null);
                xf5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                f0a f0aVar = (f0a) obj;
                f0aVar.c.C(0, null);
                f0aVar.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = g8f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public /* synthetic */ c61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
