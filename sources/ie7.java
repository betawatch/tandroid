// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ie7(gj7 gj7Var, int i, byte b) {
        this.a = b;
        this.b = gj7Var;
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
        tub tubVar;
        xo6 xo6Var;
        ArrayList arrayList;
        TLRPC.Message message;
        int i3;
        tub tubVar2;
        int i4;
        xo6 xo6Var2;
        xo6 xo6Var3;
        ArrayList arrayList2;
        byte b = this.a;
        int i5 = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                gj7 gj7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = gj7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = gj7Var2.U;
                Integer num = 0;
                if (tLObject != null) {
                    vcd vcdVar = (vcd) tLObject;
                    ArrayList arrayList3 = new ArrayList(vcdVar.dialogs);
                    gj7Var2.o(vcdVar.dialogs);
                    gj7Var2.v0(vcdVar);
                    fbd fbdVar = new fbd();
                    fbdVar.users.addAll(vcdVar.users);
                    fbdVar.chats.addAll(vcdVar.chats);
                    fbdVar.dialogs.addAll(vcdVar.dialogs);
                    fbdVar.messages.addAll(vcdVar.messages);
                    xo6 xo6Var4 = new xo6();
                    xo6 xo6Var5 = new xo6();
                    xo6 xo6Var6 = new xo6();
                    for (int i6 = 0; i6 < vcdVar.users.size(); i6++) {
                        qzc qzcVar = vcdVar.users.get(i6);
                        xo6Var5.k(qzcVar.id, qzcVar);
                    }
                    for (int i7 = 0; i7 < vcdVar.chats.size(); i7++) {
                        tub tubVar3 = vcdVar.chats.get(i7);
                        xo6Var6.k(tubVar3.id, tubVar3);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int i8 = 0;
                    while (i8 < vcdVar.messages.size()) {
                        TLRPC.Message message2 = vcdVar.messages.get(i8);
                        cic cicVar = message2.peer_id;
                        Integer num2 = num;
                        long j = cicVar.channel_id;
                        if (j != 0) {
                            tub tubVar4 = (tub) xo6Var6.f(j);
                            if (tubVar4 != null) {
                                break;
                            }
                            i4 = i8;
                            xo6Var2 = xo6Var5;
                            xo6 xo6Var7 = xo6Var6;
                            xa7 xa7Var = new xa7(gj7Var2.currentAccount, message2, xo6Var2, xo6Var7, false, false);
                            xo6Var3 = xo6Var7;
                            arrayList4.add(xa7Var);
                            long E0 = xa7.E0(xa7Var.k);
                            arrayList2 = (ArrayList) xo6Var4.f(E0);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(xa7Var);
                            xo6Var4.k(E0, arrayList2);
                        } else {
                            long j2 = cicVar.chat_id;
                            if (j2 != 0) {
                                tub tubVar5 = (tub) xo6Var6.f(j2);
                                if (tubVar5 != null) {
                                    break;
                                }
                            }
                            i4 = i8;
                            xo6Var2 = xo6Var5;
                            xo6 xo6Var72 = xo6Var6;
                            xa7 xa7Var2 = new xa7(gj7Var2.currentAccount, message2, xo6Var2, xo6Var72, false, false);
                            xo6Var3 = xo6Var72;
                            arrayList4.add(xa7Var2);
                            long E02 = xa7.E0(xa7Var2.k);
                            arrayList2 = (ArrayList) xo6Var4.f(E02);
                            if (arrayList2 == null) {
                            }
                            arrayList2.add(xa7Var2);
                            xo6Var4.k(E02, arrayList2);
                        }
                        i8 = i4 + 1;
                        xo6Var6 = xo6Var3;
                        xo6Var5 = xo6Var2;
                        num = num2;
                    }
                    Integer num3 = num;
                    xo6 xo6Var8 = xo6Var6;
                    boolean z2 = true;
                    if (!arrayList3.isEmpty()) {
                        i = 0;
                        if (arrayList3.get(0) instanceof kyb) {
                            z = 1;
                            size = arrayList3.size();
                            i2 = i;
                            while (i2 < size) {
                                yxb yxbVar = (yxb) arrayList3.get(i2);
                                yxbVar.pinned = z2;
                                fj3.w(yxbVar);
                                boolean x = fj3.x(yxbVar);
                                long j3 = yxbVar.id;
                                if (!x ? !fj3.y(j3) || (tubVar = (tub) xo6Var8.f(-yxbVar.id)) == null || tubVar.migrated_to == null : (tubVar2 = (tub) xo6Var8.f(-j3)) == null || !tubVar2.left) {
                                    if (yxbVar.last_message_date != 0 || (arrayList = (ArrayList) xo6Var4.f(yxbVar.id)) == null) {
                                        xo6Var = xo6Var8;
                                    } else {
                                        xo6Var = xo6Var8;
                                        int i9 = TLObject.FLAG_31;
                                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                            xa7 xa7Var3 = (xa7) arrayList.get(i10);
                                            if (xa7Var3 != null && (message = xa7Var3.k) != null && (i3 = message.date) > i9) {
                                                i9 = i3;
                                            }
                                        }
                                        if (i9 > Integer.MIN_VALUE) {
                                            yxbVar.last_message_date = i9;
                                        }
                                    }
                                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(yxbVar.id));
                                    if (num4 == null) {
                                        num4 = num3;
                                    }
                                    concurrentHashMap2.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num4.intValue(), yxbVar.read_inbox_max_id)));
                                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(yxbVar.id));
                                    if (num5 == null) {
                                        num5 = num3;
                                    }
                                    concurrentHashMap.put(Long.valueOf(yxbVar.id), Integer.valueOf(Math.max(num5.intValue(), yxbVar.read_outbox_max_id)));
                                } else {
                                    xo6Var = xo6Var8;
                                }
                                i2++;
                                xo6Var8 = xo6Var;
                                z2 = true;
                            }
                            gj7Var2.getMessagesStorage().a.b(new df7(gj7Var2, this.c, arrayList3, z, vcdVar, xo6Var4, fbdVar, (byte) 0));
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
                    gj7Var2.getMessagesStorage().a.b(new df7(gj7Var2, this.c, arrayList3, z, vcdVar, xo6Var4, fbdVar, (byte) 0));
                }
                break;
            case 1:
                nm.h3(new lb5((Object) gj7Var, (Object) tLObject, i5, (byte) 12));
                break;
            default:
                if (tL_error == null) {
                    gj7Var.getMessagesStorage().a.b(new lb5((Object) gj7Var, tLObject, i5, (byte) 13));
                    break;
                } else {
                    nm.h3(new yg7(gj7Var, (byte) 7));
                    break;
                }
        }
    }
}
