// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n37 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hq7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ n37(x37 x37Var, String str, boolean z, TLRPC.User user, String str2, uh7 uh7Var, String str3) {
        this.c = x37Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = uh7Var;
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
        hq7 hq7Var = this.c;
        switch (b) {
            case 0:
                hl.d3(new us6((x37) hq7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (uh7) obj, (String) serializable, (byte) 4));
                break;
            default:
                kba kbaVar = (kba) hq7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                vaa vaaVar = (vaa) obj;
                boolean z = this.b;
                if (tL_error != null && zd4.r(tL_error.text)) {
                    int c = zd4.c(tL_error.text);
                    if (arrayList == null) {
                        if (vaaVar != null) {
                            if (!((c < 0 || (zArr = vaaVar.s) == null || c >= zArr.length) ? vaaVar.r : zArr[c])) {
                                if (c < 0) {
                                    vaaVar.r = true;
                                } else {
                                    boolean[] zArr2 = vaaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[vaaVar.x.size()];
                                        vaaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                hl.d3(new i45((Object) kbaVar, tLObject2, c, (Object) vaaVar, (Object) arrayList2, z, (byte) 4));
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
                        kbaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, vaaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                hl.d3(new v9a(kbaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ n37(kba kbaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, vaa vaaVar, boolean z) {
        this.c = kbaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = vaaVar;
        this.b = z;
    }
}
