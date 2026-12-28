// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ncd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ ncd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        zfc zfcVar = null;
        krc krcVar = null;
        mrc mrcVar = null;
        TLObject bkcVar = null;
        ngc ngcVar = null;
        TLObject ikcVar = null;
        i1c i1cVar = null;
        yoc yocVar = null;
        jqc jqcVar = null;
        zpc zpcVar = null;
        epc epcVar = null;
        bic bicVar = null;
        zhc zhcVar = null;
        uxb uxbVar = null;
        qxb qxbVar = null;
        eqb eqbVar = null;
        TLObject tLObject = null;
        bpc bpcVar = null;
        nmc nmcVar = null;
        mmc mmcVar = null;
        cmc cmcVar = null;
        switch (this.a) {
            case 0:
                if (1163625789 != i) {
                    int i2 = zfc.a;
                } else {
                    zfcVar = new zfc();
                }
                return (zfc) TLObject.TLdeserialize("messageViews", zfcVar, inputSerializedData, i, z);
            case 1:
                return zlc.a(inputSerializedData, i, z);
            case 2:
                if (-881854424 != i) {
                    int i3 = cmc.a;
                } else {
                    cmcVar = new cmc();
                }
                return (cmc) TLObject.TLdeserialize("savedReactionTag", cmcVar, inputSerializedData, i, z);
            case 3:
                if (-911191137 != i) {
                    int i4 = mmc.a;
                } else {
                    mmcVar = new mmc();
                }
                return (mmc) TLObject.TLdeserialize("searchResultsCalendarPeriod", mmcVar, inputSerializedData, i, z);
            case 4:
                if (2137295719 != i) {
                    int i5 = nmc.a;
                } else {
                    nmcVar = new nmc();
                }
                return (nmc) TLObject.TLdeserialize("searchResultPosition", nmcVar, inputSerializedData, i, z);
            case 5:
                if (2109703795 != i) {
                    int i6 = bpc.a;
                } else {
                    bpcVar = new bpc();
                    bpcVar.entities = new ArrayList<>();
                }
                return (bpc) TLObject.TLdeserialize("sponsoredMessage", bpcVar, inputSerializedData, i, z);
            case 6:
                return ylc.a(inputSerializedData, i, z);
            case 7:
                return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
            case 8:
                int i7 = mfc.a;
                if (i == -1228133028) {
                    tLObject = new nfc();
                } else if (i == 1177089766) {
                    pfc pfcVar = new pfc();
                    pfcVar.options = new ArrayList<>();
                    tLObject = pfcVar;
                } else if (i == 1959634180) {
                    tLObject = new ofc();
                }
                return (mfc) TLObject.TLdeserialize("MessagePeerVote", tLObject, inputSerializedData, i, z);
            case 9:
                if (-177732982 != i) {
                    int i8 = eqb.a;
                } else {
                    eqbVar = new eqb();
                }
                return (eqb) TLObject.TLdeserialize("bankCardOpenUrl", eqbVar, inputSerializedData, i, z);
            case 10:
                if (429997937 != i) {
                    int i9 = qxb.a;
                } else {
                    qxbVar = new qxb();
                }
                return (qxb) TLObject.TLdeserialize("connectedBotStarRef", qxbVar, inputSerializedData, i, z);
            case 11:
                if (819557436 != i) {
                    int i10 = uxb.a;
                } else {
                    uxbVar = new uxb();
                }
                return (uxb) TLObject.TLdeserialize("currencyRate", uxbVar, inputSerializedData, i, z);
            case 12:
                if (-1996951013 != i) {
                    int i11 = zhc.a;
                } else {
                    zhcVar = new zhc();
                }
                return (zhc) TLObject.TLdeserialize("paymentFormMethod", zhcVar, inputSerializedData, i, z);
            case 13:
                if (-842892769 != i) {
                    int i12 = bic.a;
                } else {
                    bicVar = new bic();
                }
                return (bic) TLObject.TLdeserialize("paymentSavedCredentialsCard", bicVar, inputSerializedData, i, z);
            case 14:
                return dmc.TLdeserialize(inputSerializedData, i, z);
            case 15:
                if (-753154979 != i) {
                    int i13 = epc.a;
                } else {
                    epcVar = new epc();
                }
                return (epc) TLObject.TLdeserialize("starGiftActiveAuctionState", epcVar, inputSerializedData, i, z);
            case 16:
                if (1118831432 != i) {
                    int i14 = zpc.a;
                } else {
                    zpcVar = new zpc();
                }
                return (zpc) TLObject.TLdeserialize("starGiftAuctionAcquiredGift", zpcVar, inputSerializedData, i, z);
            case 17:
                return iqc.a(inputSerializedData, i, z);
            case 18:
                return ufd.a(inputSerializedData, i, z);
            case 19:
                if (-1712704739 != i) {
                    int i15 = jqc.a;
                } else {
                    jqcVar = new jqc();
                }
                return (jqc) TLObject.TLdeserialize("starGiftUpgradePrice", jqcVar, inputSerializedData, i, z);
            case 20:
                return kqc.a(inputSerializedData, i, z);
            case 21:
                if (-1239335713 != i) {
                    int i16 = yoc.a;
                } else {
                    yocVar = new yoc();
                }
                return (yoc) TLObject.TLdeserialize("shippingOption", yocVar, inputSerializedData, i, z);
            case 22:
                return TL_phone.groupCallDonor.TLdeserialize(inputSerializedData, i, z);
            case 23:
                if (-2132064081 != i) {
                    int i17 = i1c.a;
                } else {
                    i1cVar = new i1c();
                }
                return (i1c) TLObject.TLdeserialize("groupCallStreamChannel", i1cVar, inputSerializedData, i, z);
            case 24:
                return TL_stories.Boost.TLdeserialize(inputSerializedData, i, z);
            case 25:
                int i18 = gkc.a;
                if (i == -1700956192) {
                    ikcVar = new ikc();
                } else if (i == -1303143084) {
                    ikcVar = new hkc();
                }
                return (gkc) TLObject.TLdeserialize("PrepaidGiveaway", ikcVar, inputSerializedData, i, z);
            case 26:
                if (-1001897636 != i) {
                    int i19 = ngc.a;
                } else {
                    ngcVar = new ngc();
                }
                return (ngc) TLObject.TLdeserialize("myBoost", ngcVar, inputSerializedData, i, z);
            case 27:
                int i20 = zjc.a;
                if (i == -1974989273) {
                    bkcVar = new bkc();
                } else if (i == -419066241) {
                    bkcVar = new akc();
                }
                return (zjc) TLObject.TLdeserialize("PostInteractionCounters", bkcVar, inputSerializedData, i, z);
            case 28:
                if (-1660637285 != i) {
                    int i21 = mrc.a;
                } else {
                    mrcVar = new mrc();
                }
                return (mrc) TLObject.TLdeserialize("statsGroupTopPoster", mrcVar, inputSerializedData, i, z);
            default:
                if (-682079097 != i) {
                    int i22 = krc.a;
                } else {
                    krcVar = new krc();
                }
                return (krc) TLObject.TLdeserialize("statsGroupTopAdmin", krcVar, inputSerializedData, i, z);
        }
    }
}
