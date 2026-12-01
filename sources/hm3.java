// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym3 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ hm3(ym3 ym3Var, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = ym3Var;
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
                ym3 ym3Var = this.b;
                ym3Var.f = null;
                byte b2 = ym3Var.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        vi7.a0(ym3Var.t0).a.c(new hm3(ym3Var, lowerCase, i, str, (byte) 2));
                        if (ym3Var.i0 == 15) {
                            hm3 hm3Var = new hm3(ym3Var, i, str, str2);
                            ym3Var.h = hm3Var;
                            gl.d3(hm3Var);
                            break;
                        } else {
                            ym3Var.E0 -= 2;
                            break;
                        }
                    } else {
                        ym3Var.e0 = 0;
                        gl.d3(new va7((Object) ym3Var, ym3Var.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (ym3Var.i0 == 15) {
                }
            case 1:
                ym3 ym3Var2 = this.b;
                byte b3 = ym3Var2.W;
                int i4 = ym3Var2.i0;
                ym3Var2.h = null;
                int i5 = ym3Var2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || ym3Var2.V.a() != 0) {
                        i2 = i6;
                        ym3Var2.E0 -= 2;
                    } else {
                        rm3 rm3Var = ym3Var2.k0;
                        long j = 0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        hk3 hk3Var = ym3Var2.V;
                        if (hk3Var != null) {
                            j = hk3Var.a();
                        }
                        rm3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, j, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        ym3Var2.W(str2);
                        ym3Var2.V(i2, str2);
                        ym3Var2.U(i2, str2);
                        break;
                    } else {
                        ym3Var2.E0--;
                        break;
                    }
                }
                break;
            default:
                ym3 ym3Var3 = this.b;
                ym3Var3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                vi7 a0 = vi7.a0(ym3Var3.t0);
                int i7 = ym3Var3.i0;
                ArrayList arrayList4 = ym3Var3.r0;
                String str4 = this.d;
                a0.M0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                gl.d3(new va7((Object) ym3Var3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                sj4.H1(str4, ym3Var3.z0);
                ym3Var3.A0 = false;
                if (str4.length() >= 3 && (ve6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    ym3Var3.A0 = true;
                }
                gl.d3(new om3(ym3Var3, (byte) 0));
                break;
        }
    }

    public /* synthetic */ hm3(ym3 ym3Var, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = ym3Var;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
