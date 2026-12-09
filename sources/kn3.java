// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ kn3(d5a d5aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = d5aVar;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0153  */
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
                d5a d5aVar = this.b;
                d5aVar.f = null;
                byte b2 = d5aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        ml7.a0(d5aVar.t0).a.b(new kn3(d5aVar, lowerCase, i, str, (byte) 2));
                        if (d5aVar.i0 == 15) {
                            kn3 kn3Var = new kn3(d5aVar, i, str, str2);
                            d5aVar.h = kn3Var;
                            bm.f3(kn3Var);
                            break;
                        } else {
                            d5aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        d5aVar.e0 = 0;
                        bm.f3(new md7((Object) d5aVar, d5aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (d5aVar.i0 == 15) {
                }
            case 1:
                d5a d5aVar2 = this.b;
                byte b3 = d5aVar2.W;
                int i4 = d5aVar2.i0;
                d5aVar2.h = null;
                int i5 = d5aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || d5aVar2.V.a() != 0) {
                        i2 = i6;
                        d5aVar2.E0 -= 2;
                    } else {
                        sn3 sn3Var = d5aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        kl3 kl3Var = d5aVar2.V;
                        sn3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, kl3Var != null ? kl3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        d5aVar2.W(str2);
                        d5aVar2.V(i2, str2);
                        d5aVar2.U(i2, str2);
                        break;
                    } else {
                        d5aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                d5a d5aVar3 = this.b;
                d5aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ml7 a0 = ml7.a0(d5aVar3.t0);
                int i7 = d5aVar3.i0;
                ArrayList arrayList4 = d5aVar3.r0;
                String str4 = this.d;
                a0.N0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                bm.f3(new md7((Object) d5aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                dl4.I1(str4, d5aVar3.z0);
                d5aVar3.A0 = false;
                if (str4.length() >= 3 && (kh6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    d5aVar3.A0 = true;
                }
                bm.f3(new ed3(d5aVar3, (byte) 15));
                break;
        }
    }

    public /* synthetic */ kn3(d5a d5aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = d5aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
