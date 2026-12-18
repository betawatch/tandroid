// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar3 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ kq3(ar3 ar3Var, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = ar3Var;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0150  */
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
                ar3 ar3Var = this.b;
                ar3Var.f = null;
                byte b2 = ar3Var.Z;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        sr7.a0(ar3Var.w0).a.b(new kq3(ar3Var, lowerCase, i, str, (byte) 2));
                        if (ar3Var.l0 == 15) {
                            kq3 kq3Var = new kq3(ar3Var, i, str, str2);
                            ar3Var.h = kq3Var;
                            cm.f3(kq3Var);
                            break;
                        } else {
                            ar3Var.H0 -= 2;
                            break;
                        }
                    } else {
                        ar3Var.h0 = 0;
                        cm.f3(new tj7((Object) ar3Var, ar3Var.h0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (ar3Var.l0 == 15) {
                }
            case 1:
                ar3 ar3Var2 = this.b;
                byte b3 = ar3Var2.Z;
                int i4 = ar3Var2.l0;
                ar3Var2.h = null;
                int i5 = ar3Var2.h0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || ar3Var2.Y.a() != 0) {
                        i2 = i6;
                        ar3Var2.H0 -= 2;
                    } else {
                        tq3 tq3Var = ar3Var2.n0;
                        long j = 0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        ko3 ko3Var = ar3Var2.Y;
                        if (ko3Var != null) {
                            j = ko3Var.a();
                        }
                        tq3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, j, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        ar3Var2.W(str2);
                        ar3Var2.V(i2, str2);
                        ar3Var2.U(i2, str2);
                        break;
                    } else {
                        ar3Var2.H0--;
                        break;
                    }
                }
                break;
            default:
                ar3 ar3Var3 = this.b;
                ar3Var3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                sr7 a0 = sr7.a0(ar3Var3.w0);
                int i7 = ar3Var3.l0;
                ArrayList arrayList4 = ar3Var3.u0;
                String str4 = this.d;
                a0.P0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                cm.f3(new tj7((Object) ar3Var3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                jp4.I1(str4, ar3Var3.C0);
                ar3Var3.D0 = false;
                if (str4.length() >= 3 && (on6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    ar3Var3.D0 = true;
                }
                cm.f3(new qq3(ar3Var3, (byte) 0));
                break;
        }
    }

    public /* synthetic */ kq3(ar3 ar3Var, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = ar3Var;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
