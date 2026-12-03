// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s2a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ bn3(s2a s2aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = s2aVar;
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
                s2a s2aVar = this.b;
                s2aVar.f = null;
                byte b2 = s2aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        pj7.a0(s2aVar.t0).a.b(new bn3(s2aVar, lowerCase, i, str, (byte) 2));
                        if (s2aVar.i0 == 15) {
                            bn3 bn3Var = new bn3(s2aVar, i, str, str2);
                            s2aVar.h = bn3Var;
                            pl.e3(bn3Var);
                            break;
                        } else {
                            s2aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        s2aVar.e0 = 0;
                        pl.e3(new ob7((Object) s2aVar, s2aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (s2aVar.i0 == 15) {
                }
            case 1:
                s2a s2aVar2 = this.b;
                byte b3 = s2aVar2.W;
                int i4 = s2aVar2.i0;
                s2aVar2.h = null;
                int i5 = s2aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || s2aVar2.V.a() != 0) {
                        i2 = i6;
                        s2aVar2.E0 -= 2;
                    } else {
                        kn3 kn3Var = s2aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        bl3 bl3Var = s2aVar2.V;
                        kn3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, bl3Var != null ? bl3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        s2aVar2.W(str2);
                        s2aVar2.V(i2, str2);
                        s2aVar2.U(i2, str2);
                        break;
                    } else {
                        s2aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                s2a s2aVar3 = this.b;
                s2aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                pj7 a0 = pj7.a0(s2aVar3.t0);
                int i7 = s2aVar3.i0;
                ArrayList arrayList4 = s2aVar3.r0;
                String str4 = this.d;
                a0.N0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                pl.e3(new ob7((Object) s2aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                mk4.I1(str4, s2aVar3.z0);
                s2aVar3.A0 = false;
                if (str4.length() >= 3 && (qf6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    s2aVar3.A0 = true;
                }
                pl.e3(new cf3(s2aVar3, (byte) 13));
                break;
        }
    }

    public /* synthetic */ bn3(s2a s2aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = s2aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
