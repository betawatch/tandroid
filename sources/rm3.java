// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in3 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ rm3(in3 in3Var, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = in3Var;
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
                in3 in3Var = this.b;
                in3Var.f = null;
                byte b2 = in3Var.Z;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        wi7.c0(in3Var.w0).a.b(new rm3(in3Var, lowerCase, i, str, (byte) 2));
                        if (in3Var.l0 == 15) {
                            rm3 rm3Var = new rm3(in3Var, i, str, str2);
                            in3Var.h = rm3Var;
                            pm.h3(rm3Var);
                            break;
                        } else {
                            in3Var.H0 -= 2;
                            break;
                        }
                    } else {
                        in3Var.h0 = 0;
                        pm.h3(new ua7((Object) in3Var, in3Var.h0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (in3Var.l0 == 15) {
                }
            case 1:
                in3 in3Var2 = this.b;
                byte b3 = in3Var2.Z;
                int i4 = in3Var2.l0;
                in3Var2.h = null;
                int i5 = in3Var2.h0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || in3Var2.Y.a() != 0) {
                        i2 = i6;
                        in3Var2.H0 -= 2;
                    } else {
                        an3 an3Var = in3Var2.n0;
                        long j = 0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        nj3 nj3Var = in3Var2.Y;
                        if (nj3Var != null) {
                            j = nj3Var.a();
                        }
                        an3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, j, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        in3Var2.W(str2);
                        in3Var2.V(i2, str2);
                        in3Var2.U(i2, str2);
                        break;
                    } else {
                        in3Var2.H0--;
                        break;
                    }
                }
                break;
            default:
                in3 in3Var3 = this.b;
                in3Var3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                wi7 c0 = wi7.c0(in3Var3.w0);
                int i7 = in3Var3.l0;
                ArrayList arrayList4 = in3Var3.u0;
                String str4 = this.d;
                c0.R0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                pm.h3(new ua7((Object) in3Var3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                ak4.K1(str4, in3Var3.C0);
                in3Var3.D0 = false;
                if (str4.length() >= 3 && (rf6.M0(2131754103, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    in3Var3.D0 = true;
                }
                pm.h3(new xm3(in3Var3, (byte) 0));
                break;
        }
    }

    public /* synthetic */ rm3(in3 in3Var, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = in3Var;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
