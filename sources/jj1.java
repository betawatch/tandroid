// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jj1(Object obj, Object obj2, boolean z, byte b) {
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
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                gl.d3(new ge7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                gl.d3(new kg(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                gl.d3(new ge7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                gl.d3(new kg(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                gl.d3(new kg(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                in6 in6Var = (in6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                gl.d3(new xm6(in6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                gl.d3(new xm6(in6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                gl.d3(new kg((nv6) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                gl.d3(new kg(obj2, (Object) tLObject, obj, this.b, (byte) 27));
                break;
            case 8:
                fg7 fg7Var = (fg7) obj2;
                fg7Var.getClass();
                gl.d3(new kg((Object) fg7Var, (Object) tLObject, this.b, obj, (byte) 29));
                break;
            case 9:
                gl.d3(new we7(obj2, obj, (Object) tLObject, this.b, (byte) 1));
                break;
            case 10:
                qq7 qq7Var = (qq7) obj2;
                qq7Var.getClass();
                gl.d3(new we7((Object) qq7Var, (Object) tLObject, obj, this.b, (byte) 3));
                break;
            case 11:
                gl.d3(new ge7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 12:
                m0a m0aVar = (m0a) obj2;
                String str = (String) obj;
                fl6 fl6Var = m0aVar.h;
                ArrayList arrayList = m0aVar.g;
                int i2 = m0aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    m0aVar.n = str.toLowerCase();
                    fg7.s1(i2).j4(tL_channels_channelParticipants.users, false);
                    fg7.s1(i2).c4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    fl6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = dgc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long B1 = z77.B1(channelParticipant.peer);
                        if (this.b || B1 != e) {
                            fl6Var.k(B1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 13:
                gl.d3(new we7(obj2, obj, (Object) tLObject, this.b, (byte) 15));
                break;
            default:
                gl.d3(new we7(obj2, (Object) tLObject, this.b, obj, (byte) 16));
                break;
        }
    }

    public /* synthetic */ jj1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
