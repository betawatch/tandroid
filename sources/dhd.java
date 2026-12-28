// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dhd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ dhd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        lrc lrcVar = null;
        TLObject ulcVar = null;
        uqc uqcVar = null;
        mqc mqcVar = null;
        lqc lqcVar = null;
        ckc ckcVar = null;
        chc chcVar = null;
        r1d r1dVar = null;
        xsc xscVar = null;
        ayb aybVar = null;
        rdd rddVar = null;
        elc elcVar = null;
        oac oacVar = null;
        txb txbVar = null;
        hqb hqbVar = null;
        d2d d2dVar = null;
        rsc rscVar = null;
        r0c r0cVar = null;
        TLObject alcVar = null;
        switch (this.a) {
            case 0:
                if (1398765469 != i) {
                    int i2 = lrc.a;
                } else {
                    lrcVar = new lrc();
                }
                return (lrc) TLObject.TLdeserialize("statsGroupTopInviter", lrcVar, inputSerializedData, i, z);
            case 1:
                int i3 = ykc.a;
                if (i == -302797360) {
                    alcVar = new alc();
                } else if (i == 32685898) {
                    alcVar = new zkc();
                }
                return (ykc) TLObject.TLdeserialize("PublicForward", alcVar, inputSerializedData, i, z);
            case 2:
                return xrc.a(inputSerializedData, i, z);
            case 3:
                return nic.TLdeserialize(inputSerializedData, i, z);
            case 4:
                if (-394605632 != i) {
                    int i4 = r0c.a;
                } else {
                    r0cVar = new r0c();
                }
                return (r0c) TLObject.TLdeserialize("foundStory", r0cVar, inputSerializedData, i, z);
            case 5:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return dsc.a(inputSerializedData, i, z);
            case 7:
                return qzb.a(inputSerializedData, i, z);
            case 8:
                return o0c.a(inputSerializedData, i, z);
            case 9:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 10:
                if (-1587575533 != i) {
                    int i5 = rsc.a;
                } else {
                    rscVar = new rsc();
                }
                return (rsc) TLObject.TLdeserialize("tonConnectRequest", rscVar, inputSerializedData, i, z);
            case 11:
                return ssc.a(inputSerializedData, i, z);
            case 12:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (-25628980 != i) {
                    int i6 = d2d.a;
                } else {
                    d2dVar = new d2d();
                }
                return (d2d) TLObject.TLdeserialize("walletUserAddress", d2dVar, inputSerializedData, i, z);
            case 14:
                if (i == -1720552011) {
                    hqbVar = hqb.b;
                } else if (i == -1132882121) {
                    hqbVar = hqb.a;
                }
                if (hqbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "Bool", i, z);
                }
                return hqbVar;
            case 15:
                if (383348795 != i) {
                    int i7 = txb.a;
                } else {
                    txbVar = new txb();
                }
                return (txb) TLObject.TLdeserialize("contactStatus", txbVar, inputSerializedData, i, z);
            case 16:
                if (-288727837 != i) {
                    int i8 = oac.a;
                } else {
                    oacVar = new oac();
                }
                return (oac) TLObject.TLdeserialize("langPackLanguage", oacVar, inputSerializedData, i, z);
            case 17:
                return g0c.a(inputSerializedData, i, z);
            case 18:
                if (1246753138 != i) {
                    int i9 = elc.a;
                } else {
                    elcVar = new elc();
                }
                return (elc) TLObject.TLdeserialize("readParticipantDate", elcVar, inputSerializedData, i, z);
            case 19:
                if (-398136321 != i) {
                    int i10 = rdd.a;
                } else {
                    rddVar = new rdd();
                }
                return (rdd) TLObject.TLdeserialize("messages.searchCounter", rddVar, inputSerializedData, i, z);
            case 20:
                if (2004110666 != i) {
                    int i11 = ayb.a;
                } else {
                    aybVar = new ayb();
                }
                return (ayb) TLObject.TLdeserialize("dialogFilterSuggested", aybVar, inputSerializedData, i, z);
            case 21:
                if (12676885 != i) {
                    int i12 = xsc.a;
                } else {
                    xscVar = new xsc();
                }
                return (xsc) TLObject.TLdeserialize("transcriptionModel", xscVar, inputSerializedData, i, z);
            case 22:
                if (389459662 != i) {
                    int i13 = r1d.a;
                } else {
                    r1dVar = new r1d();
                }
                return (r1d) TLObject.TLdeserialize("voipModel", r1dVar, inputSerializedData, i, z);
            case 23:
                if (230847874 != i) {
                    int i14 = chc.a;
                } else {
                    chcVar = new chc();
                    chcVar.crypto_currencies = new ArrayList<>();
                }
                return (chc) TLObject.TLdeserialize("onrampProviderInfo", chcVar, inputSerializedData, i, z);
            case 24:
                if (629052971 != i) {
                    int i15 = ckc.a;
                } else {
                    ckcVar = new ckc();
                }
                return (ckc) TLObject.TLdeserialize("premiumGiftCodeOption", ckcVar, inputSerializedData, i, z);
            case 25:
                if (1577421297 != i) {
                    int i16 = lqc.a;
                } else {
                    lqcVar = new lqc();
                }
                return (lqc) TLObject.TLdeserialize("starsGiftOption", lqcVar, inputSerializedData, i, z);
            case 26:
                if (-1798404822 != i) {
                    int i17 = mqc.a;
                } else {
                    mqcVar = new mqc();
                    mqcVar.winners = new ArrayList<>();
                }
                return (mqc) TLObject.TLdeserialize("starsGiveawayOption", mqcVar, inputSerializedData, i, z);
            case 27:
                if (198776256 != i) {
                    int i18 = uqc.a;
                } else {
                    uqcVar = new uqc();
                }
                return (uqc) TLObject.TLdeserialize("starsTopupOption", uqcVar, inputSerializedData, i, z);
            case 28:
                return llc.a(inputSerializedData, i, z);
            default:
                int i19 = slc.a;
                if (i == -1258914157) {
                    ulcVar = new ulc();
                } else if (i == -444472087) {
                    ulcVar = new vlc();
                } else if (i == 84580409) {
                    ulcVar = new tlc();
                }
                return (slc) TLObject.TLdeserialize("RequirementToContact", ulcVar, inputSerializedData, i, z);
        }
    }
}
