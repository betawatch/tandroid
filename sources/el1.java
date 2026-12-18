// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class el1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ el1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        byte b = this.a;
        int i = 0;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                cm.f3(new bn7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                cm.f3(new gh(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                cm.f3(new bn7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                cm.f3(new gh(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                cm.f3(new gh(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                fw6 fw6Var = (fw6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                cm.f3(new uv6(fw6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                cm.f3(new uv6(fw6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                cm.f3(new gh((l47) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                cm.f3(new gh(obj2, (Object) tLObject, obj, this.b, (byte) 26));
                break;
            case 8:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.getClass();
                cm.f3(new gh((Object) ep7Var, (Object) tLObject, this.b, obj, (byte) 28));
                break;
            case 9:
                cm.f3(new w37(obj2, z, obj, (byte) 2));
                break;
            case 10:
                cm.f3(new ho7(obj2, obj, (Object) tLObject, this.b, (byte) 0));
                break;
            case 11:
                cm.f3(new ho7(obj2, obj, (Object) tLObject, this.b, (byte) 2));
                break;
            case 12:
                e08 e08Var = (e08) obj2;
                e08Var.getClass();
                cm.f3(new ho7((Object) e08Var, tLObject, obj, this.b, (byte) 4));
                break;
            case 13:
                cm.f3(new bn7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 14:
                ica icaVar = (ica) obj2;
                String str = (String) obj;
                cu6 cu6Var = icaVar.h;
                ArrayList arrayList = icaVar.g;
                int i2 = icaVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    icaVar.n = str.toLowerCase();
                    ep7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    ep7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    cu6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = ztc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = ug7.C1(channelParticipant.peer);
                        if (z || C1 != e) {
                            cu6Var.k(C1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            default:
                cm.f3(new ho7((amb) obj2, tLObject, z, (ee) obj));
                break;
        }
    }

    public /* synthetic */ el1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
