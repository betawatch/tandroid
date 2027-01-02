// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class gp6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fq7 d;

    public /* synthetic */ gp6(fq7 fq7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = fq7Var;
        this.b = i;
        this.c = i2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        fq7 fq7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                pm.h3(new j01(fq7Var, this.b, (Object) bvbVar, (Object) tLObject, this.c, (byte) 2));
                break;
            case 1:
                rd7 rd7Var = (rd7) fq7Var;
                LongSparseIntArray longSparseIntArray = rd7Var.U0;
                int i = 0;
                if (bvbVar == null) {
                    ztd ztdVar = (ztd) tLObject;
                    if (ztdVar instanceof dud) {
                        pm.h3(new kq1((Object) rd7Var, (Object) ztdVar, this.b, this.c, (byte) 7));
                        break;
                    } else {
                        if (ztdVar instanceof cud) {
                            eud eudVar = ((cud) ztdVar).intermediate_state;
                            rd7Var.a1(eudVar.pts, eudVar.date, eudVar.qts, true);
                        }
                        xj6 xj6Var = new xj6();
                        xj6 xj6Var2 = new xj6();
                        for (int i2 = 0; i2 < ztdVar.users.size(); i2++) {
                            w8d w8dVar = ztdVar.users.get(i2);
                            xj6Var.k(w8dVar.id, w8dVar);
                        }
                        for (int i3 = 0; i3 < ztdVar.chats.size(); i3++) {
                            jlb jlbVar = ztdVar.chats.get(i3);
                            xj6Var2.k(jlbVar.id, jlbVar);
                        }
                        ArrayList arrayList = new ArrayList();
                        if (!ztdVar.other_updates.isEmpty()) {
                            while (i < ztdVar.other_updates.size()) {
                                e2d e2dVar = ztdVar.other_updates.get(i);
                                if (e2dVar instanceof z4d) {
                                    arrayList.add((z4d) e2dVar);
                                    ztdVar.other_updates.remove(i);
                                } else {
                                    if (rd7.Z1(e2dVar) == 2) {
                                        long W1 = rd7.W1(e2dVar);
                                        int i4 = longSparseIntArray.get(W1);
                                        if (i4 == 0 && (i4 = rd7Var.getMessagesStorage().Q(W1)) != 0) {
                                            longSparseIntArray.put(W1, i4);
                                        }
                                        if (i4 != 0 && rd7.X1(e2dVar) <= i4) {
                                            ztdVar.other_updates.remove(i);
                                        }
                                    }
                                    i++;
                                }
                                i--;
                                i++;
                            }
                        }
                        pm.h3(new tz6(rd7Var, ztdVar, (byte) 6));
                        rd7Var.getMessagesStorage().a.b(new xy4((Object) rd7Var, (Object) ztdVar, (Object) arrayList, (Object) xj6Var, (Object) xj6Var2, (byte) 23));
                        break;
                    }
                } else {
                    rd7Var.d2 = false;
                    rd7Var.getConnectionsManager().setIsUpdating(false);
                    xc4.b("received: isUpdating = false");
                    break;
                }
                break;
            default:
                pm.h3(new kea((yga) fq7Var, bvbVar, this.b, this.c, tLObject, (byte) 0));
                break;
        }
    }
}
