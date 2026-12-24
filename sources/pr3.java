// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lfa b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ pr3(lfa lfaVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = lfaVar;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        String str;
        int i2;
        byte b = this.a;
        String str2 = this.e;
        switch (b) {
            case 0:
                lfa lfaVar = this.b;
                lfaVar.f = null;
                byte b2 = lfaVar.Z;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        et7.a0(lfaVar.w0).a.b(new pr3(lfaVar, lowerCase, i, str, (byte) 2));
                        if (lfaVar.l0 == 15) {
                            pr3 pr3Var = new pr3(lfaVar, i, str, str2);
                            lfaVar.h = pr3Var;
                            cn.g3(pr3Var);
                            break;
                        } else {
                            lfaVar.H0 -= 2;
                            break;
                        }
                    } else {
                        lfaVar.h0 = 0;
                        cn.g3(new fl7((Object) lfaVar, lfaVar.h0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (lfaVar.l0 == 15) {
                }
            case 1:
                lfa lfaVar2 = this.b;
                byte b3 = lfaVar2.Z;
                int i4 = lfaVar2.l0;
                lfaVar2.h = null;
                int i5 = lfaVar2.h0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || lfaVar2.Y.a() != 0) {
                        i2 = i6;
                        lfaVar2.H0 -= 2;
                    } else {
                        xr3 xr3Var = lfaVar2.n0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        pp3 pp3Var = lfaVar2.Y;
                        xr3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, pp3Var != null ? pp3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        lfaVar2.W(str2);
                        lfaVar2.V(i2, str2);
                        lfaVar2.U(i2, str2);
                        break;
                    } else {
                        lfaVar2.H0--;
                        break;
                    }
                }
                break;
            default:
                lfa lfaVar3 = this.b;
                lfaVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                et7 a0 = et7.a0(lfaVar3.w0);
                int i7 = lfaVar3.l0;
                ArrayList arrayList4 = lfaVar3.u0;
                String str4 = this.d;
                a0.P0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                cn.g3(new fl7((Object) lfaVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                pq4.J1(str4, lfaVar3.C0);
                lfaVar3.D0 = false;
                if (str4.length() >= 3 && (xo6.M0(2131754103, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    lfaVar3.D0 = true;
                }
                cn.g3(new kg3(lfaVar3, (byte) 16));
                break;
        }
    }

    public /* synthetic */ pr3(lfa lfaVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = lfaVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
