// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t71 implements txc, we, y23, bqb, hl6, bq7, zc7, ny2, OnSuccessListener, c9b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t71(nw8 nw8Var, int i) {
        this.a = (byte) 5;
        this.c = nw8Var;
        this.b = i;
    }

    @Override // txc
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                u71 u71Var = (u71) obj;
                ArrayList arrayList2 = u71Var.k;
                ArrayList arrayList3 = u71Var.j;
                if (z) {
                    u71Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    u71Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                u71Var.e.run();
                break;
            default:
                go4 go4Var = (go4) obj;
                LongSparseIntArray longSparseIntArray = go4Var.L;
                go4Var.H = i;
                if (z) {
                    go4Var.C0(go4Var.J, arrayList, true);
                    go4Var.J = arrayList;
                    for (int i3 = 0; i3 < go4Var.J.size(); i3++) {
                        go4Var.K.remove(go4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!km3.B(keyAt) && !go4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    go4Var.C0(go4Var.K, arrayList, false);
                    go4Var.K = arrayList;
                    for (int i6 = 0; i6 < go4Var.K.size(); i6++) {
                        Long l = (Long) go4Var.K.get(i6);
                        go4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                go4Var.t0();
                go4Var.s0(false);
                go4Var.K0();
                break;
        }
    }

    @Override // ny2
    public final void accept(Object obj) {
        ((px8) obj).i0((e20) this.c, this.b);
    }

    @Override // bq7
    public final boolean b(TLRPC.TL_error tL_error) {
        l96 l96Var = (l96) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            l96Var.setOnDismissListener(new h96(l96Var, this.b, (byte) 1));
        }
        l96Var.dismiss();
        return false;
    }

    @Override // c9b
    public final void g(y8b y8bVar, float f, float f2) {
        e9b e9bVar = (e9b) this.c;
        if (e9bVar.d || e9bVar.e || e9bVar.f || !this.b) {
            return;
        }
        e9bVar.c(f, f2);
    }

    @Override // bqb
    public final void h(boolean z) {
        en3 en3Var = (en3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = en3Var.b == 1;
        upb upbVar = en3Var.s;
        if (z2) {
            if (!upbVar.z) {
                return;
            }
        } else if (!upbVar.p) {
            return;
        }
        upbVar.S(z2);
    }

    @Override // hl6
    public final void invoke(Object obj) {
        ((cx8) obj).E(((nw8) this.c).a, this.b ? 1 : 0);
    }

    @Override // y23
    public final void l(long j) {
        jp jpVar = ((kg2) this.c).a.F3;
        if (jpVar != null) {
            jpVar.t(xo6.M((int) j, this.b), true, true);
        }
    }

    @Override // zc7
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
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
                    zq9 u = b16.u(s67.a(ha7Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        ib7Var.t();
                        int l0 = ib7Var.t.l0();
                        ib7Var.t();
                        k = ib7Var.t.k();
                        i2 = l0;
                    }
                    return ib7Var.o(ha7Var, u, i2, k);
                } catch (RuntimeException e) {
                    j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return ybf.b(e);
                }
            default:
                try {
                    b16 a = f61.a((IBinder) obj);
                    z06 p = b16.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(s67.a(ha7Var.c, bundle));
                    }
                    zq9 g = p.g();
                    if (!z) {
                        ib7Var.t();
                        i3 = ib7Var.t.l0();
                        ib7Var.t();
                        j = ib7Var.t.k();
                    }
                    return ib7Var.o(ha7Var, g, i3, j);
                } catch (RuntimeException e2) {
                    j3e.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return ybf.b(e2);
                }
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = qlf.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((da1) obj).z0(z);
                break;
            case 2:
                yx1 yx1Var = (yx1) obj;
                lu1 lu1Var = yx1Var.e0;
                if (lu1Var != null) {
                    if (!z) {
                        lu1Var.I();
                        break;
                    } else {
                        yx1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                yl5 yl5Var = ((al5) obj).b;
                yl5Var.S2.C(0, null);
                yl5Var.Y0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                f9a f9aVar = (f9a) obj;
                f9aVar.c.C(0, null);
                f9aVar.M.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    public /* synthetic */ t71(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
