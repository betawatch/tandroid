// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class pf7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pf7(mk7 mk7Var, int i, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e6, code lost:
    
        if (r4.left != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00fb, code lost:
    
        r16 = r1;
        r1 = r7;
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f9, code lost:
    
        if (r4.migrated_to != null) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0154  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        boolean z;
        int size;
        int i2;
        bxb bxbVar;
        sp6 sp6Var;
        ArrayList arrayList;
        TLRPC.Message message;
        int i3;
        bxb bxbVar2;
        int i4;
        sp6 sp6Var2;
        sp6 sp6Var3;
        ArrayList arrayList2;
        byte b = this.a;
        int i5 = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                mk7 mk7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = mk7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = mk7Var2.U;
                Integer num = 0;
                if (tLObject != null) {
                    ofd ofdVar = (ofd) tLObject;
                    ArrayList arrayList3 = new ArrayList(ofdVar.dialogs);
                    mk7Var2.o(ofdVar.dialogs);
                    mk7Var2.v0(ofdVar);
                    zdd zddVar = new zdd();
                    zddVar.users.addAll(ofdVar.users);
                    zddVar.chats.addAll(ofdVar.chats);
                    zddVar.dialogs.addAll(ofdVar.dialogs);
                    zddVar.messages.addAll(ofdVar.messages);
                    sp6 sp6Var4 = new sp6();
                    sp6 sp6Var5 = new sp6();
                    sp6 sp6Var6 = new sp6();
                    for (int i6 = 0; i6 < ofdVar.users.size(); i6++) {
                        k2d k2dVar = ofdVar.users.get(i6);
                        sp6Var5.k(k2dVar.id, k2dVar);
                    }
                    for (int i7 = 0; i7 < ofdVar.chats.size(); i7++) {
                        bxb bxbVar3 = ofdVar.chats.get(i7);
                        sp6Var6.k(bxbVar3.id, bxbVar3);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int i8 = 0;
                    while (i8 < ofdVar.messages.size()) {
                        TLRPC.Message message2 = ofdVar.messages.get(i8);
                        ukc ukcVar = message2.peer_id;
                        Integer num2 = num;
                        long j = ukcVar.channel_id;
                        if (j != 0) {
                            bxb bxbVar4 = (bxb) sp6Var6.f(j);
                            if (bxbVar4 != null) {
                                break;
                            }
                            i4 = i8;
                            sp6Var2 = sp6Var5;
                            sp6 sp6Var7 = sp6Var6;
                            dc7 dc7Var = new dc7(mk7Var2.currentAccount, message2, sp6Var2, sp6Var7, false, false);
                            sp6Var3 = sp6Var7;
                            arrayList4.add(dc7Var);
                            long E0 = dc7.E0(dc7Var.k);
                            arrayList2 = (ArrayList) sp6Var4.f(E0);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(dc7Var);
                            sp6Var4.k(E0, arrayList2);
                        } else {
                            long j2 = ukcVar.chat_id;
                            if (j2 != 0) {
                                bxb bxbVar5 = (bxb) sp6Var6.f(j2);
                                if (bxbVar5 != null) {
                                    break;
                                }
                            }
                            i4 = i8;
                            sp6Var2 = sp6Var5;
                            sp6 sp6Var72 = sp6Var6;
                            dc7 dc7Var2 = new dc7(mk7Var2.currentAccount, message2, sp6Var2, sp6Var72, false, false);
                            sp6Var3 = sp6Var72;
                            arrayList4.add(dc7Var2);
                            long E02 = dc7.E0(dc7Var2.k);
                            arrayList2 = (ArrayList) sp6Var4.f(E02);
                            if (arrayList2 == null) {
                            }
                            arrayList2.add(dc7Var2);
                            sp6Var4.k(E02, arrayList2);
                        }
                        i8 = i4 + 1;
                        sp6Var6 = sp6Var3;
                        sp6Var5 = sp6Var2;
                        num = num2;
                    }
                    Integer num3 = num;
                    sp6 sp6Var8 = sp6Var6;
                    boolean z2 = true;
                    if (!arrayList3.isEmpty()) {
                        i = 0;
                        if (arrayList3.get(0) instanceof s0c) {
                            z = 1;
                            size = arrayList3.size();
                            i2 = i;
                            while (i2 < size) {
                                g0c g0cVar = (g0c) arrayList3.get(i2);
                                g0cVar.pinned = z2;
                                gj3.w(g0cVar);
                                boolean x = gj3.x(g0cVar);
                                long j3 = g0cVar.id;
                                if (!x ? !gj3.y(j3) || (bxbVar = (bxb) sp6Var8.f(-g0cVar.id)) == null || bxbVar.migrated_to == null : (bxbVar2 = (bxb) sp6Var8.f(-j3)) == null || !bxbVar2.left) {
                                    if (g0cVar.last_message_date != 0 || (arrayList = (ArrayList) sp6Var4.f(g0cVar.id)) == null) {
                                        sp6Var = sp6Var8;
                                    } else {
                                        sp6Var = sp6Var8;
                                        int i9 = TLObject.FLAG_31;
                                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                            dc7 dc7Var3 = (dc7) arrayList.get(i10);
                                            if (dc7Var3 != null && (message = dc7Var3.k) != null && (i3 = message.date) > i9) {
                                                i9 = i3;
                                            }
                                        }
                                        if (i9 > Integer.MIN_VALUE) {
                                            g0cVar.last_message_date = i9;
                                        }
                                    }
                                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(g0cVar.id));
                                    if (num4 == null) {
                                        num4 = num3;
                                    }
                                    concurrentHashMap2.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num4.intValue(), g0cVar.read_inbox_max_id)));
                                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(g0cVar.id));
                                    if (num5 == null) {
                                        num5 = num3;
                                    }
                                    concurrentHashMap.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num5.intValue(), g0cVar.read_outbox_max_id)));
                                } else {
                                    sp6Var = sp6Var8;
                                }
                                i2++;
                                sp6Var8 = sp6Var;
                                z2 = true;
                            }
                            mk7Var2.getMessagesStorage().a.b(new kg7(mk7Var2, this.c, arrayList3, z, ofdVar, sp6Var4, zddVar, (byte) 0));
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
                    mk7Var2.getMessagesStorage().a.b(new kg7(mk7Var2, this.c, arrayList3, z, ofdVar, sp6Var4, zddVar, (byte) 0));
                }
                break;
            case 1:
                nm.h3(new nb5((Object) mk7Var, (Object) tLObject, i5, (byte) 12));
                break;
            default:
                if (tL_error == null) {
                    mk7Var.getMessagesStorage().a.b(new nb5((Object) mk7Var, tLObject, i5, (byte) 13));
                    break;
                } else {
                    nm.h3(new ei7(mk7Var, (byte) 7));
                    break;
                }
        }
    }
}
