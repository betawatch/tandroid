// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class q57 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ nt7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ q57(a67 a67Var, String str, boolean z, TLRPC.User user, String str2, ak7 ak7Var, String str3) {
        this.c = a67Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = ak7Var;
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
        nt7 nt7Var = this.c;
        switch (b) {
            case 0:
                pl.e3(new wu6((a67) nt7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (ak7) obj, (String) serializable, (byte) 4));
                break;
            default:
                kea keaVar = (kea) nt7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                wda wdaVar = (wda) obj;
                boolean z = this.b;
                if (tL_error != null && ag4.r(tL_error.text)) {
                    int c = ag4.c(tL_error.text);
                    if (arrayList == null) {
                        if (wdaVar != null) {
                            if (!((c < 0 || (zArr = wdaVar.s) == null || c >= zArr.length) ? wdaVar.r : zArr[c])) {
                                if (c < 0) {
                                    wdaVar.r = true;
                                } else {
                                    boolean[] zArr2 = wdaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[wdaVar.x.size()];
                                        wdaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                pl.e3(new j65(keaVar, tLObject2, c, wdaVar, arrayList2, z, (byte) 4));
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
                        keaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, wdaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                pl.e3(new wca(keaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ q57(kea keaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, wda wdaVar, boolean z) {
        this.c = keaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = wdaVar;
        this.b = z;
    }
}
