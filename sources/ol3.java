// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uw9 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;

    public /* synthetic */ ol3(uw9 uw9Var, int i, String str, String str2) {
        this.a = (byte) 0;
        this.b = uw9Var;
        this.d = i;
        this.c = str;
        this.e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0063  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        String str;
        byte b = this.a;
        String str2 = this.e;
        switch (b) {
            case 0:
                uw9 uw9Var = this.b;
                byte b2 = uw9Var.Z;
                int i3 = uw9Var.l0;
                uw9Var.h = null;
                int i4 = uw9Var.h0;
                int i5 = this.d;
                if (i5 == i4) {
                    if (b2 == 2 || i3 == 6 || i3 == 5 || uw9Var.Y.a() != 0) {
                        i = i5;
                        uw9Var.H0 -= 2;
                    } else {
                        ul3 ul3Var = uw9Var.n0;
                        boolean z = i3 != 4;
                        boolean z2 = (i3 == 4 || i3 == 11) ? false : true;
                        boolean z3 = i3 == 2 || i3 == 1;
                        boolean z4 = i3 == 0;
                        ki3 ki3Var = uw9Var.Y;
                        ul3Var.h(this.c, true, z, true, z2, z3, 0L, z4, 0, i5, ki3Var != null ? ki3Var.a() : 0L, null);
                        i = i5;
                    }
                    if (b2 != 0 && i3 != 15) {
                        uw9Var.W(str2);
                        uw9Var.V(i, str2);
                        uw9Var.U(i, str2);
                        break;
                    } else {
                        uw9Var.H0--;
                        break;
                    }
                }
                break;
            case 1:
                uw9 uw9Var2 = this.b;
                uw9Var2.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                hg7 c0 = hg7.c0(uw9Var2.w0);
                int i6 = uw9Var2.l0;
                ArrayList arrayList4 = uw9Var2.u0;
                String str3 = this.c;
                c0.R0(i6, str3, arrayList, arrayList2, arrayList3, arrayList4, -1);
                pm.h3(new h87((Object) uw9Var2, this.d, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                gi4.K1(str3, uw9Var2.C0);
                uw9Var2.D0 = false;
                if (str3.length() >= 3 && (md6.M0(2131754103, null).toLowerCase().startsWith(str3) || "archive".startsWith(str2))) {
                    uw9Var2.D0 = true;
                }
                pm.h3(new rl3(uw9Var2, (byte) 0));
                break;
            default:
                uw9 uw9Var3 = this.b;
                uw9Var3.f = null;
                byte b3 = uw9Var3.Z;
                String str4 = this.c;
                int i7 = this.d;
                if (b3 != 2) {
                    String lowerCase = str4.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i2 = i7;
                        str = str4;
                        hg7.c0(uw9Var3.w0).a.b(new ol3(uw9Var3, lowerCase, i2, str, (byte) 1));
                        if (uw9Var3.l0 == 15) {
                            ol3 ol3Var = new ol3(uw9Var3, i2, str, str2);
                            uw9Var3.h = ol3Var;
                            pm.h3(ol3Var);
                            break;
                        } else {
                            uw9Var3.H0 -= 2;
                            break;
                        }
                    } else {
                        uw9Var3.h0 = 0;
                        pm.h3(new h87((Object) uw9Var3, uw9Var3.h0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i2 = i7;
                str = str4;
                if (uw9Var3.l0 == 15) {
                }
        }
    }

    public /* synthetic */ ol3(uw9 uw9Var, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = uw9Var;
        this.c = str;
        this.d = i;
        this.e = str2;
    }
}
