// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lea b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ nr3(lea leaVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = leaVar;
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
                lea leaVar = this.b;
                leaVar.f = null;
                byte b2 = leaVar.Z;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        qs7.a0(leaVar.w0).a.b(new nr3(leaVar, lowerCase, i, str, (byte) 2));
                        if (leaVar.l0 == 15) {
                            nr3 nr3Var = new nr3(leaVar, i, str, str2);
                            leaVar.h = nr3Var;
                            cn.g3(nr3Var);
                            break;
                        } else {
                            leaVar.H0 -= 2;
                            break;
                        }
                    } else {
                        leaVar.h0 = 0;
                        cn.g3(new pk7((Object) leaVar, leaVar.h0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (leaVar.l0 == 15) {
                }
            case 1:
                lea leaVar2 = this.b;
                byte b3 = leaVar2.Z;
                int i4 = leaVar2.l0;
                leaVar2.h = null;
                int i5 = leaVar2.h0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || leaVar2.Y.a() != 0) {
                        i2 = i6;
                        leaVar2.H0 -= 2;
                    } else {
                        vr3 vr3Var = leaVar2.n0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        np3 np3Var = leaVar2.Y;
                        vr3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, np3Var != null ? np3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        leaVar2.W(str2);
                        leaVar2.V(i2, str2);
                        leaVar2.U(i2, str2);
                        break;
                    } else {
                        leaVar2.H0--;
                        break;
                    }
                }
                break;
            default:
                lea leaVar3 = this.b;
                leaVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                qs7 a0 = qs7.a0(leaVar3.w0);
                int i7 = leaVar3.l0;
                ArrayList arrayList4 = leaVar3.u0;
                String str4 = this.d;
                a0.P0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                cn.g3(new pk7((Object) leaVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                nq4.K1(str4, leaVar3.C0);
                leaVar3.D0 = false;
                if (str4.length() >= 3 && (uo6.M0(2131754103, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    leaVar3.D0 = true;
                }
                cn.g3(new hg3(leaVar3, (byte) 17));
                break;
        }
    }

    public /* synthetic */ nr3(lea leaVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = leaVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
