// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ jo3(e7a e7aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = e7aVar;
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
                e7a e7aVar = this.b;
                e7aVar.f = null;
                byte b2 = e7aVar.Z;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        cn7.c0(e7aVar.w0).a.b(new jo3(e7aVar, lowerCase, i, str, (byte) 2));
                        if (e7aVar.l0 == 15) {
                            jo3 jo3Var = new jo3(e7aVar, i, str, str2);
                            e7aVar.h = jo3Var;
                            nm.h3(jo3Var);
                            break;
                        } else {
                            e7aVar.H0 -= 2;
                            break;
                        }
                    } else {
                        e7aVar.h0 = 0;
                        nm.h3(new xe7((Object) e7aVar, e7aVar.h0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (e7aVar.l0 == 15) {
                }
            case 1:
                e7a e7aVar2 = this.b;
                byte b3 = e7aVar2.Z;
                int i4 = e7aVar2.l0;
                e7aVar2.h = null;
                int i5 = e7aVar2.h0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || e7aVar2.Y.a() != 0) {
                        i2 = i6;
                        e7aVar2.H0 -= 2;
                    } else {
                        ro3 ro3Var = e7aVar2.n0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        el3 el3Var = e7aVar2.Y;
                        ro3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, el3Var != null ? el3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        e7aVar2.W(str2);
                        e7aVar2.V(i2, str2);
                        e7aVar2.U(i2, str2);
                        break;
                    } else {
                        e7aVar2.H0--;
                        break;
                    }
                }
                break;
            default:
                e7a e7aVar3 = this.b;
                e7aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                cn7 c0 = cn7.c0(e7aVar3.w0);
                int i7 = e7aVar3.l0;
                ArrayList arrayList4 = e7aVar3.u0;
                String str4 = this.d;
                c0.R0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                nm.h3(new xe7((Object) e7aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                nm4.K1(str4, e7aVar3.C0);
                e7aVar3.D0 = false;
                if (str4.length() >= 3 && (fj6.M0(2131754103, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    e7aVar3.D0 = true;
                }
                nm.h3(new fd3(e7aVar3, (byte) 17));
                break;
        }
    }

    public /* synthetic */ jo3(e7a e7aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = e7aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
