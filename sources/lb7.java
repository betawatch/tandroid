// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class lb7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lb7(wz5 wz5Var, long j, boolean z, tce tceVar) {
        this.a = (byte) 2;
        this.d = wz5Var;
        this.c = j;
        this.b = z;
        this.e = tceVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        ArrayList arrayList;
        gac racVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj2;
                iqb iqbVar = (iqb) obj;
                ghd ghdVar = (ghd) tLObject;
                if (ghdVar != null) {
                    TLRPC.ChannelParticipant channelParticipant = ghdVar.participant;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantSelf) {
                        TLRPC.TL_channelParticipantSelf tL_channelParticipantSelf = (TLRPC.TL_channelParticipantSelf) channelParticipant;
                        if (iqbVar.megagroup) {
                            wi7 messagesStorage = gg7Var.getMessagesStorage();
                            long j = iqbVar.id;
                            messagesStorage.getClass();
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            messagesStorage.a.b(new vg7(messagesStorage, j, zArr, countDownLatch, (byte) 0));
                            try {
                                countDownLatch.await();
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                            if (zArr[0]) {
                            }
                        }
                        pm.h3(new a27(gg7Var, ghdVar, (byte) 19));
                        gg7Var.getMessagesStorage().s1(ghdVar.users, ghdVar.chats, true, true);
                        long j2 = this.c;
                        if (z && Math.abs(gg7Var.getConnectionsManager().getCurrentTime() - ghdVar.participant.date) < 86400) {
                            wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                            messagesStorage2.getClass();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            boolean[] zArr2 = new boolean[1];
                            messagesStorage2.a.b(new vg7(messagesStorage2, j2, zArr2, countDownLatch2, (byte) 1));
                            try {
                                countDownLatch2.await();
                            } catch (Exception e2) {
                                messagesStorage2.p(e2, true);
                            }
                            if (!zArr2[0]) {
                                whc whcVar = new whc();
                                whcVar.flags = 256;
                                int i = gg7Var.getUserConfig().i();
                                whcVar.id = i;
                                whcVar.local_id = i;
                                whcVar.date = ghdVar.participant.date;
                                wnc wncVar = new wnc();
                                whcVar.from_id = wncVar;
                                wncVar.user_id = ghdVar.participant.inviter_id;
                                snc sncVar = new snc();
                                whcVar.peer_id = sncVar;
                                sncVar.channel_id = j2;
                                whcVar.media_unread = true;
                                whcVar.unread = true;
                                whcVar.post = true;
                                if (tL_channelParticipantSelf.via_invite && tL_channelParticipantSelf.inviter_id == gg7Var.getUserConfig().e()) {
                                    racVar = new cbc();
                                    whcVar.action = racVar;
                                } else {
                                    racVar = new rac();
                                    whcVar.action = racVar;
                                }
                                racVar.users.add(Long.valueOf(gg7Var.getUserConfig().e()));
                                whcVar.dialog_id = -j2;
                                gg7Var.getUserConfig().u(false);
                                arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                for (int i2 = 0; i2 < ghdVar.users.size(); i2++) {
                                    s8d s8dVar = ghdVar.users.get(i2);
                                    concurrentHashMap.put(Long.valueOf(s8dVar.id), s8dVar);
                                }
                                arrayList2.add(whcVar);
                                arrayList.add(new z77(gg7Var.currentAccount, (fac) whcVar, (AbstractMap) concurrentHashMap, (AbstractMap) null, true, false));
                                if (whcVar.from_id.user_id != gg7Var.getUserConfig().e()) {
                                    gg7Var.getMessagesStorage().a.b(new ta7(gg7Var, arrayList, (byte) 2));
                                }
                                gg7Var.getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
                                ArrayList arrayList3 = arrayList;
                                wi7 messagesStorage3 = gg7Var.getMessagesStorage();
                                messagesStorage3.a.b(new zg7(messagesStorage3, ghdVar.participant.inviter_id, j2, (byte) 1));
                                pm.h3(new dd7((Object) gg7Var, j2, (Object) arrayList3, (Object) ghdVar, (byte) 15));
                                break;
                            }
                        }
                        arrayList = null;
                        ArrayList arrayList32 = arrayList;
                        wi7 messagesStorage32 = gg7Var.getMessagesStorage();
                        messagesStorage32.a.b(new zg7(messagesStorage32, ghdVar.participant.inviter_id, j2, (byte) 1));
                        pm.h3(new dd7((Object) gg7Var, j2, (Object) arrayList32, (Object) ghdVar, (byte) 15));
                    }
                }
                break;
            case 1:
                gu0 gu0Var = (gu0) obj2;
                gu0Var.getClass();
                pm.h3(new bu0(gu0Var, jxbVar, tLObject, (TwoStepVerificationActivity) obj, this.b, this.c));
                break;
            case 2:
                wz5 wz5Var = (wz5) obj2;
                tce tceVar = (tce) obj;
                if (tLObject instanceof tld) {
                    gg7.w1(wz5Var.a).d4(((tld) tLObject).updates, false);
                } else if (tLObject instanceof uld) {
                    pm.h3(new sz5(wz5Var, (uld) tLObject, this.c, (byte) 1));
                }
                pm.h3(new gi((Object) wz5Var, (Object) jxbVar, this.b, (Object) tceVar, (byte) 22));
                break;
            case 3:
                pm.h3(new bu0((p96) obj2, tLObject, this.c, (String) obj, this.b, jxbVar));
                break;
            default:
                gg7 gg7Var2 = (gg7) obj2;
                s8d s8dVar2 = (s8d) obj;
                if (jxbVar == null) {
                    if (tLObject instanceof g8d) {
                        gg7Var2.d4((g8d) tLObject, false);
                    }
                    if (z && !iif.D(s8dVar2)) {
                        pm.i3(new ce7(gg7Var2, this.c, (byte) 14), 1000L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ lb7(byte b, long j, ss7 ss7Var, Object obj, boolean z) {
        this.a = b;
        this.d = ss7Var;
        this.e = obj;
        this.b = z;
        this.c = j;
    }

    public /* synthetic */ lb7(p96 p96Var, long j, String str, boolean z) {
        this.a = (byte) 3;
        this.d = p96Var;
        this.c = j;
        this.e = str;
        this.b = z;
    }

    public /* synthetic */ lb7(gg7 gg7Var, boolean z, s8d s8dVar, long j) {
        this.a = (byte) 4;
        this.d = gg7Var;
        this.b = z;
        this.e = s8dVar;
        this.c = j;
    }
}
