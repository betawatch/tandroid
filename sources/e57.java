// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e57 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zr7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ e57(o57 o57Var, String str, boolean z, TLRPC.User user, String str2, oj7 oj7Var, String str3) {
        this.c = o57Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = oj7Var;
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
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ol.d3(new ku6((o57) zr7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (oj7) obj, (String) serializable, (byte) 4));
                break;
            default:
                cda cdaVar = (cda) zr7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                oca ocaVar = (oca) obj;
                boolean z = this.b;
                if (tL_error != null && pf4.r(tL_error.text)) {
                    int c = pf4.c(tL_error.text);
                    if (arrayList == null) {
                        if (ocaVar != null) {
                            if (!((c < 0 || (zArr = ocaVar.s) == null || c >= zArr.length) ? ocaVar.r : zArr[c])) {
                                if (c < 0) {
                                    ocaVar.r = true;
                                } else {
                                    boolean[] zArr2 = ocaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[ocaVar.x.size()];
                                        ocaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                ol.d3(new z55((Object) cdaVar, tLObject2, c, (Object) ocaVar, (Object) arrayList2, z, (byte) 4));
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
                        cdaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, ocaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                ol.d3(new nba(cdaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ e57(cda cdaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, oca ocaVar, boolean z) {
        this.c = cdaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = ocaVar;
        this.b = z;
    }
}
