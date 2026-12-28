// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5a b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ io3(i5a i5aVar, int i, String str, String str2) {
        this.a = (byte) 1;
        this.b = i5aVar;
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
                i5a i5aVar = this.b;
                i5aVar.f = null;
                byte b2 = i5aVar.Z;
                String str3 = this.d;
                int i3 = this.c;
                if (b2 != 2) {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() != 0) {
                        i = i3;
                        str = str3;
                        xl7.b0(i5aVar.w0).a.b(new io3(i5aVar, lowerCase, i, str, (byte) 2));
                        if (i5aVar.l0 == 15) {
                            io3 io3Var = new io3(i5aVar, i, str, str2);
                            i5aVar.h = io3Var;
                            nm.h3(io3Var);
                            break;
                        } else {
                            i5aVar.H0 -= 2;
                            break;
                        }
                    } else {
                        i5aVar.h0 = 0;
                        nm.h3(new qd7((Object) i5aVar, i5aVar.h0, (Object) new ArrayList(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 12));
                    }
                }
                i = i3;
                str = str3;
                if (i5aVar.l0 == 15) {
                }
            case 1:
                i5a i5aVar2 = this.b;
                byte b3 = i5aVar2.Z;
                int i4 = i5aVar2.l0;
                i5aVar2.h = null;
                int i5 = i5aVar2.h0;
                int i6 = this.c;
                if (i6 == i5) {
                    if (b3 == 2 || i4 == 6 || i4 == 5 || i5aVar2.Y.a() != 0) {
                        i2 = i6;
                        i5aVar2.H0 -= 2;
                    } else {
                        qo3 qo3Var = i5aVar2.n0;
                        boolean z = i4 != 4;
                        boolean z2 = (i4 == 4 || i4 == 11) ? false : true;
                        boolean z3 = i4 == 2 || i4 == 1;
                        boolean z4 = i4 == 0;
                        dl3 dl3Var = i5aVar2.Y;
                        qo3Var.h(this.d, true, z, true, z2, z3, 0L, z4, 0, i6, dl3Var != null ? dl3Var.a() : 0L, null);
                        i2 = i6;
                    }
                    if (b3 != 0 && i4 != 15) {
                        i5aVar2.W(str2);
                        i5aVar2.V(i2, str2);
                        i5aVar2.U(i2, str2);
                        break;
                    } else {
                        i5aVar2.H0--;
                        break;
                    }
                }
                break;
            default:
                i5a i5aVar3 = this.b;
                i5aVar3.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                xl7 b0 = xl7.b0(i5aVar3.w0);
                int i7 = i5aVar3.l0;
                ArrayList arrayList4 = i5aVar3.u0;
                String str4 = this.d;
                b0.Q0(i7, str4, arrayList, arrayList2, arrayList3, arrayList4, -1);
                nm.h3(new qd7((Object) i5aVar3, this.c, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, (byte) 12));
                mm4.K1(str4, i5aVar3.C0);
                i5aVar3.D0 = false;
                if (str4.length() >= 3 && (ki6.M0(2131754103, null).toLowerCase().startsWith(str4) || "archive".startsWith(str2))) {
                    i5aVar3.D0 = true;
                }
                nm.h3(new ed3(i5aVar3, (byte) 17));
                break;
        }
    }

    public /* synthetic */ io3(i5a i5aVar, String str, int i, String str2, byte b) {
        this.a = b;
        this.b = i5aVar;
        this.d = str;
        this.c = i;
        this.e = str2;
    }
}
