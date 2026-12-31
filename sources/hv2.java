// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class hv2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hv2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                uv2 uv2Var = (uv2) obj;
                ArrayList arrayList = uv2Var.x;
                if (jxbVar == null) {
                    cid cidVar = (cid) tLObject;
                    int i = 0;
                    if (j == 0 || !(cidVar instanceof eid)) {
                        uv2Var.getUserConfig().h = cidVar.saved_count;
                        uv2Var.getUserConfig().u(false);
                        pm.h3(new jv2(uv2Var, cidVar.users, i, cidVar.contacts, (byte) 0));
                        break;
                    } else {
                        uv2Var.h = true;
                        if (!arrayList.isEmpty() && uv2Var.r) {
                            uv2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        uv2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        uv2Var.getUserConfig().u(false);
                        pm.h3(new yu2(uv2Var, (byte) 7));
                        if (n21.a) {
                            qe4.b("load contacts don't change");
                            break;
                        }
                    }
                }
                break;
            case 1:
                wd4 wd4Var = (wd4) obj;
                if (jxbVar != null) {
                    wd4Var.j(0, false);
                    break;
                } else if (tLObject instanceof Vector) {
                    wd4Var.B0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (wd4Var.p0 == null) {
                            wd4Var.p0 = new HashMap();
                        }
                        for (int i2 = 0; i2 < vector.objects.size(); i2++) {
                            cyb cybVar = (cyb) vector.objects.get(i2);
                            wd4Var.p0.put(Long.valueOf(cybVar.offset), cybVar);
                        }
                    }
                    HashMap hashMap = wd4Var.p0;
                    if (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) {
                        wd4Var.j(0, false);
                        break;
                    } else {
                        for (int i3 = 0; i3 < wd4Var.F0.size(); i3++) {
                            vd4 vd4Var = (vd4) wd4Var.F0.get(i3);
                            if (wd4Var.M != null || wd4Var.Z == vd4Var.e) {
                                wd4Var.F0.remove(i3);
                                if (!wd4Var.n(vd4Var, null)) {
                                    eud eudVar = vd4Var.f;
                                    if (eudVar != null) {
                                        eudVar.disableFree = false;
                                        eudVar.freeResources();
                                        break;
                                    } else {
                                        gud gudVar = vd4Var.g;
                                        if (gudVar != null) {
                                            gudVar.disableFree = false;
                                            gudVar.freeResources();
                                            break;
                                        } else {
                                            bud budVar = vd4Var.h;
                                            if (budVar != null) {
                                                budVar.disableFree = false;
                                                budVar.freeResources();
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 2:
                vg6 vg6Var = (vg6) obj;
                if (tLObject != null) {
                    pm.h3(new ag6((Object) vg6Var, (Object) tLObject, this.b, (byte) 0));
                    break;
                }
                break;
            case 3:
                ih6 ih6Var = (ih6) obj;
                if (jxbVar == null) {
                    pm.h3(new bf2((Object) ih6Var, this.b, (Object) tLObject, (byte) 1));
                    break;
                }
                break;
            case 4:
                pm.h3(new ag6(obj, this.b, (Object) tLObject, (byte) 26));
                break;
            case 5:
                pm.h3(new nx9(obj, (Object) tLObject, this.b, (byte) 0));
                break;
            case 6:
                t1a t1aVar = (t1a) obj;
                if (j != 0) {
                    t1aVar.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 7:
                hba hbaVar = (hba) obj;
                if (jxbVar == null) {
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                }
                if (j != 0) {
                    hbaVar.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 8:
                pm.h3(new nx9(obj, this.b, (Object) tLObject, (byte) 6));
                break;
            default:
                r5f r5fVar = (r5f) obj;
                r5fVar.getClass();
                pm.h3(new nx9((Object) r5fVar, this.b, (Object) tLObject, (byte) 12));
                break;
        }
    }
}
