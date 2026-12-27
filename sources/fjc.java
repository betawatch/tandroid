// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fjc implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ fjc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        v9c v9cVar = null;
        m3c m3cVar = null;
        y8c y8cVar = null;
        j2c j2cVar = null;
        o1c o1cVar = null;
        t7c t7cVar = null;
        s7c s7cVar = null;
        a6c a6cVar = null;
        wjc wjcVar = null;
        switch (this.a) {
            case 0:
                return TLRPC.TL_contact.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.TL_sponsoredPeer.TLdeserialize(inputSerializedData, i, z);
            case 2:
                if (-75283823 != i) {
                    int i2 = v9c.a;
                } else {
                    v9cVar = new v9c();
                    v9cVar.peers = new ArrayList<>();
                }
                return (v9c) TLObject.TLdeserialize("topPeerCategoryPeers", v9cVar, inputSerializedData, i, z);
            case 3:
                if (-1310347068 != i) {
                    int i3 = wjc.a;
                } else {
                    wjcVar = new wjc();
                }
                return (wjc) TLObject.TLdeserialize("feed.hiddenChannel", wjcVar, inputSerializedData, i, z);
            case 4:
                return TLRPC.TL_help_country.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_help_peerColorOption.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.RecentMeUrl.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.StickerSetCovered.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.TL_availableReaction.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.TL_chatAdminWithInvites.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.TL_chatInviteImporter.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TLRPC.DialogFilter.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (1653379620 != i) {
                    int i4 = a6c.a;
                } else {
                    a6cVar = new a6c();
                }
                return (a6c) TLObject.TLdeserialize("missingInvitee", a6cVar, inputSerializedData, i, z);
            case 14:
                return TLRPC.TL_messageViews.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.savedDialog.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-911191137 != i) {
                    int i5 = s7c.a;
                } else {
                    s7cVar = new s7c();
                }
                return (s7c) TLObject.TLdeserialize("searchResultsCalendarPeriod", s7cVar, inputSerializedData, i, z);
            case 17:
                if (2137295719 != i) {
                    int i6 = t7c.a;
                } else {
                    t7cVar = new t7c();
                }
                return (t7c) TLObject.TLdeserialize("searchResultPosition", t7cVar, inputSerializedData, i, z);
            case 18:
                return r7c.a(inputSerializedData, i, z);
            case 19:
                if (-177732982 != i) {
                    int i7 = o1c.a;
                } else {
                    o1cVar = new o1c();
                }
                return (o1c) TLObject.TLdeserialize("bankCardOpenUrl", o1cVar, inputSerializedData, i, z);
            case 20:
                if (429997937 != i) {
                    int i8 = j2c.a;
                } else {
                    j2cVar = new j2c();
                }
                return (j2c) TLObject.TLdeserialize("connectedBotStarRef", j2cVar, inputSerializedData, i, z);
            case 21:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 22:
                if (-753154979 != i) {
                    int i9 = y8c.a;
                } else {
                    y8cVar = new y8c();
                }
                return (y8c) TLObject.TLdeserialize("starGiftActiveAuctionState", y8cVar, inputSerializedData, i, z);
            case 23:
                return TL_stars.TL_StarGiftAuctionAcquiredGift.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TL_stars.TL_starGiftCollection.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return toc.a(inputSerializedData, i, z);
            case 26:
                return TL_payments.starRefProgram.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_phone.groupCallDonor.TLdeserialize(inputSerializedData, i, z);
            case 28:
                if (-2132064081 != i) {
                    int i10 = m3c.a;
                } else {
                    m3cVar = new m3c();
                }
                return (m3c) TLObject.TLdeserialize("groupCallStreamChannel", m3cVar, inputSerializedData, i, z);
            default:
                return TL_stories.Boost.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
