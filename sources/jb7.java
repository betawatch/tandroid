// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class jb7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jb7(gg7 gg7Var, int i, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e4, code lost:
    
        if (r3.left != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f9, code lost:
    
        r17 = r1;
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f7, code lost:
    
        if (r3.migrated_to != null) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        boolean z;
        int size;
        int i2;
        iqb iqbVar;
        bm6 bm6Var;
        ConcurrentHashMap concurrentHashMap;
        Integer num;
        ArrayList arrayList;
        fac facVar;
        int i3;
        iqb iqbVar2;
        bm6 bm6Var2;
        bm6 bm6Var3;
        ArrayList arrayList2;
        byte b = this.a;
        int i4 = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7 gg7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap2 = gg7Var2.V;
                ConcurrentHashMap concurrentHashMap3 = gg7Var2.U;
                Integer num2 = 0;
                if (tLObject != null) {
                    ynd yndVar = (ynd) tLObject;
                    ArrayList arrayList3 = new ArrayList(yndVar.dialogs);
                    gg7Var2.o(yndVar.dialogs);
                    gg7Var2.v0(yndVar);
                    gmd gmdVar = new gmd();
                    gmdVar.users.addAll(yndVar.users);
                    gmdVar.chats.addAll(yndVar.chats);
                    gmdVar.dialogs.addAll(yndVar.dialogs);
                    gmdVar.messages.addAll(yndVar.messages);
                    bm6 bm6Var4 = new bm6();
                    bm6 bm6Var5 = new bm6();
                    bm6 bm6Var6 = new bm6();
                    for (int i5 = 0; i5 < yndVar.users.size(); i5++) {
                        s8d s8dVar = yndVar.users.get(i5);
                        bm6Var5.k(s8dVar.id, s8dVar);
                    }
                    for (int i6 = 0; i6 < yndVar.chats.size(); i6++) {
                        iqb iqbVar3 = yndVar.chats.get(i6);
                        bm6Var6.k(iqbVar3.id, iqbVar3);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int i7 = 0;
                    while (i7 < yndVar.messages.size()) {
                        fac facVar2 = yndVar.messages.get(i7);
                        bnc bncVar = facVar2.peer_id;
                        ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
                        long j = bncVar.channel_id;
                        if (j != 0) {
                            iqb iqbVar4 = (iqb) bm6Var6.f(j);
                            if (iqbVar4 != null) {
                                break;
                            }
                            bm6Var2 = bm6Var5;
                            bm6 bm6Var7 = bm6Var6;
                            z77 z77Var = new z77(gg7Var2.currentAccount, facVar2, bm6Var2, bm6Var7, false, false);
                            bm6Var3 = bm6Var7;
                            arrayList4.add(z77Var);
                            long E0 = z77.E0(z77Var.k);
                            arrayList2 = (ArrayList) bm6Var4.f(E0);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(z77Var);
                            bm6Var4.k(E0, arrayList2);
                        } else {
                            long j2 = bncVar.chat_id;
                            if (j2 != 0) {
                                iqb iqbVar5 = (iqb) bm6Var6.f(j2);
                                if (iqbVar5 != null) {
                                    break;
                                }
                            }
                            bm6Var2 = bm6Var5;
                            bm6 bm6Var72 = bm6Var6;
                            z77 z77Var2 = new z77(gg7Var2.currentAccount, facVar2, bm6Var2, bm6Var72, false, false);
                            bm6Var3 = bm6Var72;
                            arrayList4.add(z77Var2);
                            long E02 = z77.E0(z77Var2.k);
                            arrayList2 = (ArrayList) bm6Var4.f(E02);
                            if (arrayList2 == null) {
                            }
                            arrayList2.add(z77Var2);
                            bm6Var4.k(E02, arrayList2);
                        }
                        i7++;
                        concurrentHashMap3 = concurrentHashMap4;
                        bm6Var6 = bm6Var3;
                        bm6Var5 = bm6Var2;
                    }
                    ConcurrentHashMap concurrentHashMap5 = concurrentHashMap3;
                    bm6 bm6Var8 = bm6Var6;
                    boolean z2 = true;
                    if (!arrayList3.isEmpty()) {
                        i = 0;
                        if (arrayList3.get(0) instanceof gvb) {
                            z = 1;
                            size = arrayList3.size();
                            i2 = i;
                            while (i2 < size) {
                                qub qubVar = (qub) arrayList3.get(i2);
                                qubVar.pinned = z2;
                                nth.w(qubVar);
                                boolean x = nth.x(qubVar);
                                long j3 = qubVar.id;
                                if (!x ? !nth.y(j3) || (iqbVar = (iqb) bm6Var8.f(-qubVar.id)) == null || iqbVar.migrated_to == null : (iqbVar2 = (iqb) bm6Var8.f(-j3)) == null || !iqbVar2.left) {
                                    if (qubVar.last_message_date != 0 || (arrayList = (ArrayList) bm6Var4.f(qubVar.id)) == null) {
                                        bm6Var = bm6Var8;
                                    } else {
                                        bm6Var = bm6Var8;
                                        int i8 = TLObject.FLAG_31;
                                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                                            z77 z77Var3 = (z77) arrayList.get(i9);
                                            if (z77Var3 != null && (facVar = z77Var3.k) != null && (i3 = facVar.date) > i8) {
                                                i8 = i3;
                                            }
                                        }
                                        if (i8 > Integer.MIN_VALUE) {
                                            qubVar.last_message_date = i8;
                                        }
                                    }
                                    concurrentHashMap = concurrentHashMap5;
                                    Integer num3 = (Integer) concurrentHashMap.get(Long.valueOf(qubVar.id));
                                    num = num2;
                                    if (num3 == null) {
                                        num3 = num;
                                    }
                                    concurrentHashMap.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num3.intValue(), qubVar.read_inbox_max_id)));
                                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(qubVar.id));
                                    if (num4 == null) {
                                        num4 = num;
                                    }
                                    concurrentHashMap2.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num4.intValue(), qubVar.read_outbox_max_id)));
                                } else {
                                    concurrentHashMap = concurrentHashMap5;
                                    bm6Var = bm6Var8;
                                    num = num2;
                                }
                                i2++;
                                num2 = num;
                                concurrentHashMap5 = concurrentHashMap;
                                bm6Var8 = bm6Var;
                                z2 = true;
                            }
                            gg7Var2.getMessagesStorage().a.b(new yb7(gg7Var2, this.c, arrayList3, z, yndVar, bm6Var4, gmdVar, (byte) 0));
                            break;
                        }
                    } else {
                        i = 0;
                    }
                    z = i;
                    size = arrayList3.size();
                    i2 = i;
                    while (i2 < size) {
                    }
                    gg7Var2.getMessagesStorage().a.b(new yb7(gg7Var2, this.c, arrayList3, z, yndVar, bm6Var4, gmdVar, (byte) 0));
                }
                break;
            case 1:
                pm.h3(new t85((Object) gg7Var, (Object) tLObject, i4, (byte) 12));
                break;
            default:
                if (jxbVar == null) {
                    gg7Var.getMessagesStorage().a.b(new t85((Object) gg7Var, tLObject, i4, (byte) 13));
                    break;
                } else {
                    pm.h3(new je7(gg7Var, (byte) 0));
                    break;
                }
        }
    }
}
