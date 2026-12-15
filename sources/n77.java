// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n77 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ov7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ n77(x77 x77Var, String str, boolean z, TLRPC.User user, String str2, am7 am7Var, String str3) {
        this.c = x77Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = am7Var;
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
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new uw6((x77) ov7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (am7) obj, (String) serializable, (byte) 4));
                break;
            default:
                rga rgaVar = (rga) ov7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                dga dgaVar = (dga) obj;
                boolean z = this.b;
                if (tL_error != null && yg4.r(tL_error.text)) {
                    int c = yg4.c(tL_error.text);
                    if (arrayList == null) {
                        if (dgaVar != null) {
                            if (!((c < 0 || (zArr = dgaVar.s) == null || c >= zArr.length) ? dgaVar.r : zArr[c])) {
                                if (c < 0) {
                                    dgaVar.r = true;
                                } else {
                                    boolean[] zArr2 = dgaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[dgaVar.x.size()];
                                        dgaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                bm.f3(new n85(rgaVar, tLObject2, c, dgaVar, arrayList2, z, (byte) 4));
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
                        rgaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, dgaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                bm.f3(new dfa(rgaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ n77(rga rgaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, dga dgaVar, boolean z) {
        this.c = rgaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = dgaVar;
        this.b = z;
    }
}
