// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m71 implements nfe, ve, p23, uob, zk6, ip7, dc7, ey2, OnSuccessListener, w7b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m71(iv8 iv8Var, int i) {
        this.a = (byte) 5;
        this.c = iv8Var;
        this.b = i;
    }

    @Override // ey2
    public final void accept(Object obj) {
        ((kw8) obj).i0((c20) this.c, this.b);
    }

    @Override // ip7
    public final boolean b(TLRPC.TL_error tL_error) {
        b96 b96Var = (b96) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            b96Var.setOnDismissListener(new x86(b96Var, this.b, (byte) 1));
        }
        b96Var.dismiss();
        return false;
    }

    @Override // nfe
    public final void c(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                n71 n71Var = (n71) obj;
                ArrayList arrayList2 = n71Var.k;
                ArrayList arrayList3 = n71Var.j;
                if (z) {
                    n71Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    n71Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                n71Var.e.run();
                break;
            default:
                yn4 yn4Var = (yn4) obj;
                LongSparseIntArray longSparseIntArray = yn4Var.L;
                yn4Var.H = i;
                if (z) {
                    yn4Var.C0(yn4Var.J, arrayList, true);
                    yn4Var.J = arrayList;
                    for (int i3 = 0; i3 < yn4Var.J.size(); i3++) {
                        yn4Var.K.remove(yn4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!cm3.B(keyAt) && !yn4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    yn4Var.C0(yn4Var.K, arrayList, false);
                    yn4Var.K = arrayList;
                    for (int i6 = 0; i6 < yn4Var.K.size(); i6++) {
                        Long l = (Long) yn4Var.K.get(i6);
                        yn4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                yn4Var.u0();
                yn4Var.t0(false);
                yn4Var.K0();
                break;
        }
    }

    @Override // uob
    public final void g(boolean z) {
        wm3 wm3Var = (wm3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = wm3Var.b == 1;
        nob nobVar = wm3Var.s;
        if (z2) {
            if (!nobVar.z) {
                return;
            }
        } else if (!nobVar.p) {
            return;
        }
        nobVar.S(z2);
    }

    @Override // w7b
    public final void i(s7b s7bVar, float f, float f2) {
        y7b y7bVar = (y7b) this.c;
        if (y7bVar.d || y7bVar.e || y7bVar.f || !this.b) {
            return;
        }
        y7bVar.c(f, f2);
    }

    @Override // zk6
    public final void invoke(Object obj) {
        ((xv8) obj).E(((iv8) this.c).a, this.b ? 1 : 0);
    }

    @Override // p23
    public final void l(long j) {
        hp hpVar = ((bg2) this.c).a.F3;
        if (hpVar != null) {
            hpVar.t(oo6.M((int) j, this.b), true, true);
        }
    }

    @Override // dc7
    public final Object m(ma7 ma7Var, l97 l97Var, int i) {
        long j;
        int i2;
        byte b = this.a;
        long j2 = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    up9 u = r06.u(x57.a(l97Var.c, (Bundle) obj));
                    if (z) {
                        j = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        ma7Var.t();
                        int l0 = ma7Var.t.l0();
                        ma7Var.t();
                        j = ma7Var.t.j();
                        i2 = l0;
                    }
                    return ma7Var.o(l97Var, u, i2, j);
                } catch (RuntimeException e) {
                    flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return wtg.b(e);
                }
            default:
                try {
                    r06 a = y51.a((IBinder) obj);
                    p06 p = r06.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(x57.a(l97Var.c, bundle));
                    }
                    up9 g = p.g();
                    if (!z) {
                        ma7Var.t();
                        i3 = ma7Var.t.l0();
                        ma7Var.t();
                        j2 = ma7Var.t.j();
                    }
                    return ma7Var.o(l97Var, g, i3, j2);
                } catch (RuntimeException e2) {
                    flf.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return wtg.b(e2);
                }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((w91) obj).z0(z);
                break;
            case 2:
                qx1 qx1Var = (qx1) obj;
                du1 du1Var = qx1Var.e0;
                if (du1Var != null) {
                    if (!z) {
                        du1Var.H();
                        break;
                    } else {
                        qx1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                nl5 nl5Var = ((pk5) obj).b;
                nl5Var.S2.C(0, null);
                nl5Var.Y0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                z7a z7aVar = (z7a) obj;
                z7aVar.c.C(0, null);
                z7aVar.M.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = l3h.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public /* synthetic */ m71(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
