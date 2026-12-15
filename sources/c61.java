// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements imc, vd, r03, jgb, se6, xi7, u57, ew2, OnSuccessListener, iza {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c61(io8 io8Var, int i) {
        this.a = (byte) 5;
        this.c = io8Var;
        this.b = i;
    }

    @Override // imc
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
        ((jp8) obj).i0((y00) this.c, this.b);
    }

    @Override // xi7
    public final boolean b(TLRPC.TL_error tL_error) {
        w26 w26Var = (w26) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            w26Var.setOnDismissListener(new s26(w26Var, this.b, b));
        }
        w26Var.dismiss();
        return false;
    }

    @Override // iza
    public final void e(dza dzaVar, float f, float f2) {
        lza lzaVar = (lza) this.c;
        if (lzaVar.d || lzaVar.e || lzaVar.f || !this.b) {
            return;
        }
        lzaVar.c(f, f2);
    }

    @Override // jgb
    public final void i(boolean z) {
        lj3 lj3Var = (lj3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = lj3Var.b == 1;
        cgb cgbVar = lj3Var.s;
        if (z2) {
            if (!cgbVar.z) {
                return;
            }
        } else if (!cgbVar.p) {
            return;
        }
        cgbVar.S(z2);
    }

    @Override // se6
    public final void invoke(Object obj) {
        ((wo8) obj).D(((io8) this.c).a, this.b ? 1 : 0);
    }

    @Override // u57
    public final Object k(e47 e47Var, b37 b37Var, int i) {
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
                    ji9 u = zu5.u(lz6.a(b37Var.c, (Bundle) obj));
                    if (z) {
                        n = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        e47Var.t();
                        int l0 = e47Var.t.l0();
                        e47Var.t();
                        n = e47Var.t.n();
                        i2 = l0;
                    }
                    return e47Var.o(b37Var, u, i2, n);
                } catch (RuntimeException e) {
                    lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return pye.b(e);
                }
            default:
                try {
                    zu5 a = o41.a((IBinder) obj);
                    wu5 p = zu5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(lz6.a(b37Var.c, bundle));
                    }
                    ji9 f = p.f();
                    if (!z) {
                        e47Var.t();
                        i3 = e47Var.t.l0();
                        e47Var.t();
                        j = e47Var.t.n();
                    }
                    return e47Var.o(b37Var, f, i3, j);
                } catch (RuntimeException e2) {
                    lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return pye.b(e2);
                }
        }
    }

    @Override // r03
    public final void m(long j) {
        io ioVar = ((ee2) this.c).a.C3;
        if (ioVar != null) {
            ioVar.t(ii6.M((int) j, this.b), true, true);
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
                vf5 vf5Var = ((xe5) obj).b;
                vf5Var.P2.C(0, null);
                vf5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                d0a d0aVar = (d0a) obj;
                d0aVar.c.C(0, null);
                d0aVar.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = e8f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public /* synthetic */ c61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
