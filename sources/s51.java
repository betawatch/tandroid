// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s51 implements pjc, nd, xz2, tdb, kc6, wg7, x37, kv2, OnSuccessListener, wwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s51(am8 am8Var, int i) {
        this.a = (byte) 5;
        this.c = am8Var;
        this.b = i;
    }

    @Override // pjc
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t51 t51Var = (t51) obj;
                ArrayList arrayList2 = t51Var.k;
                ArrayList arrayList3 = t51Var.j;
                if (z) {
                    t51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    t51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                t51Var.e.run();
                break;
            default:
                ri4 ri4Var = (ri4) obj;
                LongSparseIntArray longSparseIntArray = ri4Var.I;
                ri4Var.E = i;
                if (z) {
                    ri4Var.u0(ri4Var.G, arrayList, true);
                    ri4Var.G = arrayList;
                    for (int i3 = 0; i3 < ri4Var.G.size(); i3++) {
                        ri4Var.H.remove(ri4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!uh3.B(keyAt) && !ri4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    ri4Var.u0(ri4Var.H, arrayList, false);
                    ri4Var.H = arrayList;
                    for (int i6 = 0; i6 < ri4Var.H.size(); i6++) {
                        Long l = (Long) ri4Var.H.get(i6);
                        ri4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                ri4Var.m0();
                ri4Var.l0(false);
                ri4Var.C0();
                break;
        }
    }

    @Override // kv2
    public final void accept(Object obj) {
        ((bn8) obj).i0((o00) this.c, this.b);
    }

    @Override // wg7
    public final boolean b(TLRPC.TL_error tL_error) {
        q06 q06Var = (q06) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            q06Var.setOnDismissListener(new m06(q06Var, this.b, b));
        }
        q06Var.dismiss();
        return false;
    }

    @Override // wwa
    public final void d(swa swaVar, float f, float f2) {
        ywa ywaVar = (ywa) this.c;
        if (ywaVar.d || ywaVar.e || ywaVar.f || !this.b) {
            return;
        }
        ywaVar.c(f, f2);
    }

    @Override // tdb
    public final void i(boolean z) {
        ni3 ni3Var = (ni3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = ni3Var.b == 1;
        mdb mdbVar = ni3Var.s;
        if (z2) {
            if (!mdbVar.z) {
                return;
            }
        } else if (!mdbVar.p) {
            return;
        }
        mdbVar.S(z2);
    }

    @Override // kc6
    public final void invoke(Object obj) {
        ((om8) obj).D(((am8) this.c).a, this.b ? 1 : 0);
    }

    @Override // xz2
    public final void k(long j) {
        un unVar = ((rd2) this.c).a.C3;
        if (unVar != null) {
            unVar.t(ag6.M((int) j, this.b), true, true);
        }
    }

    @Override // x37
    public final Object l(g27 g27Var, f17 f17Var, int i) {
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
                    yf9 u = rs5.u(nx6.a(f17Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        g27Var.t();
                        int l0 = g27Var.t.l0();
                        g27Var.t();
                        k = g27Var.t.k();
                        i2 = l0;
                    }
                    return g27Var.o(f17Var, u, i2, k);
                } catch (RuntimeException e) {
                    qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return tve.b(e);
                }
            default:
                try {
                    rs5 a = e41.a((IBinder) obj);
                    os5 p = rs5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(nx6.a(f17Var.c, bundle));
                    }
                    yf9 f = p.f();
                    if (!z) {
                        g27Var.t();
                        i3 = g27Var.t.l0();
                        g27Var.t();
                        j = g27Var.t.k();
                    }
                    return g27Var.o(f17Var, f, i3, j);
                } catch (RuntimeException e2) {
                    qnd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return tve.b(e2);
                }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((y71) obj).r0(z);
                break;
            case 2:
                bw1 bw1Var = (bw1) obj;
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var != null) {
                    if (!z) {
                        ns1Var.G();
                        break;
                    } else {
                        bw1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                nd5 nd5Var = ((oc5) obj).b;
                nd5Var.P2.C(0, null);
                nd5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                wx9 wx9Var = (wx9) obj;
                wx9Var.c.C(0, null);
                wx9Var.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = i5f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    public /* synthetic */ s51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
