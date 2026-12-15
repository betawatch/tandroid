// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c61 implements gmc, vd, r03, igb, re6, wi7, t57, ew2, OnSuccessListener, hza {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c61(ho8 ho8Var, int i) {
        this.a = (byte) 5;
        this.c = ho8Var;
        this.b = i;
    }

    @Override // gmc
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
                mj4 mj4Var = (mj4) obj;
                LongSparseIntArray longSparseIntArray = mj4Var.I;
                mj4Var.E = i;
                if (z) {
                    mj4Var.v0(mj4Var.G, arrayList, true);
                    mj4Var.G = arrayList;
                    for (int i3 = 0; i3 < mj4Var.G.size(); i3++) {
                        mj4Var.H.remove(mj4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!si3.B(keyAt) && !mj4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    mj4Var.v0(mj4Var.H, arrayList, false);
                    mj4Var.H = arrayList;
                    for (int i6 = 0; i6 < mj4Var.H.size(); i6++) {
                        Long l = (Long) mj4Var.H.get(i6);
                        mj4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                mj4Var.n0();
                mj4Var.m0(false);
                mj4Var.D0();
                break;
        }
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((ip8) obj).i0((y00) this.c, this.b);
    }

    @Override // wi7
    public final boolean b(TLRPC.TL_error tL_error) {
        v26 v26Var = (v26) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            v26Var.setOnDismissListener(new r26(v26Var, this.b, b));
        }
        v26Var.dismiss();
        return false;
    }

    @Override // hza
    public final void e(cza czaVar, float f, float f2) {
        kza kzaVar = (kza) this.c;
        if (kzaVar.d || kzaVar.e || kzaVar.f || !this.b) {
            return;
        }
        kzaVar.c(f, f2);
    }

    @Override // igb
    public final void i(boolean z) {
        lj3 lj3Var = (lj3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = lj3Var.b == 1;
        bgb bgbVar = lj3Var.s;
        if (z2) {
            if (!bgbVar.z) {
                return;
            }
        } else if (!bgbVar.p) {
            return;
        }
        bgbVar.S(z2);
    }

    @Override // re6
    public final void invoke(Object obj) {
        ((vo8) obj).D(((ho8) this.c).a, this.b ? 1 : 0);
    }

    @Override // t57
    public final Object k(d47 d47Var, a37 a37Var, int i) {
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
                    ii9 u = yu5.u(kz6.a(a37Var.c, (Bundle) obj));
                    if (z) {
                        n = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        d47Var.t();
                        int l0 = d47Var.t.l0();
                        d47Var.t();
                        n = d47Var.t.n();
                        i2 = l0;
                    }
                    return d47Var.o(a37Var, u, i2, n);
                } catch (RuntimeException e) {
                    jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return nye.b(e);
                }
            default:
                try {
                    yu5 a = o41.a((IBinder) obj);
                    vu5 p = yu5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(kz6.a(a37Var.c, bundle));
                    }
                    ii9 f = p.f();
                    if (!z) {
                        d47Var.t();
                        i3 = d47Var.t.l0();
                        d47Var.t();
                        j = d47Var.t.n();
                    }
                    return d47Var.o(a37Var, f, i3, j);
                } catch (RuntimeException e2) {
                    jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return nye.b(e2);
                }
        }
    }

    @Override // r03
    public final void m(long j) {
        io ioVar = ((ee2) this.c).a.C3;
        if (ioVar != null) {
            ioVar.t(hi6.M((int) j, this.b), true, true);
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
                uf5 uf5Var = ((we5) obj).b;
                uf5Var.P2.C(0, null);
                uf5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                c0a c0aVar = (c0a) obj;
                c0aVar.c.C(0, null);
                c0aVar.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = c8f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public /* synthetic */ c61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
