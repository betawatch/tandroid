// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m47 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jr7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ m47(w47 w47Var, String str, boolean z, TLRPC.User user, String str2, vi7 vi7Var, String str3) {
        this.c = w47Var;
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
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new st6((w47) jr7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (vi7) obj, (String) serializable, (byte) 4));
                break;
            default:
                nca ncaVar = (nca) jr7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                yba ybaVar = (yba) obj;
                boolean z = this.b;
                if (tL_error != null && ve4.r(tL_error.text)) {
                    int c = ve4.c(tL_error.text);
                    if (arrayList == null) {
                        if (ybaVar != null) {
                            if (!((c < 0 || (zArr = ybaVar.s) == null || c >= zArr.length) ? ybaVar.r : zArr[c])) {
                                if (c < 0) {
                                    ybaVar.r = true;
                                } else {
                                    boolean[] zArr2 = ybaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[ybaVar.x.size()];
                                        ybaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                gl.d3(new g55((Object) ncaVar, tLObject2, c, (Object) ybaVar, (Object) arrayList2, z, (byte) 4));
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
                        ncaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, ybaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                gl.d3(new yaa(ncaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ m47(nca ncaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, yba ybaVar, boolean z) {
        this.c = ncaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = ybaVar;
        this.b = z;
    }
}
