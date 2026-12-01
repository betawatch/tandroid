// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ hm3(c2a c2aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = c2aVar;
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
                c2a c2aVar = this.b;
                c2aVar.f = null;
                byte b2 = c2aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        vi7.a0(c2aVar.t0).a.c(new hm3(c2aVar, lowerCase, i, str, (byte) 2));
                        if (c2aVar.i0 == 15) {
                            hm3 hm3Var = new hm3(c2aVar, i, str, str2);
                            c2aVar.h = hm3Var;
                            gl.d3(hm3Var);
                            break;
                        } else {
                            c2aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        c2aVar.e0 = 0;
                        gl.d3(new va7((Object) c2aVar, c2aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (c2aVar.i0 == 15) {
                }
            case 1:
                c2a c2aVar2 = this.b;
                byte b3 = c2aVar2.W;
                int i4 = c2aVar2.i0;
                c2aVar2.h = null;
                int i5 = c2aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || c2aVar2.V.a() != 0) {
                        i2 = i6;
                        c2aVar2.E0 -= 2;
                    } else {
                        qm3 qm3Var = c2aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        hk3 hk3Var = c2aVar2.V;
                        qm3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, hk3Var != null ? hk3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        c2aVar2.W(str2);
                        c2aVar2.V(i2, str2);
                        c2aVar2.U(i2, str2);
                        break;
                    } else {
                        c2aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                c2a c2aVar3 = this.b;
                c2aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                vi7 a0 = vi7.a0(c2aVar3.t0);
                int i7 = c2aVar3.i0;
                ArrayList arrayList4 = c2aVar3.r0;
                String str4 = this.d;
                a0.M0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                gl.d3(new va7((Object) c2aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                sj4.H1(str4, c2aVar3.z0);
                c2aVar3.A0 = false;
                if (str4.length() >= 3 && (ue6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    c2aVar3.A0 = true;
                }
                gl.d3(new ie3(c2aVar3, (byte) 13));
                break;
        }
    }

    public /* synthetic */ hm3(c2a c2aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = c2aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
