// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f22 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f22(int i, hp2 hp2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = hp2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, jxb jxbVar) {
        z77 z77Var;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                pm.h3(new rg7(obj, (Object) tLObject, i, (byte) 14));
                break;
            case 1:
                pm.h3(new jt6(obj, (Object) jxbVar, (Object) tLObject, this.b, (byte) 17));
                break;
            case 2:
                pm.h3(new jt6(obj, (Object) jxbVar, (Object) tLObject, this.b, (byte) 0));
                break;
            case 3:
                pm.h3(new t85(obj, (Object) tLObject, i, (byte) 11));
                break;
            case 4:
                pm.h3(new lw8(obj, (Object) tLObject, i, (byte) 13));
                break;
            case 5:
                zxa zxaVar = (zxa) obj;
                if (tLObject instanceof pnd) {
                    pnd pndVar = (pnd) tLObject;
                    for (int i2 = 0; i2 < pndVar.messages.size(); i2++) {
                        fac facVar = pndVar.messages.get(i2);
                        if (facVar != null && facVar.id == i) {
                            gac gacVar = facVar.action;
                            if ((gacVar instanceof hdc) || (gacVar instanceof ldc)) {
                                z77Var = new z77(zxaVar.a, facVar, false, false);
                                z77Var.b6();
                                if (z77Var == null) {
                                    pm.h3(new lea((Object) zxaVar, (Object) tLObject, (Object) z77Var, (byte) 16));
                                    break;
                                }
                            }
                        }
                    }
                }
                z77Var = null;
                if (z77Var == null) {
                }
                break;
            case 6:
                pm.h3(new lw8(obj, i, (Object) tLObject, (byte) 17));
                break;
            case 7:
                pm.h3(new lw8((Object) tLObject, i, obj, (byte) 22));
                break;
            case 8:
                l8b l8bVar = (l8b) obj;
                if (tLObject instanceof itd) {
                    ArrayList arrayList = new ArrayList();
                    itd itdVar = (itd) tLObject;
                    for (int i3 = 0; i3 < itdVar.stories.size(); i3++) {
                        arrayList.add(l8bVar.y(itdVar.stories.get(i3)));
                    }
                    pm.h3(new mga(l8bVar, arrayList, itdVar, i));
                    break;
                } else {
                    pm.h3(new i8b(l8bVar, (byte) 0));
                    break;
                }
            case 9:
                ((VoIPService) obj).lambda$startScreenCapture$63(i, tLObject, jxbVar);
                break;
            default:
                pm.h3(new i0f(obj, i, (Object) tLObject, (byte) 12));
                break;
        }
    }

    public /* synthetic */ f22(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
