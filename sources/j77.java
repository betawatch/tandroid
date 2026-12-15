// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class j77 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ kv7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ j77(t77 t77Var, String str, boolean z, TLRPC.User user, String str2, wl7 wl7Var, String str3) {
        this.c = t77Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = wl7Var;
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
        kv7 kv7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new qw6((t77) kv7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (wl7) obj, (String) serializable, (byte) 4));
                break;
            default:
                nga ngaVar = (nga) kv7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                zfa zfaVar = (zfa) obj;
                boolean z = this.b;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    int c = vg4.c(tL_error.text);
                    if (arrayList == null) {
                        if (zfaVar != null) {
                            if (!((c < 0 || (zArr = zfaVar.s) == null || c >= zArr.length) ? zfaVar.r : zArr[c])) {
                                if (c < 0) {
                                    zfaVar.r = true;
                                } else {
                                    boolean[] zArr2 = zfaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[zfaVar.x.size()];
                                        zfaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                bm.f3(new k85(ngaVar, tLObject2, c, zfaVar, arrayList2, z, (byte) 4));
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
                        ngaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, zfaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                bm.f3(new zea(ngaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ j77(nga ngaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, zfa zfaVar, boolean z) {
        this.c = ngaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = zfaVar;
        this.b = z;
    }
}
