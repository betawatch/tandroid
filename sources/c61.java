// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements zlc, vd, r03, fgb, pe6, ti7, q57, ew2, OnSuccessListener, eza {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c61(eo8 eo8Var, int i) {
        this.a = (byte) 5;
        this.c = eo8Var;
        this.b = i;
    }

    @Override // zlc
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
                kj4 kj4Var = (kj4) obj;
                LongSparseIntArray longSparseIntArray = kj4Var.I;
                kj4Var.E = i;
                if (z) {
                    kj4Var.v0(kj4Var.G, arrayList, true);
                    kj4Var.G = arrayList;
                    for (int i3 = 0; i3 < kj4Var.G.size(); i3++) {
                        kj4Var.H.remove(kj4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!ri3.B(keyAt) && !kj4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    kj4Var.v0(kj4Var.H, arrayList, false);
                    kj4Var.H = arrayList;
                    for (int i6 = 0; i6 < kj4Var.H.size(); i6++) {
                        Long l = (Long) kj4Var.H.get(i6);
                        kj4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                kj4Var.n0();
                kj4Var.m0(false);
                kj4Var.D0();
                break;
        }
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((fp8) obj).i0((y00) this.c, this.b);
    }

    @Override // ti7
    public final boolean b(TLRPC.TL_error tL_error) {
        t26 t26Var = (t26) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            t26Var.setOnDismissListener(new p26(t26Var, this.b, b));
        }
        t26Var.dismiss();
        return false;
    }

    @Override // eza
    public final void e(zya zyaVar, float f, float f2) {
        hza hzaVar = (hza) this.c;
        if (hzaVar.d || hzaVar.e || hzaVar.f || !this.b) {
            return;
        }
        hzaVar.c(f, f2);
    }

    @Override // fgb
    public final void i(boolean z) {
        kj3 kj3Var = (kj3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = kj3Var.b == 1;
        yfb yfbVar = kj3Var.s;
        if (z2) {
            if (!yfbVar.z) {
                return;
            }
        } else if (!yfbVar.p) {
            return;
        }
        yfbVar.S(z2);
    }

    @Override // pe6
    public final void invoke(Object obj) {
        ((so8) obj).D(((eo8) this.c).a, this.b ? 1 : 0);
    }

    @Override // q57
    public final Object k(a47 a47Var, x27 x27Var, int i) {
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
                    fi9 u = wu5.u(hz6.a(x27Var.c, (Bundle) obj));
                    if (z) {
                        n = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        a47Var.t();
                        int l0 = a47Var.t.l0();
                        a47Var.t();
                        n = a47Var.t.n();
                        i2 = l0;
                    }
                    return a47Var.o(x27Var, u, i2, n);
                } catch (RuntimeException e) {
                    zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return dye.b(e);
                }
            default:
                try {
                    wu5 a = o41.a((IBinder) obj);
                    tu5 p = wu5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(hz6.a(x27Var.c, bundle));
                    }
                    fi9 f = p.f();
                    if (!z) {
                        a47Var.t();
                        i3 = a47Var.t.l0();
                        a47Var.t();
                        j = a47Var.t.n();
                    }
                    return a47Var.o(x27Var, f, i3, j);
                } catch (RuntimeException e2) {
                    zpd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return dye.b(e2);
                }
        }
    }

    @Override // r03
    public final void m(long j) {
        io ioVar = ((ee2) this.c).a.C3;
        if (ioVar != null) {
            ioVar.t(fi6.M((int) j, this.b), true, true);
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
                sf5 sf5Var = ((ue5) obj).b;
                sf5Var.P2.C(0, null);
                sf5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                zz9 zz9Var = (zz9) obj;
                zz9Var.c.C(0, null);
                zz9Var.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = s7f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public /* synthetic */ c61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
