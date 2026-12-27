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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b1c implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ b1c(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        x1c x1cVar = null;
        k2c k2cVar = null;
        t6c t6cVar = null;
        i2c i2cVar = null;
        x8c x8cVar = null;
        bic bicVar = null;
        m6c m6cVar = null;
        ggc ggcVar = null;
        TLObject v6cVar = null;
        j3c j3cVar = null;
        t9c t9cVar = null;
        z5c z5cVar = null;
        w2c w2cVar = null;
        switch (this.a) {
            case 1:
                if (302717625 != i) {
                    int i2 = x1c.a;
                } else {
                    x1cVar = new x1c();
                }
                return (x1c) TLObject.TLdeserialize("businessWeeklyOpen", x1cVar, inputSerializedData, i, z);
            case 2:
                int i3 = v2c.a;
                if (i == -709641735) {
                    w2c w2cVar2 = new w2c();
                    w2cVar2.emoticons = new ArrayList<>();
                    w2cVar = w2cVar2;
                } else if (i == 594408994) {
                    x2c x2cVar = new x2c();
                    x2cVar.emoticons = new ArrayList<>();
                    w2cVar = x2cVar;
                }
                return (v2c) TLObject.TLdeserialize("EmojiKeyword", w2cVar, inputSerializedData, i, z);
            case 3:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.LangPackString.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_iv.pageTableCell.TLdeserialize(inputSerializedData, i, z);
            case 6:
                if (2030298073 != i) {
                    int i4 = z5c.a;
                } else {
                    z5cVar = new z5c();
                }
                return (z5c) TLObject.TLdeserialize("messageReportOption", z5cVar, inputSerializedData, i, z);
            case 7:
                if (-305282981 != i) {
                    int i5 = t9c.a;
                } else {
                    t9cVar = new t9c();
                }
                return (t9c) TLObject.TLdeserialize("topPeer", t9cVar, inputSerializedData, i, z);
            case 8:
                if (-373643672 != i) {
                    int i6 = j3c.a;
                } else {
                    j3cVar = new j3c();
                }
                return (j3c) TLObject.TLdeserialize("folderPeer", j3cVar, inputSerializedData, i, z);
            case 9:
                int i7 = u6c.a;
                if (i == -901375139) {
                    v6cVar = new v6c();
                } else if (i == -118740917) {
                    v6cVar = new w6c();
                }
                return (u6c) TLObject.TLdeserialize("PeerLocated", v6cVar, inputSerializedData, i, z);
            case 10:
                return TLRPC.DialogPeer.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return i7c.a(inputSerializedData, i, z);
            case 12:
                if (-1083010565 != i) {
                    int i8 = ggc.a;
                } else {
                    ggcVar = new ggc();
                }
                return (ggc) TLObject.TLdeserialize("videoMessageTrackEvent", ggcVar, inputSerializedData, i, z);
            case 13:
                return TL_account.TL_businessChatLink.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.ChatTheme.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_account.TL_connectedBot.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-1738457409 != i) {
                    int i9 = m6c.a;
                } else {
                    m6cVar = new m6c();
                }
                return (m6c) TLObject.TLdeserialize("passkey", m6cVar, inputSerializedData, i, z);
            case 17:
                return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.WallPaper.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.TL_webAuthorization.TLdeserialize(inputSerializedData, i, z);
            case 20:
                if (-707511254 != i) {
                    int i10 = bic.a;
                } else {
                    bicVar = new bic();
                }
                return (bic) TLObject.TLdeserialize("agentModel", bicVar, inputSerializedData, i, z);
            case 21:
                return TL_agent.agentProvider.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return q1c.a(inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 25:
                if (1124938064 != i) {
                    int i11 = x8c.a;
                } else {
                    x8cVar = new x8c();
                }
                return (x8c) TLObject.TLdeserialize("sponsoredMessageReportOption", x8cVar, inputSerializedData, i, z);
            case 26:
                return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (2078997125 != i) {
                    int i12 = i2c.a;
                } else {
                    i2cVar = new i2c();
                }
                return (i2c) TLObject.TLdeserialize("communityPeerRequest", i2cVar, inputSerializedData, i, z);
            case 28:
                if (-386039788 != i) {
                    int i13 = t6c.a;
                } else {
                    t6cVar = new t6c();
                }
                return (t6c) TLObject.TLdeserialize("peerBlocked", t6cVar, inputSerializedData, i, z);
            default:
                if (496600883 != i) {
                    int i14 = k2c.a;
                } else {
                    k2cVar = new k2c();
                }
                return (k2c) TLObject.TLdeserialize("contactBirthday", k2cVar, inputSerializedData, i, z);
        }
    }
}
