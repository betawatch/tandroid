// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uzb implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ uzb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        q0c q0cVar = null;
        d1c d1cVar = null;
        l5c l5cVar = null;
        b1c b1cVar = null;
        p7c p7cVar = null;
        tgc tgcVar = null;
        e5c e5cVar = null;
        yec yecVar = null;
        TLObject n5cVar = null;
        c2c c2cVar = null;
        l8c l8cVar = null;
        r4c r4cVar = null;
        p1c p1cVar = null;
        switch (this.a) {
            case 1:
                if (302717625 != i) {
                    int i2 = q0c.a;
                } else {
                    q0cVar = new q0c();
                }
                return (q0c) TLObject.TLdeserialize("businessWeeklyOpen", q0cVar, inputSerializedData, i, z);
            case 2:
                int i3 = o1c.a;
                if (i == -709641735) {
                    p1c p1cVar2 = new p1c();
                    p1cVar2.emoticons = new ArrayList<>();
                    p1cVar = p1cVar2;
                } else if (i == 594408994) {
                    q1c q1cVar = new q1c();
                    q1cVar.emoticons = new ArrayList<>();
                    p1cVar = q1cVar;
                }
                return (o1c) TLObject.TLdeserialize("EmojiKeyword", p1cVar, inputSerializedData, i, z);
            case 3:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.LangPackString.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_iv.pageTableCell.TLdeserialize(inputSerializedData, i, z);
            case 6:
                if (2030298073 != i) {
                    int i4 = r4c.a;
                } else {
                    r4cVar = new r4c();
                }
                return (r4c) TLObject.TLdeserialize("messageReportOption", r4cVar, inputSerializedData, i, z);
            case 7:
                if (-305282981 != i) {
                    int i5 = l8c.a;
                } else {
                    l8cVar = new l8c();
                }
                return (l8c) TLObject.TLdeserialize("topPeer", l8cVar, inputSerializedData, i, z);
            case 8:
                if (-373643672 != i) {
                    int i6 = c2c.a;
                } else {
                    c2cVar = new c2c();
                }
                return (c2c) TLObject.TLdeserialize("folderPeer", c2cVar, inputSerializedData, i, z);
            case 9:
                int i7 = m5c.a;
                if (i == -901375139) {
                    n5cVar = new n5c();
                } else if (i == -118740917) {
                    n5cVar = new o5c();
                }
                return (m5c) TLObject.TLdeserialize("PeerLocated", n5cVar, inputSerializedData, i, z);
            case 10:
                return TLRPC.DialogPeer.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return a6c.a(inputSerializedData, i, z);
            case 12:
                if (-1083010565 != i) {
                    int i8 = yec.a;
                } else {
                    yecVar = new yec();
                }
                return (yec) TLObject.TLdeserialize("videoMessageTrackEvent", yecVar, inputSerializedData, i, z);
            case 13:
                return TL_account.TL_businessChatLink.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.ChatTheme.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_account.TL_connectedBot.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-1738457409 != i) {
                    int i9 = e5c.a;
                } else {
                    e5cVar = new e5c();
                }
                return (e5c) TLObject.TLdeserialize("passkey", e5cVar, inputSerializedData, i, z);
            case 17:
                return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.WallPaper.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.TL_webAuthorization.TLdeserialize(inputSerializedData, i, z);
            case 20:
                if (-707511254 != i) {
                    int i10 = tgc.a;
                } else {
                    tgcVar = new tgc();
                }
                return (tgc) TLObject.TLdeserialize("agentModel", tgcVar, inputSerializedData, i, z);
            case 21:
                return TL_agent.agentProvider.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return j0c.a(inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 25:
                if (1124938064 != i) {
                    int i11 = p7c.a;
                } else {
                    p7cVar = new p7c();
                }
                return (p7c) TLObject.TLdeserialize("sponsoredMessageReportOption", p7cVar, inputSerializedData, i, z);
            case 26:
                return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (2078997125 != i) {
                    int i12 = b1c.a;
                } else {
                    b1cVar = new b1c();
                }
                return (b1c) TLObject.TLdeserialize("communityPeerRequest", b1cVar, inputSerializedData, i, z);
            case 28:
                if (-386039788 != i) {
                    int i13 = l5c.a;
                } else {
                    l5cVar = new l5c();
                }
                return (l5c) TLObject.TLdeserialize("peerBlocked", l5cVar, inputSerializedData, i, z);
            default:
                if (496600883 != i) {
                    int i14 = d1c.a;
                } else {
                    d1cVar = new d1c();
                }
                return (d1c) TLObject.TLdeserialize("contactBirthday", d1cVar, inputSerializedData, i, z);
        }
    }
}
