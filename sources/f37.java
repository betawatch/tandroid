// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f37 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kp7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ f37(p37 p37Var, String str, boolean z, TLRPC.User user, String str2, nh7 nh7Var, String str3) {
        this.c = p37Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = nh7Var;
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
        kp7 kp7Var = this.c;
        switch (b) {
            case 0:
                hm.c3(new ms6((p37) kp7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (nh7) obj, (String) serializable, (byte) 4));
                break;
            default:
                jaa jaaVar = (jaa) kp7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                v9a v9aVar = (v9a) obj;
                boolean z = this.b;
                if (tL_error != null && ae4.r(tL_error.text)) {
                    int c = ae4.c(tL_error.text);
                    if (arrayList == null) {
                        if (v9aVar != null) {
                            if (!((c < 0 || (zArr = v9aVar.s) == null || c >= zArr.length) ? v9aVar.r : zArr[c])) {
                                if (c < 0) {
                                    v9aVar.r = true;
                                } else {
                                    boolean[] zArr2 = v9aVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[v9aVar.x.size()];
                                        v9aVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                hm.c3(new j45((Object) jaaVar, tLObject2, c, (Object) v9aVar, (Object) arrayList2, z, (byte) 4));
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
                        jaaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, v9aVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                hm.c3(new v8a(jaaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ f37(jaa jaaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, v9a v9aVar, boolean z) {
        this.c = jaaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = v9aVar;
        this.b = z;
    }
}
