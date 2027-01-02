// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ju2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ju2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                wu2 wu2Var = (wu2) obj;
                ArrayList arrayList = wu2Var.x;
                if (bvbVar == null) {
                    gid gidVar = (gid) tLObject;
                    int i = 0;
                    if (j == 0 || !(gidVar instanceof iid)) {
                        wu2Var.getUserConfig().h = gidVar.saved_count;
                        wu2Var.getUserConfig().u(false);
                        pm.h3(new lu2(wu2Var, gidVar.users, i, gidVar.contacts, (byte) 0));
                        break;
                    } else {
                        wu2Var.h = true;
                        if (!arrayList.isEmpty() && wu2Var.r) {
                            wu2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        wu2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        wu2Var.getUserConfig().u(false);
                        pm.h3(new au2(wu2Var, (byte) 7));
                        if (i21.a) {
                            xc4.b("load contacts don't change");
                            break;
                        }
                    }
                }
                break;
            case 1:
                dc4 dc4Var = (dc4) obj;
                if (bvbVar != null) {
                    dc4Var.j(0, false);
                    break;
                } else if (tLObject instanceof Vector) {
                    dc4Var.B0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (dc4Var.p0 == null) {
                            dc4Var.p0 = new HashMap();
                        }
                        for (int i2 = 0; i2 < vector.objects.size(); i2++) {
                            uvb uvbVar = (uvb) vector.objects.get(i2);
                            dc4Var.p0.put(Long.valueOf(uvbVar.offset), uvbVar);
                        }
                    }
                    HashMap hashMap = dc4Var.p0;
                    if (hashMap == null || !hashMap.containsKey(Long.valueOf(j))) {
                        dc4Var.j(0, false);
                        break;
                    } else {
                        for (int i3 = 0; i3 < dc4Var.F0.size(); i3++) {
                            cc4 cc4Var = (cc4) dc4Var.F0.get(i3);
                            if (dc4Var.M != null || dc4Var.Z == cc4Var.e) {
                                dc4Var.F0.remove(i3);
                                if (!dc4Var.n(cc4Var, null)) {
                                    jud judVar = cc4Var.f;
                                    if (judVar != null) {
                                        judVar.disableFree = false;
                                        judVar.freeResources();
                                        break;
                                    } else {
                                        lud ludVar = cc4Var.g;
                                        if (ludVar != null) {
                                            ludVar.disableFree = false;
                                            ludVar.freeResources();
                                            break;
                                        } else {
                                            gud gudVar = cc4Var.h;
                                            if (gudVar != null) {
                                                gudVar.disableFree = false;
                                                gudVar.freeResources();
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
                qe6 qe6Var = (qe6) obj;
                if (tLObject != null) {
                    pm.h3(new vd6((Object) qe6Var, (Object) tLObject, this.b, (byte) 0));
                    break;
                }
                break;
            case 3:
                df6 df6Var = (df6) obj;
                if (bvbVar == null) {
                    pm.h3(new ge2((Object) df6Var, this.b, (Object) tLObject, (byte) 1));
                    break;
                }
                break;
            case 4:
                pm.h3(new vd6(obj, this.b, (Object) tLObject, (byte) 26));
                break;
            case 5:
                pm.h3(new ft9(obj, (Object) tLObject, this.b, (byte) 0));
                break;
            case 6:
                jx9 jx9Var = (jx9) obj;
                if (j != 0) {
                    jx9Var.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 7:
                u6a u6aVar = (u6a) obj;
                if (bvbVar == null) {
                    u6aVar.getMessagesController().d4((k8d) tLObject, false);
                }
                if (j != 0) {
                    u6aVar.getMessagesStorage().w1(j);
                    break;
                }
                break;
            case 8:
                pm.h3(new ft9(obj, this.b, (Object) tLObject, (byte) 6));
                break;
            default:
                t5f t5fVar = (t5f) obj;
                t5fVar.getClass();
                pm.h3(new ft9((Object) t5fVar, this.b, (Object) tLObject, (byte) 12));
                break;
        }
    }
}
