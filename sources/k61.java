// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k61 implements ebf, re, xz2, egb, af6, yj7, c77, ov2, OnSuccessListener, oza {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k61(qp8 qp8Var, int i) {
        this.a = (byte) 5;
        this.c = qp8Var;
        this.b = i;
    }

    @Override // ebf
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                l61 l61Var = (l61) obj;
                ArrayList arrayList2 = l61Var.k;
                ArrayList arrayList3 = l61Var.j;
                if (z) {
                    l61Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    l61Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                l61Var.e.run();
                break;
            default:
                ik4 ik4Var = (ik4) obj;
                LongSparseIntArray longSparseIntArray = ik4Var.L;
                ik4Var.H = i;
                if (z) {
                    ik4Var.C0(ik4Var.J, arrayList, true);
                    ik4Var.J = arrayList;
                    for (int i3 = 0; i3 < ik4Var.J.size(); i3++) {
                        ik4Var.K.remove(ik4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!gj3.B(keyAt) && !ik4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    ik4Var.C0(ik4Var.K, arrayList, false);
                    ik4Var.K = arrayList;
                    for (int i6 = 0; i6 < ik4Var.K.size(); i6++) {
                        Long l = (Long) ik4Var.K.get(i6);
                        ik4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                ik4Var.u0();
                ik4Var.t0(false);
                ik4Var.K0();
                break;
        }
    }

    @Override // ov2
    public final void accept(Object obj) {
        ((sq8) obj).i0((n10) this.c, this.b);
    }

    @Override // yj7
    public final boolean b(TLRPC.TL_error tL_error) {
        h36 h36Var = (h36) this.c;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            h36Var.setOnDismissListener(new d36(h36Var, this.b, (byte) 1));
        }
        h36Var.dismiss();
        return false;
    }

    @Override // egb
    public final void c(boolean z) {
        ak3 ak3Var = (ak3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = ak3Var.b == 1;
        xfb xfbVar = ak3Var.s;
        if (z2) {
            if (!xfbVar.z) {
                return;
            }
        } else if (!xfbVar.p) {
            return;
        }
        xfbVar.S(z2);
    }

    @Override // oza
    public final void i(kza kzaVar, float f, float f2) {
        qza qzaVar = (qza) this.c;
        if (qzaVar.d || qzaVar.e || qzaVar.f || !this.b) {
            return;
        }
        qzaVar.c(f, f2);
    }

    @Override // af6
    public final void invoke(Object obj) {
        ((fq8) obj).E(((qp8) this.c).a, this.b ? 1 : 0);
    }

    @Override // xz2
    public final void m(long j) {
        uo uoVar = ((vd2) this.c).a.F3;
        if (uoVar != null) {
            uoVar.t(fj6.M((int) j, this.b), true, true);
        }
    }

    @Override // c77
    public final Object o(l57 l57Var, j47 j47Var, int i) {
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
                    gj9 u = fv5.u(u07.a(j47Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        l57Var.t();
                        int l0 = l57Var.t.l0();
                        l57Var.t();
                        k = l57Var.t.k();
                        i2 = l0;
                    }
                    return l57Var.o(j47Var, u, i2, k);
                } catch (RuntimeException e) {
                    tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return uph.b(e);
                }
            default:
                try {
                    fv5 a = x41.a((IBinder) obj);
                    dv5 p = fv5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(u07.a(j47Var.c, bundle));
                    }
                    gj9 g = p.g();
                    if (!z) {
                        l57Var.t();
                        i3 = l57Var.t.l0();
                        l57Var.t();
                        j = l57Var.t.k();
                    }
                    return l57Var.o(j47Var, g, i3, j);
                } catch (RuntimeException e2) {
                    tgg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return uph.b(e2);
                }
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = hzh.a((Context) this.c).edit();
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
                ((t81) obj).z0(z);
                break;
            case 2:
                yv1 yv1Var = (yv1) obj;
                ts1 ts1Var = yv1Var.e0;
                if (ts1Var != null) {
                    if (!z) {
                        ts1Var.I();
                        break;
                    } else {
                        yv1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                og5 og5Var = ((tf5) obj).b;
                og5Var.S2.C(0, null);
                og5Var.Y0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                d1a d1aVar = (d1a) obj;
                d1aVar.c.C(0, null);
                d1aVar.M.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    public /* synthetic */ k61(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
