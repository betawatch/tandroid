// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r51 implements zhc, md, xz2, dcb, yb6, kg7, l37, kv2, OnSuccessListener, iva {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r51(sk8 sk8Var, int i) {
        this.a = (byte) 5;
        this.c = sk8Var;
        this.b = i;
    }

    @Override // zhc
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                s51 s51Var = (s51) obj;
                ArrayList arrayList2 = s51Var.k;
                ArrayList arrayList3 = s51Var.j;
                if (z) {
                    s51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    s51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                s51Var.e.run();
                break;
            default:
                gi4 gi4Var = (gi4) obj;
                LongSparseIntArray longSparseIntArray = gi4Var.I;
                gi4Var.E = i;
                if (z) {
                    gi4Var.u0(gi4Var.G, arrayList, true);
                    gi4Var.G = arrayList;
                    for (int i3 = 0; i3 < gi4Var.G.size(); i3++) {
                        gi4Var.H.remove(gi4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!uh3.B(keyAt) && !gi4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    gi4Var.u0(gi4Var.H, arrayList, false);
                    gi4Var.H = arrayList;
                    for (int i6 = 0; i6 < gi4Var.H.size(); i6++) {
                        Long l = (Long) gi4Var.H.get(i6);
                        gi4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                gi4Var.m0();
                gi4Var.l0(false);
                gi4Var.C0();
                break;
        }
    }

    @Override // kv2
    public final void accept(Object obj) {
        ((tl8) obj).i0((n00) this.c, this.b);
    }

    @Override // kg7
    public final boolean b(TLRPC.TL_error tL_error) {
        f06 f06Var = (f06) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            f06Var.setOnDismissListener(new b06(f06Var, this.b, b));
        }
        f06Var.dismiss();
        return false;
    }

    @Override // iva
    public final void d(eva evaVar, float f, float f2) {
        kva kvaVar = (kva) this.c;
        if (kvaVar.d || kvaVar.e || kvaVar.f || !this.b) {
            return;
        }
        kvaVar.c(f, f2);
    }

    @Override // yb6
    public final void invoke(Object obj) {
        ((gl8) obj).D(((sk8) this.c).a, this.b ? 1 : 0);
    }

    @Override // dcb
    public final void j(boolean z) {
        ni3 ni3Var = (ni3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = ni3Var.b == 1;
        wbb wbbVar = ni3Var.s;
        if (z2) {
            if (!wbbVar.z) {
                return;
            }
        } else if (!wbbVar.p) {
            return;
        }
        wbbVar.S(z2);
    }

    @Override // xz2
    public final void k(long j) {
        tn tnVar = ((rd2) this.c).a.C3;
        if (tnVar != null) {
            tnVar.t(of6.M((int) j, this.b), true, true);
        }
    }

    @Override // l37
    public final Object l(u17 u17Var, t07 t07Var, int i) {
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
                    se9 u = is5.u(bx6.a(t07Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        u17Var.t();
                        int l0 = u17Var.t.l0();
                        u17Var.t();
                        k = u17Var.t.k();
                        i2 = l0;
                    }
                    return u17Var.o(t07Var, u, i2, k);
                } catch (RuntimeException e) {
                    amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return due.b(e);
                }
            default:
                try {
                    is5 a = d41.a((IBinder) obj);
                    fs5 p = is5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(bx6.a(t07Var.c, bundle));
                    }
                    se9 f = p.f();
                    if (!z) {
                        u17Var.t();
                        i3 = u17Var.t.l0();
                        u17Var.t();
                        j = u17Var.t.k();
                    }
                    return u17Var.o(t07Var, f, i3, j);
                } catch (RuntimeException e2) {
                    amd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return due.b(e2);
                }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((x71) obj).r0(z);
                break;
            case 2:
                bw1 bw1Var = (bw1) obj;
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null) {
                    if (!z) {
                        ns1Var.H();
                        break;
                    } else {
                        bw1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                dd5 dd5Var = ((ec5) obj).b;
                dd5Var.P2.C(0, null);
                dd5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                nw9 nw9Var = (nw9) obj;
                nw9Var.c.C(0, null);
                nw9Var.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = o3f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public /* synthetic */ r51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
