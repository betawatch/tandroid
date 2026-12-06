// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j4a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ gn3(j4a j4aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = j4aVar;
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
                j4a j4aVar = this.b;
                j4aVar.f = null;
                byte b2 = j4aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        gk7.a0(j4aVar.t0).a.b(new gn3(j4aVar, lowerCase, i, str, (byte) 2));
                        if (j4aVar.i0 == 15) {
                            gn3 gn3Var = new gn3(j4aVar, i, str, str2);
                            j4aVar.h = gn3Var;
                            ul.e3(gn3Var);
                            break;
                        } else {
                            j4aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        j4aVar.e0 = 0;
                        ul.e3(new hc7((Object) j4aVar, j4aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (j4aVar.i0 == 15) {
                }
            case 1:
                j4a j4aVar2 = this.b;
                byte b3 = j4aVar2.W;
                int i4 = j4aVar2.i0;
                j4aVar2.h = null;
                int i5 = j4aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || j4aVar2.V.a() != 0) {
                        i2 = i6;
                        j4aVar2.E0 -= 2;
                    } else {
                        pn3 pn3Var = j4aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        gl3 gl3Var = j4aVar2.V;
                        pn3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, gl3Var != null ? gl3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        j4aVar2.W(str2);
                        j4aVar2.V(i2, str2);
                        j4aVar2.U(i2, str2);
                        break;
                    } else {
                        j4aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                j4a j4aVar3 = this.b;
                j4aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                gk7 a0 = gk7.a0(j4aVar3.t0);
                int i7 = j4aVar3.i0;
                ArrayList arrayList4 = j4aVar3.r0;
                String str4 = this.d;
                a0.N0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                ul.e3(new hc7((Object) j4aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                zk4.I1(str4, j4aVar3.z0);
                j4aVar3.A0 = false;
                if (str4.length() >= 3 && (fg6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    j4aVar3.A0 = true;
                }
                ul.e3(new hf3(j4aVar3, (byte) 13));
                break;
        }
    }

    public /* synthetic */ gn3(j4a j4aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = j4aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
