// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kmd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ kmd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        wvc wvcVar = null;
        ixc ixcVar = null;
        ywc ywcVar = null;
        dwc dwcVar = null;
        TLObject tLObject2 = null;
        fwc fwcVar = null;
        xlc xlcVar = null;
        vlc vlcVar = null;
        upb upbVar = null;
        opb opbVar = null;
        ufb ufbVar = null;
        TLObject tLObject3 = null;
        zvc zvcVar = null;
        gtc gtcVar = null;
        ftc ftcVar = null;
        atc atcVar = null;
        kgc kgcVar = null;
        uhc uhcVar = null;
        switch (this.a) {
            case 0:
                return krb.a(inputSerializedData, i, z);
            case 1:
                int i2 = mtb.a;
                if (i == -2133693241) {
                    tLObject = new otb();
                } else if (i == 154914612) {
                    tLObject = new ptb();
                } else if (i == 2056961449) {
                    tLObject = new ntb();
                }
                return (mtb) TLObject.TLdeserialize("EmojiGroup", tLObject, inputSerializedData, i, z);
            case 2:
                return cvb.a(inputSerializedData, i, z);
            case 3:
                if (1653379620 != i) {
                    int i3 = uhc.a;
                } else {
                    uhcVar = new uhc();
                }
                return (uhc) TLObject.TLdeserialize("missingInvitee", uhcVar, inputSerializedData, i, z);
            case 4:
                if (1163625789 != i) {
                    int i4 = kgc.a;
                } else {
                    kgcVar = new kgc();
                }
                return (kgc) TLObject.TLdeserialize("messageViews", kgcVar, inputSerializedData, i, z);
            case 5:
                return xsc.a(inputSerializedData, i, z);
            case 6:
                if (-881854424 != i) {
                    int i5 = atc.a;
                } else {
                    atcVar = new atc();
                }
                return (atc) TLObject.TLdeserialize("savedReactionTag", atcVar, inputSerializedData, i, z);
            case 7:
                if (-911191137 != i) {
                    int i6 = ftc.a;
                } else {
                    ftcVar = new ftc();
                }
                return (ftc) TLObject.TLdeserialize("searchResultsCalendarPeriod", ftcVar, inputSerializedData, i, z);
            case 8:
                if (2137295719 != i) {
                    int i7 = gtc.a;
                } else {
                    gtcVar = new gtc();
                }
                return (gtc) TLObject.TLdeserialize("searchResultPosition", gtcVar, inputSerializedData, i, z);
            case 9:
                if (2109703795 != i) {
                    int i8 = zvc.a;
                } else {
                    zvcVar = new zvc();
                    zvcVar.entities = new ArrayList<>();
                }
                return (zvc) TLObject.TLdeserialize("sponsoredMessage", zvcVar, inputSerializedData, i, z);
            case 10:
                return prc.a(inputSerializedData, i, z);
            case 11:
                return h1d.a(inputSerializedData, i, z);
            case 12:
                int i9 = ofc.a;
                if (i == -1228133028) {
                    tLObject3 = new pfc();
                } else if (i == 1177089766) {
                    rfc rfcVar = new rfc();
                    rfcVar.options = new ArrayList<>();
                    tLObject3 = rfcVar;
                } else if (i == 1959634180) {
                    tLObject3 = new qfc();
                }
                return (ofc) TLObject.TLdeserialize("MessagePeerVote", tLObject3, inputSerializedData, i, z);
            case 13:
                if (-177732982 != i) {
                    int i10 = ufb.a;
                } else {
                    ufbVar = new ufb();
                }
                return (ufb) TLObject.TLdeserialize("bankCardOpenUrl", ufbVar, inputSerializedData, i, z);
            case 14:
                if (429997937 != i) {
                    int i11 = opb.a;
                } else {
                    opbVar = new opb();
                }
                return (opb) TLObject.TLdeserialize("connectedBotStarRef", opbVar, inputSerializedData, i, z);
            case 15:
                if (819557436 != i) {
                    int i12 = upb.a;
                } else {
                    upbVar = new upb();
                }
                return (upb) TLObject.TLdeserialize("currencyRate", upbVar, inputSerializedData, i, z);
            case 16:
                if (-1996951013 != i) {
                    int i13 = vlc.a;
                } else {
                    vlcVar = new vlc();
                }
                return (vlc) TLObject.TLdeserialize("paymentFormMethod", vlcVar, inputSerializedData, i, z);
            case 17:
                if (-842892769 != i) {
                    int i14 = xlc.a;
                } else {
                    xlcVar = new xlc();
                }
                return (xlc) TLObject.TLdeserialize("paymentSavedCredentialsCard", xlcVar, inputSerializedData, i, z);
            case 18:
                return cwc.a(inputSerializedData, i, z);
            case 19:
                if (783398488 != i) {
                    int i15 = fwc.a;
                } else {
                    fwcVar = new fwc();
                }
                return (fwc) TLObject.TLdeserialize("starGiftAttributeCounter", fwcVar, inputSerializedData, i, z);
            case 20:
                int i16 = btc.a;
                switch (i) {
                    case -1987861422:
                        tLObject2 = new dtc((byte) 4);
                        break;
                    case -539360103:
                        tLObject2 = new dtc((byte) 1);
                        break;
                    case -355041186:
                        tLObject2 = new dtc((byte) 5);
                        break;
                    case 430552434:
                        tLObject2 = new dtc((byte) 3);
                        break;
                    case 514213599:
                        tLObject2 = new dtc((byte) 2);
                        break;
                    case 1105150972:
                        tLObject2 = new ctc();
                        break;
                    case 1616305061:
                        tLObject2 = new dtc((byte) 0);
                        break;
                }
                return (btc) TLObject.TLdeserialize("SavedStarGift", tLObject2, inputSerializedData, i, z);
            case 21:
                if (-753154979 != i) {
                    int i17 = dwc.a;
                } else {
                    dwcVar = new dwc();
                }
                return (dwc) TLObject.TLdeserialize("starGiftActiveAuctionState", dwcVar, inputSerializedData, i, z);
            case 22:
                if (1118831432 != i) {
                    int i18 = ywc.a;
                } else {
                    ywcVar = new ywc();
                }
                return (ywc) TLObject.TLdeserialize("starGiftAuctionAcquiredGift", ywcVar, inputSerializedData, i, z);
            case 23:
                return hxc.a(inputSerializedData, i, z);
            case 24:
                return lrd.a(inputSerializedData, i, z);
            case 25:
                if (-1712704739 != i) {
                    int i19 = ixc.a;
                } else {
                    ixcVar = new ixc();
                }
                return (ixc) TLObject.TLdeserialize("starGiftUpgradePrice", ixcVar, inputSerializedData, i, z);
            case 26:
                return iyc.a(inputSerializedData, i, z);
            case 27:
                return nyc.a(inputSerializedData, i, z);
            case 28:
                return zxc.a(inputSerializedData, i, z);
            default:
                if (-1239335713 != i) {
                    int i20 = wvc.a;
                } else {
                    wvcVar = new wvc();
                }
                return (wvc) TLObject.TLdeserialize("shippingOption", wvcVar, inputSerializedData, i, z);
        }
    }
}
