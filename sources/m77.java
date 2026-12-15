// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class m77 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ nv7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ m77(w77 w77Var, String str, boolean z, TLRPC.User user, String str2, zl7 zl7Var, String str3) {
        this.c = w77Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = zl7Var;
        this.f = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean[] zArr;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Serializable serializable = this.f;
        Object obj3 = this.e;
        Serializable serializable2 = this.d;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new tw6((w77) nv7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (zl7) obj, (String) serializable, (byte) 4));
                break;
            default:
                qga qgaVar = (qga) nv7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                cga cgaVar = (cga) obj;
                boolean z = this.b;
                if (tL_error != null && xg4.r(tL_error.text)) {
                    int c = xg4.c(tL_error.text);
                    if (arrayList == null) {
                        if (cgaVar != null) {
                            if (!((c < 0 || (zArr = cgaVar.s) == null || c >= zArr.length) ? cgaVar.r : zArr[c])) {
                                if (c < 0) {
                                    cgaVar.r = true;
                                } else {
                                    boolean[] zArr2 = cgaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[cgaVar.x.size()];
                                        cgaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                bm.f3(new m85(qgaVar, tLObject2, c, cgaVar, arrayList2, z, (byte) 4));
                                break;
                            }
                        }
                    } else {
                        ArrayList arrayList4 = new ArrayList(arrayList);
                        if (c >= 0) {
                            int i = 0;
                            while (i < arrayList4.size()) {
                                arrayList4.set(i, c == i ? arrayList4.get(i) : null);
                                i++;
                            }
                        }
                        qgaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, cgaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                bm.f3(new cfa(qgaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ m77(qga qgaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, cga cgaVar, boolean z) {
        this.c = qgaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = cgaVar;
        this.b = z;
    }
}
