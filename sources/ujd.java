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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ujd implements Vector.TLDeserializer, rz5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ujd(byte b) {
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
        d5c d5cVar = null;
        mpc mpcVar = null;
        ipc ipcVar = null;
        TLObject u5cVar = null;
        y7c y7cVar = null;
        z7c z7cVar = null;
        g0c g0cVar = null;
        i2c i2cVar = null;
        switch (this.a) {
            case 0:
                if (-524237339 != i) {
                    int i2 = d5c.a;
                } else {
                    d5cVar = new d5c();
                }
                return (d5c) TLObject.TLdeserialize("pageTableRow", d5cVar, inputSerializedData, i, z);
            case 1:
                switch (i) {
                    case -2093215828:
                        i2cVar = i2c.e;
                        break;
                    case -681130742:
                        i2cVar = i2c.c;
                        break;
                    case 238759180:
                        i2cVar = i2c.a;
                        break;
                    case 813821341:
                        i2cVar = i2c.f;
                        break;
                    case 1589952067:
                        i2cVar = i2c.d;
                        break;
                    case 1664413338:
                        i2cVar = i2c.b;
                        break;
                }
                if (i2cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return i2cVar;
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
                    int i3 = g0c.a;
                } else {
                    g0cVar = new g0c();
                }
                return (g0c) TLObject.TLdeserialize("auctionBidLevel", g0cVar, inputSerializedData, i, z);
            case 9:
                return TL_stars.StarGiftAuctionRound.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_stars.StarGiftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_stars.StarsAmount.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (1411605001 != i) {
                    int i4 = z7c.a;
                } else {
                    z7cVar = new z7c();
                }
                return (z7c) TLObject.TLdeserialize("starsGiveawayWinnersOption", z7cVar, inputSerializedData, i, z);
            case 13:
                return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_stars.StarGift.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_stars.starGiftAttributeCounter.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-1712704739 != i) {
                    int i5 = y7c.a;
                } else {
                    y7cVar = new y7c();
                }
                return (y7c) TLObject.TLdeserialize("starGiftUpgradePrice", y7cVar, inputSerializedData, i, z);
            case 17:
                return TL_stats.BroadcastRevenueTransaction.TLdeserialize(inputSerializedData, i, z);
            case 18:
                int i6 = s5c.a;
                if (i == -1974989273) {
                    u5cVar = new u5c();
                } else if (i == -419066241) {
                    u5cVar = new t5c();
                }
                return (s5c) TLObject.TLdeserialize("PostInteractionCounters", u5cVar, inputSerializedData, i, z);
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
                    int i7 = ipc.a;
                } else {
                    ipcVar = new ipc();
                }
                return (ipc) TLObject.TLdeserialize("wallet.cardSticker", ipcVar, inputSerializedData, i, z);
            default:
                if (1277096206 != i) {
                    int i8 = mpc.a;
                } else {
                    mpcVar = new mpc();
                }
                return (mpc) TLObject.TLdeserialize("wallet.nftAttribute", mpcVar, inputSerializedData, i, z);
        }
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.n0 instanceof ue4) || (imageReceiver.W instanceof ue4) || (imageReceiver.e0 instanceof ue4) || (imageReceiver.q0 instanceof ue4)) {
            imageReceiver.r1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
