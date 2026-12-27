// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qid implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ qid(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        lpc lpcVar = null;
        h8c h8cVar = null;
        e2c e2cVar = null;
        q5c q5cVar = null;
        k7c k7cVar = null;
        q4c q4cVar = null;
        d0c d0cVar = null;
        f0c f0cVar = null;
        switch (this.a) {
            case 0:
                if (-103410961 != i) {
                    int i2 = lpc.a;
                } else {
                    lpcVar = new lpc();
                }
                return (lpc) TLObject.TLdeserialize("wallet.holderDc", lpcVar, inputSerializedData, i, z);
            case 1:
                switch (i) {
                    case -1020528102:
                        f0cVar = f0c.a;
                        break;
                    case -247016673:
                        f0cVar = f0c.d;
                        break;
                    case 84480319:
                        f0cVar = f0c.c;
                        break;
                    case 2080104188:
                        f0cVar = f0c.b;
                        break;
                    case 2104224014:
                        f0cVar = f0c.e;
                        break;
                }
                if (f0cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "AttachMenuPeerType", i, z);
                }
                return f0cVar;
            case 2:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 3:
                if (1165423600 != i) {
                    int i3 = d0c.a;
                } else {
                    d0cVar = new d0c();
                }
                return (d0c) TLObject.TLdeserialize("attachMenuBotIconColor", d0cVar, inputSerializedData, i, z);
            case 4:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.TL_transcriptionTimestamp.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return uec.a(inputSerializedData, i, z);
            case 9:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 10:
                if (182649427 != i) {
                    int i4 = q4c.a;
                } else {
                    q4cVar = new q4c();
                }
                return (q4c) TLObject.TLdeserialize("messageRange", q4cVar, inputSerializedData, i, z);
            case 11:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (-1206095820 != i) {
                    int i5 = k7c.a;
                } else {
                    k7cVar = new k7c();
                }
                return (k7c) TLObject.TLdeserialize("sendAsPeer", k7cVar, inputSerializedData, i, z);
            case 13:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.ThemeSettings.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_communities.CommunityPeer.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.TL_dcOption.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.TL_importedContact.TLdeserialize(inputSerializedData, i, z);
            case 18:
                if (1558266229 != i) {
                    int i6 = q5c.a;
                } else {
                    q5cVar = new q5c();
                }
                return (q5c) TLObject.TLdeserialize("popularContact", q5cVar, inputSerializedData, i, z);
            case 19:
                return TLRPC.DocumentAttribute.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.InputPeer.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.PhotoSize.TLdeserialize(inputSerializedData, i, z);
            case 22:
                if (-592373577 != i) {
                    int i7 = e2c.a;
                } else {
                    e2cVar = new e2c();
                }
                return (e2c) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", e2cVar, inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_help_countryCode.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_premiumSubscriptionOption.TLdeserialize(inputSerializedData, i, z);
            case 26:
                if (-7173643 != i) {
                    int i8 = h8c.a;
                } else {
                    h8cVar = new h8c();
                }
                return (h8c) TLObject.TLdeserialize("timezone", h8cVar, inputSerializedData, i, z);
            case 27:
                return TLRPC.InputMedia.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.InputDocument.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.InputUser.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
