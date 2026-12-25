// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_getBlocked;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class am1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ am1(Object obj, Object obj2, boolean z, byte b) {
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
                cn.g3(new bo7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 6));
                break;
            case 1:
                cn.g3(new gi(this.c, this.b, (Object) tLObject, this.d, (byte) 12));
                break;
            case 2:
                cn.g3(new bo7(this.c, (Object) tL_error, (Object) tLObject, this.d, this.b, (byte) 8));
                break;
            case 3:
                cn.g3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 16));
                break;
            case 4:
                cn.g3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 20));
                break;
            case 5:
                nx6 nx6Var = (nx6) this.c;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) this.d;
                boolean z = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                cn.g3(new cx6(nx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                cn.g3(new cx6(nx6Var, tL_chatInviteExported, tL_error, tLObject, z, (byte) 0));
            case 6:
                cn.g3(new gi((i57) this.c, tL_error, tLObject, (String) this.d, this.b));
                break;
            case 7:
                cn.g3(new gi(this.c, (Object) tLObject, this.d, this.b, (byte) 26));
                break;
            case 8:
                cq7 cq7Var = (cq7) this.c;
                boolean z2 = this.b;
                TLMethod_contacts_getBlocked tLMethod_contacts_getBlocked = (TLMethod_contacts_getBlocked) this.d;
                cq7Var.getClass();
                cn.g3(new gi((Object) cq7Var, (Object) tLObject, z2, (Object) tLMethod_contacts_getBlocked, (byte) 28));
                break;
            case 9:
                cn.g3(new r47(this.c, this.b, this.d, (byte) 2));
                break;
            case 10:
                cn.g3(new fp7(this.c, this.d, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                cn.g3(new fp7(this.c, this.d, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                d18 d18Var = (d18) this.c;
                op1 op1Var = (op1) this.d;
                boolean z3 = this.b;
                d18Var.getClass();
                cn.g3(new fp7((Object) d18Var, tLObject, (Object) op1Var, z3, (byte) 4));
                break;
            case 13:
                cn.g3(new bo7(this.c, (Object) tL_error, this.b, (Object) tLObject, this.d, (byte) 16));
                break;
            case 14:
                wca wcaVar = (wca) this.c;
                String str = (String) this.d;
                boolean z4 = this.b;
                jv6 jv6Var = wcaVar.h;
                ArrayList arrayList = wcaVar.g;
                int i2 = wcaVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    wcaVar.n = str.toLowerCase();
                    cq7.w1(i2).p4(tL_channels_channelParticipants.users, false);
                    cq7.w1(i2).i4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    jv6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = yuc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long F1 = qh7.F1(channelParticipant.peer);
                        if (z4 || F1 != e) {
                            jv6Var.k(F1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 15:
                Utilities.d.b(new bo7((k3b) this.c, this.b, tLObject, tL_error, (f3b) this.d));
                break;
            default:
                cn.g3(new fp7((ymb) this.c, tLObject, this.b, (ef) this.d));
                break;
        }
    }

    public /* synthetic */ am1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
