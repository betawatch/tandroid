// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bgd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ bgd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        uoc uocVar = null;
        duc ducVar = null;
        cuc cucVar = null;
        euc eucVar = null;
        TLObject tmcVar = null;
        fjc fjcVar = null;
        TLObject ancVar = null;
        z3c z3cVar = null;
        qrc qrcVar = null;
        btc btcVar = null;
        rsc rscVar = null;
        wrc wrcVar = null;
        tkc tkcVar = null;
        rkc rkcVar = null;
        c0c c0cVar = null;
        yzb yzbVar = null;
        msb msbVar = null;
        TLObject tLObject = null;
        trc trcVar = null;
        fpc fpcVar = null;
        epc epcVar = null;
        switch (this.a) {
            case 0:
                return roc.a(inputSerializedData, i, z);
            case 1:
                if (-881854424 != i) {
                    int i2 = uoc.a;
                } else {
                    uocVar = new uoc();
                }
                return (uoc) TLObject.TLdeserialize("savedReactionTag", uocVar, inputSerializedData, i, z);
            case 2:
                if (-911191137 != i) {
                    int i3 = epc.a;
                } else {
                    epcVar = new epc();
                }
                return (epc) TLObject.TLdeserialize("searchResultsCalendarPeriod", epcVar, inputSerializedData, i, z);
            case 3:
                if (2137295719 != i) {
                    int i4 = fpc.a;
                } else {
                    fpcVar = new fpc();
                }
                return (fpc) TLObject.TLdeserialize("searchResultPosition", fpcVar, inputSerializedData, i, z);
            case 4:
                if (2109703795 != i) {
                    int i5 = trc.a;
                } else {
                    trcVar = new trc();
                    trcVar.entities = new ArrayList<>();
                }
                return (trc) TLObject.TLdeserialize("sponsoredMessage", trcVar, inputSerializedData, i, z);
            case 5:
                return qoc.a(inputSerializedData, i, z);
            case 6:
                return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
            case 7:
                int i6 = eic.a;
                if (i == -1228133028) {
                    tLObject = new fic();
                } else if (i == 1177089766) {
                    hic hicVar = new hic();
                    hicVar.options = new ArrayList<>();
                    tLObject = hicVar;
                } else if (i == 1959634180) {
                    tLObject = new gic();
                }
                return (eic) TLObject.TLdeserialize("MessagePeerVote", tLObject, inputSerializedData, i, z);
            case 8:
                if (-177732982 != i) {
                    int i7 = msb.a;
                } else {
                    msbVar = new msb();
                }
                return (msb) TLObject.TLdeserialize("bankCardOpenUrl", msbVar, inputSerializedData, i, z);
            case 9:
                if (429997937 != i) {
                    int i8 = yzb.a;
                } else {
                    yzbVar = new yzb();
                }
                return (yzb) TLObject.TLdeserialize("connectedBotStarRef", yzbVar, inputSerializedData, i, z);
            case 10:
                if (819557436 != i) {
                    int i9 = c0c.a;
                } else {
                    c0cVar = new c0c();
                }
                return (c0c) TLObject.TLdeserialize("currencyRate", c0cVar, inputSerializedData, i, z);
            case 11:
                if (-1996951013 != i) {
                    int i10 = rkc.a;
                } else {
                    rkcVar = new rkc();
                }
                return (rkc) TLObject.TLdeserialize("paymentFormMethod", rkcVar, inputSerializedData, i, z);
            case 12:
                if (-842892769 != i) {
                    int i11 = tkc.a;
                } else {
                    tkcVar = new tkc();
                }
                return (tkc) TLObject.TLdeserialize("paymentSavedCredentialsCard", tkcVar, inputSerializedData, i, z);
            case 13:
                return voc.TLdeserialize(inputSerializedData, i, z);
            case 14:
                if (-753154979 != i) {
                    int i12 = wrc.a;
                } else {
                    wrcVar = new wrc();
                }
                return (wrc) TLObject.TLdeserialize("starGiftActiveAuctionState", wrcVar, inputSerializedData, i, z);
            case 15:
                if (1118831432 != i) {
                    int i13 = rsc.a;
                } else {
                    rscVar = new rsc();
                }
                return (rsc) TLObject.TLdeserialize("starGiftAuctionAcquiredGift", rscVar, inputSerializedData, i, z);
            case 16:
                return atc.a(inputSerializedData, i, z);
            case 17:
                return oid.a(inputSerializedData, i, z);
            case 18:
                if (-1712704739 != i) {
                    int i14 = btc.a;
                } else {
                    btcVar = new btc();
                }
                return (btc) TLObject.TLdeserialize("starGiftUpgradePrice", btcVar, inputSerializedData, i, z);
            case 19:
                return ctc.a(inputSerializedData, i, z);
            case 20:
                if (-1239335713 != i) {
                    int i15 = qrc.a;
                } else {
                    qrcVar = new qrc();
                }
                return (qrc) TLObject.TLdeserialize("shippingOption", qrcVar, inputSerializedData, i, z);
            case 21:
                return TL_phone.groupCallDonor.TLdeserialize(inputSerializedData, i, z);
            case 22:
                if (-2132064081 != i) {
                    int i16 = z3c.a;
                } else {
                    z3cVar = new z3c();
                }
                return (z3c) TLObject.TLdeserialize("groupCallStreamChannel", z3cVar, inputSerializedData, i, z);
            case 23:
                return TL_stories.Boost.TLdeserialize(inputSerializedData, i, z);
            case 24:
                int i17 = ymc.a;
                if (i == -1700956192) {
                    ancVar = new anc();
                } else if (i == -1303143084) {
                    ancVar = new zmc();
                }
                return (ymc) TLObject.TLdeserialize("PrepaidGiveaway", ancVar, inputSerializedData, i, z);
            case 25:
                if (-1001897636 != i) {
                    int i18 = fjc.a;
                } else {
                    fjcVar = new fjc();
                }
                return (fjc) TLObject.TLdeserialize("myBoost", fjcVar, inputSerializedData, i, z);
            case 26:
                int i19 = rmc.a;
                if (i == -1974989273) {
                    tmcVar = new tmc();
                } else if (i == -419066241) {
                    tmcVar = new smc();
                }
                return (rmc) TLObject.TLdeserialize("PostInteractionCounters", tmcVar, inputSerializedData, i, z);
            case 27:
                if (-1660637285 != i) {
                    int i20 = euc.a;
                } else {
                    eucVar = new euc();
                }
                return (euc) TLObject.TLdeserialize("statsGroupTopPoster", eucVar, inputSerializedData, i, z);
            case 28:
                if (-682079097 != i) {
                    int i21 = cuc.a;
                } else {
                    cucVar = new cuc();
                }
                return (cuc) TLObject.TLdeserialize("statsGroupTopAdmin", cucVar, inputSerializedData, i, z);
            default:
                if (1398765469 != i) {
                    int i22 = duc.a;
                } else {
                    ducVar = new duc();
                }
                return (duc) TLObject.TLdeserialize("statsGroupTopInviter", ducVar, inputSerializedData, i, z);
        }
    }
}
