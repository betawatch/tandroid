// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fd7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r18 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ fd7(pd7 pd7Var, String str, boolean z, TLRPC.User user, String str2, sr7 sr7Var, String str3) {
        this.c = pd7Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = sr7Var;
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
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                cm.f3(new o27((pd7) r18Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (sr7) obj, (String) serializable, (byte) 4));
                break;
            default:
                noa noaVar = (noa) r18Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                zna znaVar = (zna) obj;
                boolean z = this.b;
                if (tL_error != null && mk4.r(tL_error.text)) {
                    int c = mk4.c(tL_error.text);
                    if (arrayList == null) {
                        if (znaVar != null) {
                            if (!((c < 0 || (zArr = znaVar.s) == null || c >= zArr.length) ? znaVar.r : zArr[c])) {
                                if (c < 0) {
                                    znaVar.r = true;
                                } else {
                                    boolean[] zArr2 = znaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[znaVar.x.size()];
                                        znaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                cm.f3(new dd5(noaVar, tLObject2, c, znaVar, arrayList2, z, (byte) 4));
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
                        noaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, znaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                cm.f3(new zma(noaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ fd7(noa noaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, zna znaVar, boolean z) {
        this.c = noaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = znaVar;
        this.b = z;
    }
}
