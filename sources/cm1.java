// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_getBlocked;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cm1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i = 0;
        switch (this.a) {
            case 0:
                cn.g3(new oo7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 6));
                break;
            case 1:
                cn.g3(new gi(this.c, this.b, (Object) tLObject, this.d, (byte) 12));
                break;
            case 2:
                cn.g3(new oo7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 8));
                break;
            case 3:
                cn.g3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 16));
                break;
            case 4:
                cn.g3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 20));
                break;
            case 5:
                qx6 qx6Var = (qx6) this.c;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                cn.g3(new ex6(qx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                cn.g3(new ex6(qx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
            case 6:
                cn.g3(new gi((x57) this.c, tL_error, tLObject, (String) this.d, this.b));
                break;
            case 7:
                cn.g3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 26));
                break;
            case 8:
                pq7 pq7Var = (pq7) this.c;
                boolean z2 = this.b;
                TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = (TLMethod_contacts_getBlocked) this.d;
                pq7Var.getClass();
                cn.g3(new gi((Object) pq7Var, (Object) tLObject, z2, (Object) tLMethod_contacts_getBlocked, (byte) 28));
                break;
            case 9:
                cn.g3(new f57(this.c, this.b, this.d, (byte) 2));
                break;
            case 10:
                cn.g3(new sp7(this.c, this.d, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                cn.g3(new sp7(this.c, this.d, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                r18 r18Var = (r18) this.c;
                qp1 qp1Var = (qp1) this.d;
                boolean z3 = this.b;
                r18Var.getClass();
                cn.g3(new sp7((Object) r18Var, tLObject, (Object) qp1Var, z3, (byte) 4));
                break;
            case 13:
                cn.g3(new oo7(this.c, (Object) tL_error, this.b, (Object) tLObject, this.d, (byte) 16));
                break;
            case 14:
                wda wdaVar = (wda) this.c;
                String str = (String) this.d;
                boolean z4 = this.b;
                mv6 mv6Var = wdaVar.h;
                ArrayList arrayList = wdaVar.g;
                int i2 = wdaVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    wdaVar.n = str.toLowerCase();
                    pq7.v1(i2).o4(tL_channels_channelParticipants.users, false);
                    pq7.v1(i2).h4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    mv6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = hwc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long F1 = fi7.F1(channelParticipant.peer);
                        if (z4 || F1 != e) {
                            mv6Var.k(F1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 15:
                Utilities.d.b(new oo7((k4b) this.c, this.b, tLObject, tL_error, (g4b) this.d));
                break;
            default:
                cn.g3(new sp7((xnb) this.c, tLObject, this.b, (ef) this.d));
                break;
        }
    }

    public /* synthetic */ cm1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
