// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f57 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ as7 c;
    public final /* synthetic */ Serializable d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ f57(p57 p57Var, String str, boolean z, TLRPC.User user, String str2, pj7 pj7Var, String str3) {
        this.c = p57Var;
        this.d = str;
        this.b = z;
        this.g = user;
        this.e = str2;
        this.h = pj7Var;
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
        as7 as7Var = this.c;
        switch (b) {
            case 0:
                ol.d3(new lu6((p57) as7Var, (String) serializable2, this.b, tLObject, (TLRPC.User) obj2, (String) obj3, (pj7) obj, (String) serializable, (byte) 4));
                break;
            default:
                dda ddaVar = (dda) as7Var;
                ArrayList arrayList = (ArrayList) serializable2;
                TLObject tLObject2 = (TLObject) obj3;
                ArrayList arrayList2 = (ArrayList) serializable;
                ArrayList arrayList3 = (ArrayList) obj2;
                pca pcaVar = (pca) obj;
                boolean z = this.b;
                if (tL_error != null && qf4.r(tL_error.text)) {
                    int c = qf4.c(tL_error.text);
                    if (arrayList == null) {
                        if (pcaVar != null) {
                            if (!((c < 0 || (zArr = pcaVar.s) == null || c >= zArr.length) ? pcaVar.r : zArr[c])) {
                                if (c < 0) {
                                    pcaVar.r = true;
                                } else {
                                    boolean[] zArr2 = pcaVar.s;
                                    if (zArr2 == null) {
                                        zArr2 = new boolean[pcaVar.x.size()];
                                        pcaVar.s = zArr2;
                                    }
                                    zArr2[c] = true;
                                }
                                ol.d3(new a65((Object) ddaVar, tLObject2, c, (Object) pcaVar, (Object) arrayList2, z, (byte) 4));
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
                        ddaVar.getFileRefController().u(new Object[]{tLObject2, arrayList2, arrayList3, arrayList4, pcaVar, Boolean.valueOf(z)}, arrayList4);
                        break;
                    }
                }
                ol.d3(new oba(ddaVar, tL_error, tLObject, z, arrayList2, arrayList3, tLObject2));
                break;
        }
    }

    public /* synthetic */ f57(dda ddaVar, ArrayList arrayList, TLObject tLObject, ArrayList arrayList2, ArrayList arrayList3, pca pcaVar, boolean z) {
        this.c = ddaVar;
        this.d = arrayList;
        this.e = tLObject;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = pcaVar;
        this.b = z;
    }
}
