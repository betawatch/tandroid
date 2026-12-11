// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements gkc, ud, e03, teb, td6, wh7, v47, sv2, OnSuccessListener, vxa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c61(en8 en8Var, int i) {
        this.a = (byte) 5;
        this.c = en8Var;
        this.b = i;
    }

    @Override // sv2
    public final void accept(Object obj) {
        ((fo8) obj).i0((x00) this.c, this.b);
    }

    @Override // wh7
    public final boolean b(TLRPC.TL_error tL_error) {
        x16 x16Var = (x16) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            x16Var.setOnDismissListener(new t16(x16Var, this.b, b));
        }
        x16Var.dismiss();
        return false;
    }

    @Override // gkc
    public final void d(int i, ArrayList arrayList) {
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
                yi4 yi4Var = (yi4) obj;
                LongSparseIntArray longSparseIntArray = yi4Var.I;
                yi4Var.E = i;
                if (z) {
                    yi4Var.v0(yi4Var.G, arrayList, true);
                    yi4Var.G = arrayList;
                    for (int i3 = 0; i3 < yi4Var.G.size(); i3++) {
                        yi4Var.H.remove(yi4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!fi3.B(keyAt) && !yi4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    yi4Var.v0(yi4Var.H, arrayList, false);
                    yi4Var.H = arrayList;
                    for (int i6 = 0; i6 < yi4Var.H.size(); i6++) {
                        Long l = (Long) yi4Var.H.get(i6);
                        yi4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                yi4Var.n0();
                yi4Var.m0(false);
                yi4Var.D0();
                break;
        }
    }

    @Override // teb
    public final void h(boolean z) {
        yi3 yi3Var = (yi3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = yi3Var.b == 1;
        meb mebVar = yi3Var.s;
        if (z2) {
            if (!mebVar.z) {
                return;
            }
        } else if (!mebVar.p) {
            return;
        }
        mebVar.S(z2);
    }

    @Override // td6
    public final void invoke(Object obj) {
        ((sn8) obj).D(((en8) this.c).a, this.b ? 1 : 0);
    }

    @Override // vxa
    public final void k(qxa qxaVar, float f, float f2) {
        xxa xxaVar = (xxa) this.c;
        if (xxaVar.d || xxaVar.e || xxaVar.f || !this.b) {
            return;
        }
        xxaVar.c(f, f2);
    }

    @Override // e03
    public final void l(long j) {
        ho hoVar = ((zd2) this.c).a.B3;
        if (hoVar != null) {
            hoVar.t(jh6.M((int) j, this.b), true, true);
        }
    }

    @Override // v47
    public final Object n(e37 e37Var, d27 d27Var, int i) {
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
                    dh9 u = bu5.u(my6.a(d27Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        e37Var.t();
                        int l0 = e37Var.t.l0();
                        e37Var.t();
                        k = e37Var.t.k();
                        i2 = l0;
                    }
                    return e37Var.o(d27Var, u, i2, k);
                } catch (RuntimeException e) {
                    hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return jwe.b(e);
                }
            default:
                try {
                    bu5 a = o41.a((IBinder) obj);
                    yt5 p = bu5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(my6.a(d27Var.c, bundle));
                    }
                    dh9 f = p.f();
                    if (!z) {
                        e37Var.t();
                        i3 = e37Var.t.l0();
                        e37Var.t();
                        j = e37Var.t.k();
                    }
                    return e37Var.o(d27Var, f, i3, j);
                } catch (RuntimeException e2) {
                    hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return jwe.b(e2);
                }
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = y5f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((i81) obj).s0(z);
                break;
            case 2:
                hw1 hw1Var = (hw1) obj;
                ws1 ws1Var = hw1Var.a0;
                if (ws1Var != null) {
                    if (!z) {
                        ws1Var.G();
                        break;
                    } else {
                        hw1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                xe5 xe5Var = ((zd5) obj).b;
                xe5Var.P2.C(0, null);
                xe5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                uy9 uy9Var = (uy9) obj;
                uy9Var.c.C(0, null);
                uy9Var.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    public /* synthetic */ c61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
