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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class npc implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ npc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        h6c h6cVar = null;
        ngc ngcVar = null;
        w9c w9cVar = null;
        n2c n2cVar = null;
        gnc gncVar = null;
        k7c k7cVar = null;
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
                int i2 = f7c.a;
                if (i == -302797360) {
                    tLObject = new h7c();
                } else if (i == 32685898) {
                    tLObject = new g7c();
                }
                return (f7c) TLObject.TLdeserialize("PublicForward", tLObject, inputSerializedData, i, z);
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
                return c3c.a(inputSerializedData, i, z);
            case 18:
                if (1246753138 != i) {
                    int i3 = k7c.a;
                } else {
                    k7cVar = new k7c();
                }
                return (k7c) TLObject.TLdeserialize("readParticipantDate", k7cVar, inputSerializedData, i, z);
            case 19:
                if (-398136321 != i) {
                    int i4 = gnc.a;
                } else {
                    gncVar = new gnc();
                }
                return (gnc) TLObject.TLdeserialize("messages.searchCounter", gncVar, inputSerializedData, i, z);
            case 20:
                if (2004110666 != i) {
                    int i5 = n2c.a;
                } else {
                    n2cVar = new n2c();
                }
                return (n2c) TLObject.TLdeserialize("dialogFilterSuggested", n2cVar, inputSerializedData, i, z);
            case 21:
                if (12676885 != i) {
                    int i6 = w9c.a;
                } else {
                    w9cVar = new w9c();
                }
                return (w9c) TLObject.TLdeserialize("transcriptionModel", w9cVar, inputSerializedData, i, z);
            case 22:
                if (389459662 != i) {
                    int i7 = ngc.a;
                } else {
                    ngcVar = new ngc();
                }
                return (ngc) TLObject.TLdeserialize("voipModel", ngcVar, inputSerializedData, i, z);
            case 23:
                if (230847874 != i) {
                    int i8 = h6c.a;
                } else {
                    h6cVar = new h6c();
                    h6cVar.crypto_currencies = new ArrayList<>();
                }
                return (h6c) TLObject.TLdeserialize("onrampProviderInfo", h6cVar, inputSerializedData, i, z);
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
