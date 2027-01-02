// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gc7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gc7(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        int i = 0;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj2;
                String str = (String) obj;
                if (dja.b(xfb.b, tLObject)) {
                    if (i21.a) {
                        xc4.b("account " + rd7Var.currentAccount + " registered for push, push type: " + i2);
                    }
                    rd7Var.getUserConfig().d = true;
                    yda.f = str;
                    yda.e = i2;
                    rd7Var.getUserConfig().u(false);
                }
                pm.h3(new i87(rd7Var, (byte) 6));
                break;
            case 1:
                jlb jlbVar = (jlb) obj2;
                xjf xjfVar = (xjf) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < vector.objects.size()) {
                        zoc zocVar = (zoc) vector.objects.get(i);
                        arrayList.add(zocVar);
                        String str2 = zocVar.store_product;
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
                    if (!isEmpty && cp0.j()) {
                        vj0.h().o(arrayList2, new po(arrayList, jlbVar, i3, xjfVar));
                        break;
                    } else {
                        pm.h3(new vo0(jlbVar, i3, arrayList, xjfVar, (byte) 1));
                        break;
                    }
                }
                break;
            case 2:
                pm.h3(new er6((e) obj2, tLObject, this.b, obj, (byte) 9));
                break;
            case 3:
                pm.h3(new h87((Object) tLObject, this.b, obj2, (Object) bvbVar, obj, (byte) 6));
                break;
            case 4:
                uw9 uw9Var = (uw9) obj2;
                uw9Var.getClass();
                pm.h3(new er6((z79) uw9Var, this.b, tLObject, (String) obj, (byte) 21));
                break;
            case 5:
                pm.h3(new wa4((int[]) obj2, i2));
                ((RequestDelegate) obj).run(tLObject, bvbVar);
                break;
            case 6:
                dc4 dc4Var = (dc4) obj2;
                cc4 cc4Var = (cc4) obj;
                dc4Var.y0 = false;
                if (!(tLObject instanceof Vector)) {
                    if (bvbVar != null) {
                        if (!bvbVar.text.equals("FILE_TOKEN_INVALID") && !bvbVar.text.equals("REQUEST_TOKEN_INVALID")) {
                            dc4Var.j(0, false);
                            break;
                        } else {
                            dc4Var.t0 = false;
                            dc4Var.e(cc4Var, false, false);
                            dc4Var.s(i2);
                            break;
                        }
                    }
                } else {
                    Vector vector2 = (Vector) tLObject;
                    if (!vector2.objects.isEmpty()) {
                        if (dc4Var.p0 == null) {
                            dc4Var.p0 = new HashMap();
                        }
                        while (i < vector2.objects.size()) {
                            uvb uvbVar = (uvb) vector2.objects.get(i);
                            dc4Var.p0.put(Long.valueOf(uvbVar.offset), uvbVar);
                            i++;
                        }
                    }
                    dc4Var.s(i2);
                    break;
                }
                break;
            case 7:
                pm.h3(new er6((e) obj2, tLObject, this.b, obj, (byte) 24));
                break;
            case 8:
                pm.h3(new er6((z79) obj2, this.b, tLObject, (String) obj, (byte) 28));
                break;
            case 9:
                ut6 ut6Var = (ut6) obj2;
                xjf xjfVar2 = (xjf) obj;
                boolean z = tLObject instanceof jpd;
                int i4 = this.b;
                if (!z) {
                    ut6Var.C1(i4, null, false, (int) (System.currentTimeMillis() / 1000), 0L, new xo0(xjfVar2, (byte) 8));
                    break;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add((jpd) tLObject);
                    ut6Var.C1(i4, arrayList3, false, (int) (System.currentTimeMillis() / 1000), ut6.t(arrayList3), new xo0(xjfVar2, (byte) 7));
                    break;
                }
            case 10:
                pm.h3(new g56(obj2, (Object) tLObject, this.b, obj, (byte) 11));
                break;
            case 11:
                pm.h3(new g56((Object) tLObject, this.b, obj2, obj, (byte) 13));
                break;
            case 12:
                pm.h3(new yba(obj2, this.b, (Object) tLObject, obj, (byte) 1));
                break;
            case 13:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$37(i2, (String) obj, tLObject, bvbVar);
                break;
            default:
                ((VoIPService) obj2).lambda$editCallMember$87(i2, (Runnable) obj, tLObject, bvbVar);
                break;
        }
    }

    public /* synthetic */ gc7(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
