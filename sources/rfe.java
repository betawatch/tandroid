// default package

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rfe implements Vector.TLDeserializer, fu5, NativeLifecycleLock.NativeDisposer, re {
    public final /* synthetic */ byte a;

    public /* synthetic */ rfe(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void a() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void b(String str) {
        throw new IllegalStateException(str);
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.n0 instanceof hb4) || (imageReceiver.W instanceof hb4) || (imageReceiver.e0 instanceof hb4) || (imageReceiver.q0 instanceof hb4)) {
            imageReceiver.r1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        xld xldVar = null;
        tld tldVar = null;
        yrc yrcVar = null;
        g4c g4cVar = null;
        jkc jkcVar = null;
        hkc hkcVar = null;
        switch (this.a) {
            case 0:
                return tsb.a(inputSerializedData, i, z);
            case 1:
                return TL_iv.PageBlock.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TLRPC.Photo.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_keyboard.PageButton.TLdeserialize(inputSerializedData, i, z);
            case 4:
                int i2 = zjc.a;
                switch (i) {
                    case -1188055347:
                        tLObject = new dkc();
                        break;
                    case 635466748:
                        tLObject = new bkc();
                        break;
                    case 794323004:
                        tLObject = new ckc();
                        break;
                    case 1674209194:
                        tLObject = new akc();
                        break;
                }
                return (zjc) TLObject.TLdeserialize("PageListItem", tLObject, inputSerializedData, i, z);
            case 5:
                return ekc.TLdeserialize(inputSerializedData, i, z);
            case 6:
                if (-1282352120 != i) {
                    int i3 = hkc.a;
                } else {
                    hkcVar = new hkc();
                }
                return (hkc) TLObject.TLdeserialize("pageRelatedArticle", hkcVar, inputSerializedData, i, z);
            case 7:
                if (-524237339 != i) {
                    int i4 = jkc.a;
                } else {
                    jkcVar = new jkc();
                }
                return (jkc) TLObject.TLdeserialize("pageTableRow", jkcVar, inputSerializedData, i, z);
            case 8:
                switch (i) {
                    case -2093215828:
                        g4cVar = g4c.e;
                        break;
                    case -681130742:
                        g4cVar = g4c.c;
                        break;
                    case 238759180:
                        g4cVar = g4c.a;
                        break;
                    case 813821341:
                        g4cVar = g4c.f;
                        break;
                    case 1589952067:
                        g4cVar = g4c.d;
                        break;
                    case 1664413338:
                        g4cVar = g4c.b;
                        break;
                }
                if (g4cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return g4cVar;
            case 9:
                return TL_keyboard.KeyboardInlineButton.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return itc.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_stars.StarsTransaction.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return xrc.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_stars.StarsAmount.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_stars.StarGift.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (783398488 != i) {
                    int i5 = yrc.a;
                } else {
                    yrcVar = new yrc();
                }
                return (yrc) TLObject.TLdeserialize("starGiftAttributeCounter", yrcVar, inputSerializedData, i, z);
            case 17:
                return TL_stats.BroadcastRevenueTransaction.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TL_stories.StoryItem.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return mdc.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return cnc.a(inputSerializedData, i, z);
            case 21:
                return ruc.a(inputSerializedData, i, z);
            case 22:
                if (-218035014 != i) {
                    int i6 = tld.a;
                } else {
                    tldVar = new tld();
                }
                return (tld) TLObject.TLdeserialize("wallet.cardSticker", tldVar, inputSerializedData, i, z);
            default:
                if (1277096206 != i) {
                    int i7 = xld.a;
                } else {
                    xldVar = new xld();
                }
                return (xld) TLObject.TLdeserialize("wallet.nftAttribute", xldVar, inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        zeVar.dismiss();
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }
}
