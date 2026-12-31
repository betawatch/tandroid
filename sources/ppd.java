// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ppd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ ppd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject oqcVar = null;
        lzc lzcVar = null;
        kzc kzcVar = null;
        mzc mzcVar = null;
        TLObject ppcVar = null;
        djc djcVar = null;
        TLObject wpcVar = null;
        TLObject ilbVar = null;
        czb czbVar = null;
        uyb uybVar = null;
        zvc zvcVar = null;
        lxc lxcVar = null;
        bxc bxcVar = null;
        gwc gwcVar = null;
        iwc iwcVar = null;
        anc ancVar = null;
        ymc ymcVar = null;
        mub mubVar = null;
        iub iubVar = null;
        clb clbVar = null;
        switch (this.a) {
            case 0:
                return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
            case 1:
                int i2 = ugc.a;
                if (i == -1228133028) {
                    tLObject = new vgc();
                } else if (i == 1177089766) {
                    xgc xgcVar = new xgc();
                    xgcVar.options = new ArrayList<>();
                    tLObject = xgcVar;
                } else if (i == 1959634180) {
                    tLObject = new wgc();
                }
                return (ugc) TLObject.TLdeserialize("MessagePeerVote", tLObject, inputSerializedData, i, z);
            case 2:
                if (-177732982 != i) {
                    int i3 = clb.a;
                } else {
                    clbVar = new clb();
                }
                return (clb) TLObject.TLdeserialize("bankCardOpenUrl", clbVar, inputSerializedData, i, z);
            case 3:
                if (429997937 != i) {
                    int i4 = iub.a;
                } else {
                    iubVar = new iub();
                }
                return (iub) TLObject.TLdeserialize("connectedBotStarRef", iubVar, inputSerializedData, i, z);
            case 4:
                if (819557436 != i) {
                    int i5 = mub.a;
                } else {
                    mubVar = new mub();
                }
                return (mub) TLObject.TLdeserialize("currencyRate", mubVar, inputSerializedData, i, z);
            case 5:
                if (-1996951013 != i) {
                    int i6 = ymc.a;
                } else {
                    ymcVar = new ymc();
                }
                return (ymc) TLObject.TLdeserialize("paymentFormMethod", ymcVar, inputSerializedData, i, z);
            case 6:
                if (-842892769 != i) {
                    int i7 = anc.a;
                } else {
                    ancVar = new anc();
                }
                return (anc) TLObject.TLdeserialize("paymentSavedCredentialsCard", ancVar, inputSerializedData, i, z);
            case 7:
                return fwc.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (783398488 != i) {
                    int i8 = iwc.a;
                } else {
                    iwcVar = new iwc();
                }
                return (iwc) TLObject.TLdeserialize("starGiftAttributeCounter", iwcVar, inputSerializedData, i, z);
            case 9:
                return etc.TLdeserialize(inputSerializedData, i, z);
            case 10:
                if (-753154979 != i) {
                    int i9 = gwc.a;
                } else {
                    gwcVar = new gwc();
                }
                return (gwc) TLObject.TLdeserialize("starGiftActiveAuctionState", gwcVar, inputSerializedData, i, z);
            case 11:
                if (1118831432 != i) {
                    int i10 = bxc.a;
                } else {
                    bxcVar = new bxc();
                }
                return (bxc) TLObject.TLdeserialize("starGiftAuctionAcquiredGift", bxcVar, inputSerializedData, i, z);
            case 12:
                return kxc.a(inputSerializedData, i, z);
            case 13:
                return grd.a(inputSerializedData, i, z);
            case 14:
                if (-1712704739 != i) {
                    int i11 = lxc.a;
                } else {
                    lxcVar = new lxc();
                }
                return (lxc) TLObject.TLdeserialize("starGiftUpgradePrice", lxcVar, inputSerializedData, i, z);
            case 15:
                return fyc.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return kyc.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return wxc.a(inputSerializedData, i, z);
            case 18:
                if (-1239335713 != i) {
                    int i12 = zvc.a;
                } else {
                    zvcVar = new zvc();
                }
                return (zvc) TLObject.TLdeserialize("shippingOption", zvcVar, inputSerializedData, i, z);
            case 19:
                if (-297595771 != i) {
                    int i13 = uyb.a;
                } else {
                    uybVar = new uyb();
                }
                return (uyb) TLObject.TLdeserialize("groupCallDonor", uybVar, inputSerializedData, i, z);
            case 20:
                if (-2132064081 != i) {
                    int i14 = czb.a;
                } else {
                    czbVar = new czb();
                }
                return (czb) TLObject.TLdeserialize("groupCallStreamChannel", czbVar, inputSerializedData, i, z);
            case 21:
                int i15 = glb.a;
                if (i == 706514033) {
                    ilbVar = new ilb();
                } else if (i == 1262359766) {
                    ilbVar = new hlb();
                }
                return (glb) TLObject.TLdeserialize("Boost", ilbVar, inputSerializedData, i, z);
            case 22:
                int i16 = upc.a;
                if (i == -1700956192) {
                    wpcVar = new wpc();
                } else if (i == -1303143084) {
                    wpcVar = new vpc();
                }
                return (upc) TLObject.TLdeserialize("PrepaidGiveaway", wpcVar, inputSerializedData, i, z);
            case 23:
                if (-1001897636 != i) {
                    int i17 = djc.a;
                } else {
                    djcVar = new djc();
                }
                return (djc) TLObject.TLdeserialize("myBoost", djcVar, inputSerializedData, i, z);
            case 24:
                int i18 = npc.a;
                if (i == -1974989273) {
                    ppcVar = new ppc();
                } else if (i == -419066241) {
                    ppcVar = new opc();
                }
                return (npc) TLObject.TLdeserialize("PostInteractionCounters", ppcVar, inputSerializedData, i, z);
            case 25:
                if (-1660637285 != i) {
                    int i19 = mzc.a;
                } else {
                    mzcVar = new mzc();
                }
                return (mzc) TLObject.TLdeserialize("statsGroupTopPoster", mzcVar, inputSerializedData, i, z);
            case 26:
                if (-682079097 != i) {
                    int i20 = kzc.a;
                } else {
                    kzcVar = new kzc();
                }
                return (kzc) TLObject.TLdeserialize("statsGroupTopAdmin", kzcVar, inputSerializedData, i, z);
            case 27:
                if (1398765469 != i) {
                    int i21 = lzc.a;
                } else {
                    lzcVar = new lzc();
                }
                return (lzc) TLObject.TLdeserialize("statsGroupTopInviter", lzcVar, inputSerializedData, i, z);
            case 28:
                int i22 = mqc.a;
                if (i == -302797360) {
                    oqcVar = new oqc();
                } else if (i == 32685898) {
                    oqcVar = new nqc();
                }
                return (mqc) TLObject.TLdeserialize("PublicForward", oqcVar, inputSerializedData, i, z);
            default:
                return c0d.a(inputSerializedData, i, z);
        }
    }
}
