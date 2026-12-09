// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class a77 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zu7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ a77(k77 k77Var, String str, boolean z, TLRPC.User user, String str2, ml7 ml7Var, String str3) {
        this.c = k77Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = ml7Var;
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
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new hw6((k77) zu7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (ml7) obj, (String) serializable, (byte) 4));
                break;
            default:
                qfa qfaVar = (qfa) zu7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                cfa cfaVar = (cfa) obj;
                boolean z = this.b;
                if (tL_error != null && ig4.r(tL_error.text)) {
                    int c = ig4.c(tL_error.text);
                    if (arrayList == null) {
                        if (cfaVar != null) {
                            if (!((c < 0 || (zArr = cfaVar.s) == null || c >= zArr.length) ? cfaVar.r : zArr[c])) {
                                if (c < 0) {
                                    cfaVar.r = true;
                                } else {
                                    boolean[] zArr2 = cfaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[cfaVar.x.size()];
                                        cfaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                bm.f3(new v75(qfaVar, tLObject2, c, cfaVar, arrayList2, z, (byte) 4));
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
                        qfaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, cfaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                bm.f3(new bea(qfaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ a77(qfa qfaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, cfa cfaVar, boolean z) {
        this.c = qfaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = cfaVar;
        this.b = z;
    }
}
