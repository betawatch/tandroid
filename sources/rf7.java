// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rf7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rf7(h36 h36Var, long j, boolean z, s3e s3eVar) {
        this.a = (byte) 2;
        this.d = h36Var;
        this.c = j;
        this.b = z;
        this.e = s3eVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ArrayList arrayList;
        aec jecVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj2;
                bxb bxbVar = (bxb) obj;
                e9d e9dVar = (e9d) tLObject;
                if (e9dVar != null) {
                    TLRPC.ChannelParticipant channelParticipant = e9dVar.participant;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantSelf) {
                        TLRPC.TL_channelParticipantSelf tL_channelParticipantSelf = (TLRPC.TL_channelParticipantSelf) channelParticipant;
                        byte b2 = 1;
                        if (bxbVar.megagroup) {
                            cn7 messagesStorage = mk7Var.getMessagesStorage();
                            long j = bxbVar.id;
                            messagesStorage.getClass();
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            messagesStorage.a.b(new al7(messagesStorage, j, zArr, countDownLatch, (byte) 0));
                            try {
                                countDownLatch.await();
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                            if (zArr[0]) {
                            }
                        }
                        nm.h3(new y57(mk7Var, e9dVar, (byte) 13));
                        mk7Var.getMessagesStorage().s1(e9dVar.users, e9dVar.chats, true, true);
                        long j2 = this.c;
                        if (z && Math.abs(mk7Var.getConnectionsManager().getCurrentTime() - e9dVar.participant.date) < 86400) {
                            cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                            messagesStorage2.getClass();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            boolean[] zArr2 = new boolean[1];
                            messagesStorage2.a.b(new al7(messagesStorage2, j2, zArr2, countDownLatch2, (byte) 1));
                            try {
                                countDownLatch2.await();
                            } catch (Exception e2) {
                                messagesStorage2.p(e2, true);
                            }
                            if (!zArr2[0]) {
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                tL_messageService.flags = 256;
                                int i = mk7Var.getUserConfig().i();
                                tL_messageService.id = i;
                                tL_messageService.local_id = i;
                                tL_messageService.date = e9dVar.participant.date;
                                llc llcVar = new llc();
                                tL_messageService.from_id = llcVar;
                                llcVar.user_id = e9dVar.participant.inviter_id;
                                hlc hlcVar = new hlc();
                                tL_messageService.peer_id = hlcVar;
                                hlcVar.channel_id = j2;
                                tL_messageService.media_unread = true;
                                tL_messageService.unread = true;
                                tL_messageService.post = true;
                                if (tL_channelParticipantSelf.via_invite && tL_channelParticipantSelf.inviter_id == mk7Var.getUserConfig().e()) {
                                    jecVar = new uec();
                                    tL_messageService.action = jecVar;
                                } else {
                                    jecVar = new jec();
                                    tL_messageService.action = jecVar;
                                }
                                jecVar.users.add(Long.valueOf(mk7Var.getUserConfig().e()));
                                tL_messageService.dialog_id = -j2;
                                mk7Var.getUserConfig().u(false);
                                arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                for (int i2 = 0; i2 < e9dVar.users.size(); i2++) {
                                    k2d k2dVar = e9dVar.users.get(i2);
                                    concurrentHashMap.put(Long.valueOf(k2dVar.id), k2dVar);
                                }
                                arrayList2.add(tL_messageService);
                                arrayList.add(new dc7(mk7Var.currentAccount, (TLRPC.Message) tL_messageService, (AbstractMap) concurrentHashMap, (AbstractMap) null, true, false));
                                if (tL_messageService.from_id.user_id != mk7Var.getUserConfig().e()) {
                                    mk7Var.getMessagesStorage().a.b(new we7(mk7Var, arrayList, b2));
                                }
                                mk7Var.getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
                                ArrayList arrayList3 = arrayList;
                                cn7 messagesStorage3 = mk7Var.getMessagesStorage();
                                messagesStorage3.a.b(new dl7(messagesStorage3, e9dVar.participant.inviter_id, j2, (byte) 1));
                                nm.h3(new qh7((Object) mk7Var, j2, (Object) arrayList3, (Object) e9dVar, (byte) 15));
                                break;
                            }
                        }
                        arrayList = null;
                        ArrayList arrayList32 = arrayList;
                        cn7 messagesStorage32 = mk7Var.getMessagesStorage();
                        messagesStorage32.a.b(new dl7(messagesStorage32, e9dVar.participant.inviter_id, j2, (byte) 1));
                        nm.h3(new qh7((Object) mk7Var, j2, (Object) arrayList32, (Object) e9dVar, (byte) 15));
                    }
                }
                break;
            case 1:
                ru0 ru0Var = (ru0) obj2;
                ru0Var.getClass();
                nm.h3(new mu0(ru0Var, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, this.c));
                break;
            case 2:
                h36 h36Var = (h36) obj2;
                s3e s3eVar = (s3e) obj;
                if (tLObject instanceof mdd) {
                    mk7.w1(h36Var.a).d4(((mdd) tLObject).updates, false);
                } else if (tLObject instanceof ndd) {
                    nm.h3(new c36(h36Var, (ndd) tLObject, this.c, (byte) 0));
                }
                nm.h3(new di((Object) h36Var, (Object) tL_error, this.b, (Object) s3eVar, (byte) 22));
                break;
            case 3:
                nm.h3(new mu0((dd6) obj2, tLObject, this.c, (String) obj, this.b, tL_error));
                break;
            default:
                mk7 mk7Var2 = (mk7) obj2;
                k2d k2dVar2 = (k2d) obj;
                if (tL_error == null) {
                    if (tLObject instanceof y1d) {
                        mk7Var2.d4((y1d) tLObject, false);
                    }
                    if (z && !faf.D(k2dVar2)) {
                        nm.i3(new ki7(mk7Var2, this.c, (byte) 10), 1000L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rf7(byte b, long j, ax7 ax7Var, Object obj, boolean z) {
        this.a = b;
        this.d = ax7Var;
        this.e = obj;
        this.b = z;
        this.c = j;
    }

    public /* synthetic */ rf7(dd6 dd6Var, long j, String str, boolean z) {
        this.a = (byte) 3;
        this.d = dd6Var;
        this.c = j;
        this.e = str;
        this.b = z;
    }

    public /* synthetic */ rf7(mk7 mk7Var, boolean z, k2d k2dVar, long j) {
        this.a = (byte) 4;
        this.d = mk7Var;
        this.b = z;
        this.e = k2dVar;
        this.c = j;
    }
}
