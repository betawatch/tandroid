// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f51 implements chc, ed, ez2, kbb, fb6, rf7, t27, ru2, OnSuccessListener, pua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f51(bk8 bk8Var, int i) {
        this.a = (byte) 5;
        this.c = bk8Var;
        this.b = i;
    }

    @Override // chc
    public final void a(int i, ArrayList arrayList) {
        byte b = this.a;
        int i2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                g51 g51Var = (g51) obj;
                ArrayList arrayList2 = g51Var.k;
                ArrayList arrayList3 = g51Var.j;
                if (z) {
                    g51Var.f = i;
                    arrayList3.clear();
                    arrayList3.addAll(arrayList);
                    while (i2 < arrayList3.size()) {
                        arrayList2.remove(arrayList3.get(i2));
                        i2++;
                    }
                } else {
                    g51Var.g = i;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    while (i2 < arrayList2.size()) {
                        arrayList3.remove(arrayList2.get(i2));
                        i2++;
                    }
                }
                g51Var.e.run();
                break;
            default:
                mh4 mh4Var = (mh4) obj;
                LongSparseIntArray longSparseIntArray = mh4Var.I;
                mh4Var.E = i;
                if (z) {
                    mh4Var.t0(mh4Var.G, arrayList, true);
                    mh4Var.G = arrayList;
                    for (int i3 = 0; i3 < mh4Var.G.size(); i3++) {
                        mh4Var.H.remove(mh4Var.G.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!bh3.B(keyAt) && !mh4Var.G.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    mh4Var.t0(mh4Var.H, arrayList, false);
                    mh4Var.H = arrayList;
                    for (int i6 = 0; i6 < mh4Var.H.size(); i6++) {
                        Long l = (Long) mh4Var.H.get(i6);
                        mh4Var.G.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                mh4Var.l0();
                mh4Var.k0(false);
                mh4Var.B0();
                break;
        }
    }

    @Override // ru2
    public final void accept(Object obj) {
        ((cl8) obj).i0((a00) this.c, this.b);
    }

    @Override // rf7
    public final boolean b(TLRPC.TL_error tL_error) {
        mz5 mz5Var = (mz5) this.c;
        byte b = 0;
        if (tL_error != null && "INVITE_REQUEST_SENT".equals(tL_error.text)) {
            mz5Var.setOnDismissListener(new iz5(mz5Var, this.b, b));
        }
        mz5Var.dismiss();
        return false;
    }

    @Override // pua
    public final void e(lua luaVar, float f, float f2) {
        rua ruaVar = (rua) this.c;
        if (ruaVar.d || ruaVar.e || ruaVar.f || !this.b) {
            return;
        }
        ruaVar.c(f, f2);
    }

    @Override // fb6
    public final void invoke(Object obj) {
        ((pk8) obj).D(((bk8) this.c).a, this.b ? 1 : 0);
    }

    @Override // kbb
    public final void j(boolean z) {
        uh3 uh3Var = (uh3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = uh3Var.b == 1;
        dbb dbbVar = uh3Var.s;
        if (z2) {
            if (!dbbVar.z) {
                return;
            }
        } else if (!dbbVar.p) {
            return;
        }
        dbbVar.S(z2);
    }

    @Override // ez2
    public final void m(long j) {
        gn gnVar = ((ed2) this.c).a.z3;
        if (gnVar != null) {
            gnVar.t(ve6.M((int) j, this.b), true, true);
        }
    }

    @Override // t27
    public final Object n(c17 c17Var, b07 b07Var, int i) {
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
                    ce9 u = pr5.u(jw6.a(b07Var.c, (Bundle) obj));
                    if (z) {
                        k = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        c17Var.t();
                        int l0 = c17Var.t.l0();
                        c17Var.t();
                        k = c17Var.t.k();
                        i2 = l0;
                    }
                    return c17Var.o(b07Var, u, i2, k);
                } catch (RuntimeException e) {
                    ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return ete.b(e);
                }
            default:
                try {
                    pr5 a = r31.a((IBinder) obj);
                    mr5 p = pr5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(jw6.a(b07Var.c, bundle));
                    }
                    ce9 f = p.f();
                    if (!z) {
                        c17Var.t();
                        i3 = c17Var.t.l0();
                        c17Var.t();
                        j = c17Var.t.k();
                    }
                    return c17Var.o(b07Var, f, i3, j);
                } catch (RuntimeException e2) {
                    ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return ete.b(e2);
                }
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = q2f.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((l71) obj).q0(z);
                break;
            case 2:
                ov1 ov1Var = (ov1) obj;
                as1 as1Var = ov1Var.a0;
                if (as1Var != null) {
                    if (!z) {
                        as1Var.H();
                        break;
                    } else {
                        ov1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                jc5 jc5Var = ((lb5) obj).b;
                jc5Var.P2.C(0, null);
                jc5Var.X0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                xv9 xv9Var = (xv9) obj;
                xv9Var.c.C(0, null);
                xv9Var.J.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    public /* synthetic */ f51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
