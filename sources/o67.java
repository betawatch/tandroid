// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class o67 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ nu7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ o67(y67 y67Var, String str, boolean z, TLRPC.User user, String str2, zk7 zk7Var, String str3) {
        this.c = y67Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = zk7Var;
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
        nu7 nu7Var = this.c;
        switch (b) {
            case 0:
                am.f3(new vv6((y67) nu7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (zk7) obj, (String) serializable, (byte) 4));
                break;
            default:
                ifa ifaVar = (ifa) nu7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                uea ueaVar = (uea) obj;
                boolean z = this.b;
                if (tL_error != null && hg4.r(tL_error.text)) {
                    int c = hg4.c(tL_error.text);
                    if (arrayList == null) {
                        if (ueaVar != null) {
                            if (!((c < 0 || (zArr = ueaVar.s) == null || c >= zArr.length) ? ueaVar.r : zArr[c])) {
                                if (c < 0) {
                                    ueaVar.r = true;
                                } else {
                                    boolean[] zArr2 = ueaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[ueaVar.x.size()];
                                        ueaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                am.f3(new u75(ifaVar, tLObject2, c, ueaVar, arrayList2, z, (byte) 4));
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
                        ifaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, ueaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                am.f3(new uda(ifaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ o67(ifa ifaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, uea ueaVar, boolean z) {
        this.c = ifaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = ueaVar;
        this.b = z;
    }
}
