// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xr3 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ hr3(xr3 xr3Var, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = xr3Var;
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
                xr3 xr3Var = this.b;
                xr3Var.f = null;
                byte b2 = xr3Var.Z;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        ms7.b0(xr3Var.w0).a.b(new hr3(xr3Var, lowerCase, i, str, (byte) 2));
                        if (xr3Var.l0 == 15) {
                            hr3 hr3Var = new hr3(xr3Var, i, str, str2);
                            xr3Var.h = hr3Var;
                            an.h3(hr3Var);
                            break;
                        } else {
                            xr3Var.H0 -= 2;
                            break;
                        }
                    } else {
                        xr3Var.h0 = 0;
                        an.h3(new ek7((Object) xr3Var, xr3Var.h0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (xr3Var.l0 == 15) {
                }
            case 1:
                xr3 xr3Var2 = this.b;
                byte b3 = xr3Var2.Z;
                int i4 = xr3Var2.l0;
                xr3Var2.h = null;
                int i5 = xr3Var2.h0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || xr3Var2.Y.a() != 0) {
                        i2 = i6;
                        xr3Var2.H0 -= 2;
                    } else {
                        qr3 qr3Var = xr3Var2.n0;
                        long j = 0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        hp3 hp3Var = xr3Var2.Y;
                        if (hp3Var != null) {
                            j = hp3Var.a();
                        }
                        qr3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, j, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        xr3Var2.W(str2);
                        xr3Var2.V(i2, str2);
                        xr3Var2.U(i2, str2);
                        break;
                    } else {
                        xr3Var2.H0--;
                        break;
                    }
                }
                break;
            default:
                xr3 xr3Var3 = this.b;
                xr3Var3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ms7 b0 = ms7.b0(xr3Var3.w0);
                int i7 = xr3Var3.l0;
                ArrayList arrayList4 = xr3Var3.u0;
                String str4 = this.d;
                b0.Q0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                an.h3(new ek7((Object) xr3Var3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                fq4.K1(str4, xr3Var3.C0);
                xr3Var3.D0 = false;
                if (str4.length() >= 3 && (oo6.M0(2131754103, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    xr3Var3.D0 = true;
                }
                an.h3(new nr3(xr3Var3, (byte) 0));
                break;
        }
    }

    public /* synthetic */ hr3(xr3 xr3Var, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = xr3Var;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
