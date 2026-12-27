// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class foc implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ foc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        z4c z4cVar = null;
        ffc ffcVar = null;
        o8c o8cVar = null;
        g1c g1cVar = null;
        ylc ylcVar = null;
        c6c c6cVar = null;
        switch (this.a) {
            case 0:
                return TL_stories.PrepaidGiveaway.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_stories.TL_myBoost.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_stats.TL_statsGroupTopPoster.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_stats.TL_statsGroupTopAdmin.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_stats.TL_statsGroupTopInviter.TLdeserialize(inputSerializedData, i, z);
            case 5:
                int i2 = x5c.a;
                if (i == -302797360) {
                    tLObject = new z5c();
                } else if (i == 32685898) {
                    tLObject = new y5c();
                }
                return (x5c) TLObject.TLdeserialize("PublicForward", tLObject, inputSerializedData, i, z);
            case 6:
                return TL_stories.TL_storyAlbum.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_stories.TL_foundStory.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_stories.StoryViews.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.EncryptedMessage.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.TL_contactStatus.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.TL_langPackLanguage.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return v1c.a(inputSerializedData, i, z);
            case 18:
                if (1246753138 != i) {
                    int i3 = c6c.a;
                } else {
                    c6cVar = new c6c();
                }
                return (c6c) TLObject.TLdeserialize("readParticipantDate", c6cVar, inputSerializedData, i, z);
            case 19:
                if (-398136321 != i) {
                    int i4 = ylc.a;
                } else {
                    ylcVar = new ylc();
                }
                return (ylc) TLObject.TLdeserialize("messages.searchCounter", ylcVar, inputSerializedData, i, z);
            case 20:
                if (2004110666 != i) {
                    int i5 = g1c.a;
                } else {
                    g1cVar = new g1c();
                }
                return (g1c) TLObject.TLdeserialize("dialogFilterSuggested", g1cVar, inputSerializedData, i, z);
            case 21:
                if (12676885 != i) {
                    int i6 = o8c.a;
                } else {
                    o8cVar = new o8c();
                }
                return (o8c) TLObject.TLdeserialize("transcriptionModel", o8cVar, inputSerializedData, i, z);
            case 22:
                if (389459662 != i) {
                    int i7 = ffc.a;
                } else {
                    ffcVar = new ffc();
                }
                return (ffc) TLObject.TLdeserialize("voipModel", ffcVar, inputSerializedData, i, z);
            case 23:
                if (230847874 != i) {
                    int i8 = z4c.a;
                } else {
                    z4cVar = new z4c();
                    z4cVar.crypto_currencies = new ArrayList<>();
                }
                return (z4c) TLObject.TLdeserialize("onrampProviderInfo", z4cVar, inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_premiumGiftCodeOption.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TL_stars.TL_starsGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_stars.TL_starsGiveawayOption.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_stars.TL_starsTopupOption.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_recentStory.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_account.RequirementToContact.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
