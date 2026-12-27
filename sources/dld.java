// default package

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dld implements Vector.TLDeserializer, tz5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ dld(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void a() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void b(String str) {
        throw new IllegalStateException(str);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        l6c l6cVar = null;
        uqc uqcVar = null;
        qqc qqcVar = null;
        TLObject c7cVar = null;
        g9c g9cVar = null;
        h9c h9cVar = null;
        n1c n1cVar = null;
        p3c p3cVar = null;
        switch (this.a) {
            case 0:
                if (-524237339 != i) {
                    int i2 = l6c.a;
                } else {
                    l6cVar = new l6c();
                }
                return (l6c) TLObject.TLdeserialize("pageTableRow", l6cVar, inputSerializedData, i, z);
            case 1:
                switch (i) {
                    case -2093215828:
                        p3cVar = p3c.e;
                        break;
                    case -681130742:
                        p3cVar = p3c.c;
                        break;
                    case 238759180:
                        p3cVar = p3c.a;
                        break;
                    case 813821341:
                        p3cVar = p3c.f;
                        break;
                    case 1589952067:
                        p3cVar = p3c.d;
                        break;
                    case 1664413338:
                        p3cVar = p3c.b;
                        break;
                }
                if (p3cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return p3cVar;
            case 2:
                return TL_keyboard.KeyboardInlineButton.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.PhoneConnection.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.GroupCallParticipant.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_stars.SavedStarGift.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_stars.StarsSubscription.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_stars.StarsTransaction.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (822231244 != i) {
                    int i3 = n1c.a;
                } else {
                    n1cVar = new n1c();
                }
                return (n1c) TLObject.TLdeserialize("auctionBidLevel", n1cVar, inputSerializedData, i, z);
            case 9:
                return TL_stars.StarGiftAuctionRound.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_stars.StarGiftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_stars.StarsAmount.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (1411605001 != i) {
                    int i4 = h9c.a;
                } else {
                    h9cVar = new h9c();
                }
                return (h9c) TLObject.TLdeserialize("starsGiveawayWinnersOption", h9cVar, inputSerializedData, i, z);
            case 13:
                return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_stars.StarGift.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_stars.starGiftAttributeCounter.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-1712704739 != i) {
                    int i5 = g9c.a;
                } else {
                    g9cVar = new g9c();
                }
                return (g9c) TLObject.TLdeserialize("starGiftUpgradePrice", g9cVar, inputSerializedData, i, z);
            case 17:
                return TL_stats.BroadcastRevenueTransaction.TLdeserialize(inputSerializedData, i, z);
            case 18:
                int i6 = a7c.a;
                if (i == -1974989273) {
                    c7cVar = new c7c();
                } else if (i == -419066241) {
                    c7cVar = new b7c();
                }
                return (a7c) TLObject.TLdeserialize("PostInteractionCounters", c7cVar, inputSerializedData, i, z);
            case 19:
                return TL_stories.StoryItem.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TL_stories.PeerStories.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TL_stories.MediaArea.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TL_stories.StoryView.TLdeserialize(inputSerializedData, i, z);
            case 24:
                if (-218035014 != i) {
                    int i7 = qqc.a;
                } else {
                    qqcVar = new qqc();
                }
                return (qqc) TLObject.TLdeserialize("wallet.cardSticker", qqcVar, inputSerializedData, i, z);
            default:
                if (1277096206 != i) {
                    int i8 = uqc.a;
                } else {
                    uqcVar = new uqc();
                }
                return (uqc) TLObject.TLdeserialize("wallet.nftAttribute", uqcVar, inputSerializedData, i, z);
        }
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.n0 instanceof ve4) || (imageReceiver.W instanceof ve4) || (imageReceiver.e0 instanceof ve4) || (imageReceiver.q0 instanceof ve4)) {
            imageReceiver.r1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}
