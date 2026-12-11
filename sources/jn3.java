// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ jn3(v4a v4aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = v4aVar;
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
                v4a v4aVar = this.b;
                v4aVar.f = null;
                byte b2 = v4aVar.W;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        zk7.a0(v4aVar.t0).a.b(new jn3(v4aVar, lowerCase, i, str, (byte) 2));
                        if (v4aVar.i0 == 15) {
                            jn3 jn3Var = new jn3(v4aVar, i, str, str2);
                            v4aVar.h = jn3Var;
                            am.f3(jn3Var);
                            break;
                        } else {
                            v4aVar.E0 -= 2;
                            break;
                        }
                    } else {
                        v4aVar.e0 = 0;
                        am.f3(new ad7((Object) v4aVar, v4aVar.e0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (v4aVar.i0 == 15) {
                }
            case 1:
                v4a v4aVar2 = this.b;
                byte b3 = v4aVar2.W;
                int i4 = v4aVar2.i0;
                v4aVar2.h = null;
                int i5 = v4aVar2.e0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || v4aVar2.V.a() != 0) {
                        i2 = i6;
                        v4aVar2.E0 -= 2;
                    } else {
                        rn3 rn3Var = v4aVar2.k0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        jl3 jl3Var = v4aVar2.V;
                        rn3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, jl3Var != null ? jl3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        v4aVar2.W(str2);
                        v4aVar2.V(i2, str2);
                        v4aVar2.U(i2, str2);
                        break;
                    } else {
                        v4aVar2.E0--;
                        break;
                    }
                }
                break;
            default:
                v4a v4aVar3 = this.b;
                v4aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                zk7 a0 = zk7.a0(v4aVar3.t0);
                int i7 = v4aVar3.i0;
                ArrayList arrayList4 = v4aVar3.r0;
                String str4 = this.d;
                a0.N0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                am.f3(new ad7((Object) v4aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                dl4.I1(str4, v4aVar3.z0);
                v4aVar3.A0 = false;
                if (str4.length() >= 3 && (jh6.M0(2131754135, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    v4aVar3.A0 = true;
                }
                am.f3(new kf3(v4aVar3, (byte) 13));
                break;
        }
    }

    public /* synthetic */ jn3(v4a v4aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = v4aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
