// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s51 implements gjf, te, ix2, v3b, j96, dd7, x07, ct2, OnSuccessListener, aoa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s51(ci8 ci8Var, int i) {
        this.a = (byte) 5;
        this.c = ci8Var;
        this.b = i;
    }

    @Override // gjf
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
                fg4 fg4Var = (fg4) obj;
                LongSparseIntArray longSparseIntArray = fg4Var.L;
                fg4Var.H = i;
                if (z) {
                    fg4Var.C0(fg4Var.J, arrayList, true);
                    fg4Var.J = arrayList;
                    for (int i3 = 0; i3 < fg4Var.J.size(); i3++) {
                        fg4Var.K.remove(fg4Var.J.get(i3));
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size = longSparseIntArray.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        long keyAt = longSparseIntArray.keyAt(i4);
                        Long valueOf = Long.valueOf(keyAt);
                        if (!pth.B(keyAt) && !fg4Var.J.contains(valueOf)) {
                            arrayList4.add(valueOf);
                        }
                    }
                    int size2 = arrayList4.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        longSparseIntArray.delete(((Long) arrayList4.get(i5)).longValue());
                    }
                } else {
                    fg4Var.C0(fg4Var.K, arrayList, false);
                    fg4Var.K = arrayList;
                    for (int i6 = 0; i6 < fg4Var.K.size(); i6++) {
                        Long l = (Long) fg4Var.K.get(i6);
                        fg4Var.J.remove(l);
                        longSparseIntArray.delete(l.longValue());
                    }
                }
                fg4Var.u0();
                fg4Var.t0(false);
                fg4Var.K0();
                break;
        }
    }

    @Override // ct2
    public final void accept(Object obj) {
        ((ej8) obj).i0((h10) this.c, this.b);
    }

    @Override // dd7
    public final boolean c(bvb bvbVar) {
        ux5 ux5Var = (ux5) this.c;
        byte b = 0;
        if (bvbVar != null && "INVITE_REQUEST_SENT".equals(bvbVar.text)) {
            ux5Var.setOnDismissListener(new px5(ux5Var, this.b, b));
        }
        ux5Var.dismiss();
        return false;
    }

    @Override // aoa
    public final void h(wna wnaVar, float f, float f2) {
        coa coaVar = (coa) this.c;
        if (coaVar.d || coaVar.e || coaVar.f || !this.b) {
            return;
        }
        coaVar.c(f, f2);
    }

    @Override // j96
    public final void invoke(Object obj) {
        ((ri8) obj).D(((ci8) this.c).a, this.b ? 1 : 0);
    }

    @Override // v3b
    public final void j(boolean z) {
        gh3 gh3Var = (gh3) this.c;
        if (this.b || !z) {
            return;
        }
        boolean z2 = gh3Var.b == 1;
        o3b o3bVar = gh3Var.s;
        if (z2) {
            if (!o3bVar.z) {
                return;
            }
        } else if (!o3bVar.p) {
            return;
        }
        o3bVar.S(z2);
    }

    @Override // x07
    public final Object k(gz6 gz6Var, ey6 ey6Var, int i) {
        long l;
        int i2;
        byte b = this.a;
        long j = -9223372036854775807L;
        int i3 = -1;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 9:
                try {
                    da9 u = xp5.u(pu6.a(ey6Var.c, (Bundle) obj));
                    if (z) {
                        l = -9223372036854775807L;
                        i2 = -1;
                    } else {
                        gz6Var.t();
                        int l0 = gz6Var.t.l0();
                        gz6Var.t();
                        l = gz6Var.t.l();
                        i2 = l0;
                    }
                    return gz6Var.o(ey6Var, u, i2, l);
                } catch (RuntimeException e) {
                    dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return fyh.b(e);
                }
            default:
                try {
                    xp5 a = f41.a((IBinder) obj);
                    vp5 p = xp5.p();
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        Bundle bundle = (Bundle) a.get(i4);
                        bundle.getClass();
                        p.c(pu6.a(ey6Var.c, bundle));
                    }
                    da9 g = p.g();
                    if (!z) {
                        gz6Var.t();
                        i3 = gz6Var.t.l0();
                        gz6Var.t();
                        j = gz6Var.t.l();
                    }
                    return gz6Var.o(ey6Var, g, i3, j);
                } catch (RuntimeException e2) {
                    dog.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return fyh.b(e2);
                }
        }
    }

    @Override // ix2
    public final void m(long j) {
        wo woVar = ((sb2) this.c).a.F3;
        if (woVar != null) {
            woVar.t(md6.M((int) j, this.b), true, true);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        SharedPreferences.Editor edit = n7i.a((Context) this.c).edit();
        edit.putBoolean("proxy_retention", this.b);
        edit.apply();
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((b81) obj).z0(z);
                break;
            case 2:
                ku1 ku1Var = (ku1) obj;
                pr1 pr1Var = ku1Var.e0;
                if (pr1Var != null) {
                    if (!z) {
                        pr1Var.H();
                        break;
                    } else {
                        ku1Var.finishFragment();
                        break;
                    }
                }
                break;
            case 7:
                vb5 vb5Var = (vb5) ((wq1) obj).c;
                vb5Var.S2.C(0, null);
                vb5Var.Y0().j(z ? 101 : 40, 0L, null);
                break;
            default:
                vq9 vq9Var = (vq9) obj;
                vq9Var.c.C(0, null);
                vq9Var.M.j(z ? 101 : 40, 0L, null);
                break;
        }
    }

    public /* synthetic */ s51(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }
}
