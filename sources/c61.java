// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements pkc, vd, h03, yeb, ud6, ji7, h57, uv2, OnSuccessListener, bya {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c61(on8 on8Var, int i) {
        this.a = (byte) 5;
        this.c = on8Var;
        this.b = i;
    }

    @Override // uv2
    public final void accept(Object obj) {
        ((po8) obj).i0((y00) this.c, this.b);
    }

    @Override // ji7
    public final boolean b(TLRPC.TL_error tL_error) {
        z16 z16Var = (z16) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            z16Var.setOnDismissListener(new v16(z16Var, this.b, b));
        }
        z16Var.dismiss();
        return false;
    }

    @Override // pkc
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
                zi4 zi4Var = (zi4) obj;
                LongSparseIntArray longSparseIntArray = zi4Var.I;
                zi4Var.E = i;
                if (z) {
                    zi4Var.u0(zi4Var.G, arrayList, true);
                    zi4Var.G = arrayList;
                    for (int i3 = 0; i3 < zi4Var.G.size(); i3++) {
                        zi4Var.H.remove(zi4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!gi3.B(keyAt) && !zi4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    zi4Var.u0(zi4Var.H, arrayList, false);
                    zi4Var.H = arrayList;
                    for (int i6 = 0; i6 < zi4Var.H.size(); i6++) {
                        Long l = (Long) zi4Var.H.get(i6);
                        zi4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                zi4Var.m0();
                zi4Var.l0(false);
                zi4Var.C0();
                break;
        }
    }

    @Override // yeb
    public final void h(boolean z) {
        zi3 zi3Var = (zi3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = zi3Var.b == 1;
        reb rebVar = zi3Var.s;
        if (z2) {
            if (!rebVar.z) {
                return;
            }
        } else if (!rebVar.p) {
            return;
        }
        rebVar.S(z2);
    }

    @Override // ud6
    public final void invoke(Object obj) {
        ((co8) obj).D(((on8) this.c).a, this.b ? 1 : 0);
    }

    @Override // bya
    public final void j(wxa wxaVar, float f, float f2) {
        dya dyaVar = (dya) this.c;
        if (dyaVar.d || dyaVar.e || dyaVar.f || !this.b) {
            return;
        }
        dyaVar.c(f, f2);
    }

    @Override // h03
    public final void k(long j) {
        ho hoVar = ((be2) this.c).a.B3;
        if (hoVar != null) {
            hoVar.t(kh6.M((int) j, this.b), true, true);
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((i81) obj).r0(z);
                break;
            case 2:
                kw1 kw1Var = (kw1) obj;
                ys1 ys1Var = kw1Var.a0;
                if (ys1Var != null) {
                    if (!z) {
                        ys1Var.H();
                        break;
                    } else {
                        kw1Var.finishFragment();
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
                dz9 dz9Var = (dz9) obj;
                dz9Var.c.C(0, null);
                dz9Var.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    @Override // h57
    public final Object n(q37 q37Var, p27 p27Var, int i) {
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
                    mh9 u = cu5.u(yy6.a(p27Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        q37Var.t();
                        int l0 = q37Var.t.l0();
                        q37Var.t();
                        k = q37Var.t.k();
                        i2 = l0;
                    }
                    return q37Var.o(p27Var, u, i2, k);
                } catch (RuntimeException e) {
                    ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return rwe.b(e);
                }
            default:
                try {
                    cu5 a = o41.a((IBinder) obj);
                    zt5 p = cu5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(yy6.a(p27Var.c, bundle));
                    }
                    mh9 f = p.f();
                    if (!z) {
                        q37Var.t();
                        i3 = q37Var.t.l0();
                        q37Var.t();
                        j = q37Var.t.k();
                    }
                    return q37Var.o(p27Var, f, i3, j);
                } catch (RuntimeException e2) {
                    ood.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return rwe.b(e2);
                }
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = h6f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public /* synthetic */ c61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
