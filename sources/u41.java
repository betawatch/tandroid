// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u41 implements xfc, fd, ly2, gab, ha6, qe7, u17, xt2, OnSuccessListener, lta {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u41(xi8 xi8Var, int i) {
        this.a = (byte) 5;
        this.c = xi8Var;
        this.b = i;
    }

    @Override // xfc
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                v41 v41Var = (v41) obj;
                ArrayList arrayList2 = v41Var.k;
                ArrayList arrayList3 = v41Var.j;
                if (z) {
                    v41Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    v41Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                v41Var.e.run();
                break;
            default:
                qg4 qg4Var = (qg4) obj;
                LongSparseIntArray longSparseIntArray = qg4Var.I;
                qg4Var.E = i;
                if (z) {
                    qg4Var.t0(qg4Var.G, arrayList, true);
                    qg4Var.G = arrayList;
                    for (int i3 = 0; i3 < qg4Var.G.size(); i3++) {
                        qg4Var.H.remove(qg4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!ig3.B(keyAt) && !qg4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    qg4Var.t0(qg4Var.H, arrayList, false);
                    qg4Var.H = arrayList;
                    for (int i6 = 0; i6 < qg4Var.H.size(); i6++) {
                        Long l = (Long) qg4Var.H.get(i6);
                        qg4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                qg4Var.l0();
                qg4Var.k0(false);
                qg4Var.B0();
                break;
        }
    }

    @Override // xt2
    public final void accept(Object obj) {
        ((yj8) obj).i0((nz) this.c, this.b);
    }

    @Override // qe7
    public final boolean b(TLRPC.TL_error tL_error) {
        ny5 ny5Var = (ny5) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            ny5Var.setOnDismissListener(new jy5(ny5Var, this.b, b));
        }
        ny5Var.dismiss();
        return false;
    }

    @Override // lta
    public final void e(hta htaVar, float f, float f2) {
        nta ntaVar = (nta) this.c;
        if (ntaVar.d || ntaVar.e || ntaVar.f || !this.b) {
            return;
        }
        ntaVar.c(f, f2);
    }

    @Override // ha6
    public final void invoke(Object obj) {
        ((lj8) obj).D(((xi8) this.c).a, this.b ? 1 : 0);
    }

    @Override // gab
    public final void j(boolean z) {
        bh3 bh3Var = (bh3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = bh3Var.b == 1;
        z9b z9bVar = bh3Var.s;
        if (z2) {
            if (!z9bVar.z) {
                return;
            }
        } else if (!z9bVar.p) {
            return;
        }
        z9bVar.S(z2);
    }

    @Override // u17
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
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
                    yc9 u = sq5.u(lv6.a(cz6Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        d07Var.t();
                        int l0 = d07Var.t.l0();
                        d07Var.t();
                        k = d07Var.t.k();
                        i2 = l0;
                    }
                    return d07Var.o(cz6Var, u, i2, k);
                } catch (RuntimeException e) {
                    xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return zre.b(e);
                }
            default:
                try {
                    sq5 a = g31.a((IBinder) obj);
                    pq5 p = sq5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(lv6.a(cz6Var.c, bundle));
                    }
                    yc9 f = p.f();
                    if (!z) {
                        d07Var.t();
                        i3 = d07Var.t.l0();
                        d07Var.t();
                        j = d07Var.t.k();
                    }
                    return d07Var.o(cz6Var, f, i3, j);
                } catch (RuntimeException e2) {
                    xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return zre.b(e2);
                }
        }
    }

    @Override // ly2
    public final void o(long j) {
        hn hnVar = ((lc2) this.c).a.z3;
        if (hnVar != null) {
            hnVar.t(xd6.M((int) j, this.b), true, true);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = c1f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((a71) obj).q0(z);
                break;
            case 2:
                cv1 cv1Var = (cv1) obj;
                pr1 pr1Var = cv1Var.a0;
                if (pr1Var != null) {
                    if (!z) {
                        pr1Var.G();
                        break;
                    } else {
                        cv1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                lb5 lb5Var = ((na5) obj).b;
                lb5Var.T2.C(0, null);
                lb5Var.d1().j(z ? 101 : 40, 0L, null);
                break;
            default:
                vu9 vu9Var = (vu9) obj;
                vu9Var.c.C(0, null);
                vu9Var.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    public /* synthetic */ u41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
