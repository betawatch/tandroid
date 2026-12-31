// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ue7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ue7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        int i = 0;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj2;
                String str = (String) obj;
                if (loa.d(flb.b, tLObject)) {
                    if (n21.a) {
                        qe4.b("account " + gg7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    gg7Var.getUserConfig().d = true;
                    oia.f = str;
                    oia.e = i2;
                    gg7Var.getUserConfig().u(false);
                }
                pm.h3(new xa7(gg7Var, (byte) 6));
                break;
            case 1:
                iqb iqbVar = (iqb) obj2;
                yjf yjfVar = (yjf) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        qpc qpcVar = (qpc) vector.objects.get(i);
                        arrayList.add(qpcVar);
                        String str2 = qpcVar.store_product;
                        if (str2 != null) {
                            k5 k5Var = new k5();
                            k5Var.b = "inapp";
                            k5Var.a = str2;
                            arrayList2.add(k5Var.a());
                        }
                        i++;
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    int i3 = this.b;
                    if (!isEmpty && fp0.j()) {
                        wj0.h().o(arrayList2, new po(arrayList, iqbVar, i3, yjfVar));
                        break;
                    } else {
                        pm.h3(new yo0(iqbVar, i3, arrayList, yjfVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                pm.h3(new jt6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                pm.h3(new ua7((Object) tLObject, this.b, obj2, (Object) jxbVar, obj, (byte) 6));
                break;
            case 4:
                in3 in3Var = (in3) obj2;
                in3Var.getClass();
                pm.h3(new jt6((qb9) in3Var, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                pm.h3(new pc4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, jxbVar);
                break;
            case 6:
                wd4 wd4Var = (wd4) obj2;
                vd4 vd4Var = (vd4) obj;
                wd4Var.y0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (jxbVar != null) {
                        if (!jxbVar.text.equals("FILE_TOKEN_INVALID") && !jxbVar.text.equals("REQUEST_TOKEN_INVALID")) {
                            wd4Var.j(0, false);
                            break;
                        } else {
                            wd4Var.t0 = false;
                            wd4Var.e(vd4Var, false, false);
                            wd4Var.s(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (wd4Var.p0 == null) {
                            wd4Var.p0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            cyb cybVar = (cyb) vector2.objects.get(i);
                            wd4Var.p0.put(Long.valueOf(cybVar.offset), cybVar);
                            i++;
                        }
                    }
                    wd4Var.s(i2);
                    break;
                }
                break;
            case 7:
                pm.h3(new jt6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                pm.h3(new jt6((qb9) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                cw6 cw6Var = (cw6) obj2;
                yjf yjfVar2 = (yjf) obj;
                boolean z = tLObject instanceof dpd;
                int i4 = this.b;
                if (!z) {
                    cw6Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new ap0(yjfVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((dpd) tLObject);
                    cw6Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), cw6.t(arrayList3), new ap0(yjfVar2, (byte) 7));
                    break;
                }
            case 10:
                pm.h3(new l76(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                pm.h3(new l76((Object) tLObject, this.b, obj2, obj, (byte) 13));
                break;
            case 12:
                pm.h3(new mga(obj2, this.b, (Object) tLObject, obj, (byte) 1));
                break;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, jxbVar);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, jxbVar);
                break;
        }
    }

    public /* synthetic */ ue7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
