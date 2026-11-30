// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z0a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ pl3(z0a z0aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = z0aVar;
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
                z0a z0aVar = this.b;
                z0aVar.f = null;
                byte b2 = z0aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        uh7.a0(z0aVar.t0).a.c(new pl3(z0aVar, lowerCase, i, str, (byte) 2));
                        if (z0aVar.i0 == 15) {
                            pl3 pl3Var = new pl3(z0aVar, i, str, str2);
                            z0aVar.h = pl3Var;
                            hl.d3(pl3Var);
                            break;
                        } else {
                            z0aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        z0aVar.e0 = 0;
                        hl.d3(new u97((Object) z0aVar, z0aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (z0aVar.i0 == 15) {
                }
            case 1:
                z0a z0aVar2 = this.b;
                byte b3 = z0aVar2.W;
                int i4 = z0aVar2.i0;
                z0aVar2.h = null;
                int i5 = z0aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || z0aVar2.V.a() != 0) {
                        i2 = i6;
                        z0aVar2.E0 -= 2;
                    } else {
                        yl3 yl3Var = z0aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        oj3 oj3Var = z0aVar2.V;
                        yl3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, oj3Var != null ? oj3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        z0aVar2.W(str2);
                        z0aVar2.V(i2, str2);
                        z0aVar2.U(i2, str2);
                        break;
                    } else {
                        z0aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                z0a z0aVar3 = this.b;
                z0aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                uh7 a0 = uh7.a0(z0aVar3.t0);
                int i7 = z0aVar3.i0;
                ArrayList arrayList4 = z0aVar3.r0;
                String str4 = this.d;
                a0.M0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                hl.d3(new u97((Object) z0aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                vi4.E1(str4, z0aVar3.z0);
                z0aVar3.A0 = false;
                if (str4.length() >= 3 && (xd6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    z0aVar3.A0 = true;
                }
                hl.d3(new lh3(z0aVar3, (byte) 11));
                break;
        }
    }

    public /* synthetic */ pl3(z0a z0aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = z0aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
