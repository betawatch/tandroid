// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l27 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ap7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ l27(v27 v27Var, String str, boolean z, TLRPC.User user, String str2, rg7 rg7Var, String str3) {
        this.c = v27Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = rg7Var;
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
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                gl.d3(new rr6((v27) ap7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (rg7) obj, (String) serializable, (byte) 4));
                break;
            default:
                eaa eaaVar = (eaa) ap7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                p9a p9aVar = (p9a) obj;
                boolean z = this.b;
                if (tL_error != null && td4.r(tL_error.text)) {
                    int c = td4.c(tL_error.text);
                    if (arrayList == null) {
                        if (p9aVar != null) {
                            if (!((c < 0 || (zArr = p9aVar.s) == null || c >= zArr.length) ? p9aVar.r : zArr[c])) {
                                if (c < 0) {
                                    p9aVar.r = true;
                                } else {
                                    boolean[] zArr2 = p9aVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[p9aVar.x.size()];
                                        p9aVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                gl.d3(new n35((Object) eaaVar, tLObject2, c, (Object) p9aVar, (Object) arrayList2, z, (byte) 4));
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
                        eaaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, p9aVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                gl.d3(new o8a(eaaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ l27(eaa eaaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, p9a p9aVar, boolean z) {
        this.c = eaaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = p9aVar;
        this.b = z;
    }
}
