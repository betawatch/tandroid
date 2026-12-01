// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l47 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kr7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ l47(v47 v47Var, String str, boolean z, TLRPC.User user, String str2, vi7 vi7Var, String str3) {
        this.c = v47Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = vi7Var;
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
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new rt6((v47) kr7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (vi7) obj, (String) serializable, (byte) 4));
                break;
            default:
                oca ocaVar = (oca) kr7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                aca acaVar = (aca) obj;
                boolean z = this.b;
                if (tL_error != null && ue4.r(tL_error.text)) {
                    int c = ue4.c(tL_error.text);
                    if (arrayList == null) {
                        if (acaVar != null) {
                            if (!((c < 0 || (zArr = acaVar.s) == null || c >= zArr.length) ? acaVar.r : zArr[c])) {
                                if (c < 0) {
                                    acaVar.r = true;
                                } else {
                                    boolean[] zArr2 = acaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[acaVar.x.size()];
                                        acaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                gl.d3(new f55((Object) ocaVar, tLObject2, c, (Object) acaVar, (Object) arrayList2, z, (byte) 4));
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
                        ocaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, acaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                gl.d3(new zaa(ocaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ l47(oca ocaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, aca acaVar, boolean z) {
        this.c = ocaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = acaVar;
        this.b = z;
    }
}
