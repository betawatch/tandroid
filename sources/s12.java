// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s12 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s12(int i, lo2 lo2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = lo2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, bvb bvbVar) {
        n57 n57Var;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                pm.h3(new ce7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                pm.h3(new er6(obj, (Object) bvbVar, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                pm.h3(new er6(obj, (Object) bvbVar, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                pm.h3(new x65(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 4:
                pm.h3(new ft8(obj, (Object) tLObject, i, (byte) 13));
                break;
            case 5:
                bta btaVar = (bta) obj;
                if (tLObject instanceof und) {
                    und undVar = (und) tLObject;
                    for (int i2 = 0; i2 < undVar.messages.size(); i2++) {
                        a9c a9cVar = undVar.messages.get(i2);
                        if (a9cVar != null && a9cVar.id == i) {
                            b9c b9cVar = a9cVar.action;
                            if ((b9cVar instanceof ccc) || (b9cVar instanceof gcc)) {
                                n57Var = new n57(btaVar.a, a9cVar, false, false);
                                n57Var.b6();
                                if (n57Var == null) {
                                    pm.h3(new y9a((Object) btaVar, (Object) tLObject, (Object) n57Var, (byte) 15));
                                    break;
                                }
                            }
                        }
                    }
                }
                n57Var = null;
                if (n57Var == null) {
                }
                break;
            case 6:
                pm.h3(new ft8(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                pm.h3(new ft8((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                g3b g3bVar = (g3b) obj;
                if (tLObject instanceof ntd) {
                    ArrayList arrayList = new ArrayList();
                    ntd ntdVar = (ntd) tLObject;
                    for (int i3 = 0; i3 < ntdVar.stories.size(); i3++) {
                        arrayList.add(g3bVar.y(ntdVar.stories.get(i3)));
                    }
                    pm.h3(new yba(g3bVar, arrayList, ntdVar, i));
                    break;
                } else {
                    pm.h3(new d3b(g3bVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, bvbVar);
                break;
            default:
                pm.h3(new m0f(obj, i, (Object) tLObject, (byte) 12));
                break;
        }
    }

    public /* synthetic */ s12(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
