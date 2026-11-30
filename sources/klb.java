// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_toncenter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class klb implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ klb(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_stars.StarGiftAuctionRound.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_stars.TL_starGiftCollection.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_stars.StarGiftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_stars.StarsAmount.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_stars.StarGift.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_stars.TL_starsGiveawayWinnersOption.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_stars.starGiftAttributeCounter.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_stars.StarGiftUpgradePrice.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TL_stats.BroadcastRevenueTransaction.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_stats.PostInteractionCounters.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_stats.TL_statsGroupTopPoster.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_stats.TL_statsGroupTopAdmin.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_stats.TL_statsGroupTopInviter.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_stats.PublicForward.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_stories.TL_storyAlbum.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_stories.TL_foundStory.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TL_stories.StoryItem.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TL_stories.Boost.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TL_stories.PrepaidGiveaway.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TL_stories.TL_myBoost.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TL_stories.PeerStories.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.TL_recentStory.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TL_stories.StoryViews.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TL_stories.MediaArea.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_stories.StoryView.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_toncenter.onrampProviderInfo.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TL_toncenter.onrampMethodAvailability.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_folderPeer.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
