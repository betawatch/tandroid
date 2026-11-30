// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ nl3(sz9 sz9Var, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = sz9Var;
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0155  */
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
                sz9 sz9Var = this.b;
                sz9Var.f = null;
                byte b2 = sz9Var.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        rg7.a0(sz9Var.t0).a.c(new nl3(sz9Var, lowerCase, i, str, (byte) 2));
                        if (sz9Var.i0 == 15) {
                            nl3 nl3Var = new nl3(sz9Var, i, str, str2);
                            sz9Var.h = nl3Var;
                            gl.d3(nl3Var);
                            break;
                        } else {
                            sz9Var.E0 -= 2;
                            break;
                        }
                    } else {
                        sz9Var.e0 = 0;
                        gl.d3(new s87((Object) sz9Var, sz9Var.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (sz9Var.i0 == 15) {
                }
            case 1:
                sz9 sz9Var2 = this.b;
                byte b3 = sz9Var2.W;
                int i4 = sz9Var2.i0;
                sz9Var2.h = null;
                int i5 = sz9Var2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || sz9Var2.V.a() != 0) {
                        i2 = i6;
                        sz9Var2.E0 -= 2;
                    } else {
                        wl3 wl3Var = sz9Var2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        mj3 mj3Var = sz9Var2.V;
                        wl3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, mj3Var != null ? mj3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        sz9Var2.W(str2);
                        sz9Var2.V(i2, str2);
                        sz9Var2.U(i2, str2);
                        break;
                    } else {
                        sz9Var2.E0--;
                        break;
                    }
                }
                break;
            default:
                sz9 sz9Var3 = this.b;
                sz9Var3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                rg7 a0 = rg7.a0(sz9Var3.t0);
                int i7 = sz9Var3.i0;
                ArrayList arrayList4 = sz9Var3.r0;
                String str4 = this.d;
                a0.M0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                gl.d3(new s87((Object) sz9Var3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                oi4.E1(str4, sz9Var3.z0);
                sz9Var3.A0 = false;
                if (str4.length() >= 3 && (sc6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    sz9Var3.A0 = true;
                }
                gl.d3(new ih3(sz9Var3, (byte) 11));
                break;
        }
    }

    public /* synthetic */ nl3(sz9 sz9Var, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = sz9Var;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
