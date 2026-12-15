// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class p77 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ qv7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ p77(z77 z77Var, String str, boolean z, TLRPC.User user, String str2, cm7 cm7Var, String str3) {
        this.c = z77Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = cm7Var;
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
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                bm.f3(new ww6((z77) qv7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (cm7) obj, (String) serializable, (byte) 4));
                break;
            default:
                tga tgaVar = (tga) qv7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                fga fgaVar = (fga) obj;
                boolean z = this.b;
                if (tL_error != null && yg4.r(tL_error.text)) {
                    int c = yg4.c(tL_error.text);
                    if (arrayList == null) {
                        if (fgaVar != null) {
                            if (!((c < 0 || (zArr = fgaVar.s) == null || c >= zArr.length) ? fgaVar.r : zArr[c])) {
                                if (c < 0) {
                                    fgaVar.r = true;
                                } else {
                                    boolean[] zArr2 = fgaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[fgaVar.x.size()];
                                        fgaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                bm.f3(new p85(tgaVar, tLObject2, c, fgaVar, arrayList2, z, (byte) 4));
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
                        tgaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, fgaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                bm.f3(new ffa(tgaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ p77(tga tgaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, fga fgaVar, boolean z) {
        this.c = tgaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = fgaVar;
        this.b = z;
    }
}
