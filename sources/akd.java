// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class akd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ akd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        wld wldVar = null;
        TLObject mocVar = null;
        mtc mtcVar = null;
        etc etcVar = null;
        dtc dtcVar = null;
        umc umcVar = null;
        ujc ujcVar = null;
        l4d l4dVar = null;
        pvc pvcVar = null;
        i0c i0cVar = null;
        lgd lgdVar = null;
        wnc wncVar = null;
        fdc fdcVar = null;
        b0c b0cVar = null;
        psb psbVar = null;
        x4d x4dVar = null;
        kvc kvcVar = null;
        i3c i3cVar = null;
        switch (this.a) {
            case 0:
                int i2 = qnc.a;
                if (i == -302797360) {
                    tLObject = new snc();
                } else if (i == 32685898) {
                    tLObject = new rnc();
                }
                return (qnc) TLObject.TLdeserialize("PublicForward", tLObject, inputSerializedData, i, z);
            case 1:
                return puc.a(inputSerializedData, i, z);
            case 2:
                return flc.TLdeserialize(inputSerializedData, i, z);
            case 3:
                if (-394605632 != i) {
                    int i3 = i3c.a;
                } else {
                    i3cVar = new i3c();
                }
                return (i3c) TLObject.TLdeserialize("foundStory", i3cVar, inputSerializedData, i, z);
            case 4:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return vuc.a(inputSerializedData, i, z);
            case 6:
                return h2c.a(inputSerializedData, i, z);
            case 7:
                return f3c.a(inputSerializedData, i, z);
            case 8:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 9:
                if (-1587575533 != i) {
                    int i4 = kvc.a;
                } else {
                    kvcVar = new kvc();
                }
                return (kvc) TLObject.TLdeserialize("tonConnectRequest", kvcVar, inputSerializedData, i, z);
            case 10:
                return lvc.a(inputSerializedData, i, z);
            case 11:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (-25628980 != i) {
                    int i5 = x4d.a;
                } else {
                    x4dVar = new x4d();
                }
                return (x4d) TLObject.TLdeserialize("walletUserAddress", x4dVar, inputSerializedData, i, z);
            case 13:
                if (i == -1720552011) {
                    psbVar = psb.b;
                } else if (i == -1132882121) {
                    psbVar = psb.a;
                }
                if (psbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "Bool", i, z);
                }
                return psbVar;
            case 14:
                if (383348795 != i) {
                    int i6 = b0c.a;
                } else {
                    b0cVar = new b0c();
                }
                return (b0c) TLObject.TLdeserialize("contactStatus", b0cVar, inputSerializedData, i, z);
            case 15:
                if (-288727837 != i) {
                    int i7 = fdc.a;
                } else {
                    fdcVar = new fdc();
                }
                return (fdc) TLObject.TLdeserialize("langPackLanguage", fdcVar, inputSerializedData, i, z);
            case 16:
                return x2c.a(inputSerializedData, i, z);
            case 17:
                if (1246753138 != i) {
                    int i8 = wnc.a;
                } else {
                    wncVar = new wnc();
                }
                return (wnc) TLObject.TLdeserialize("readParticipantDate", wncVar, inputSerializedData, i, z);
            case 18:
                if (-398136321 != i) {
                    int i9 = lgd.a;
                } else {
                    lgdVar = new lgd();
                }
                return (lgd) TLObject.TLdeserialize("messages.searchCounter", lgdVar, inputSerializedData, i, z);
            case 19:
                if (2004110666 != i) {
                    int i10 = i0c.a;
                } else {
                    i0cVar = new i0c();
                }
                return (i0c) TLObject.TLdeserialize("dialogFilterSuggested", i0cVar, inputSerializedData, i, z);
            case 20:
                if (12676885 != i) {
                    int i11 = pvc.a;
                } else {
                    pvcVar = new pvc();
                }
                return (pvc) TLObject.TLdeserialize("transcriptionModel", pvcVar, inputSerializedData, i, z);
            case 21:
                if (389459662 != i) {
                    int i12 = l4d.a;
                } else {
                    l4dVar = new l4d();
                }
                return (l4d) TLObject.TLdeserialize("voipModel", l4dVar, inputSerializedData, i, z);
            case 22:
                if (230847874 != i) {
                    int i13 = ujc.a;
                } else {
                    ujcVar = new ujc();
                    ujcVar.crypto_currencies = new ArrayList<>();
                }
                return (ujc) TLObject.TLdeserialize("onrampProviderInfo", ujcVar, inputSerializedData, i, z);
            case 23:
                if (629052971 != i) {
                    int i14 = umc.a;
                } else {
                    umcVar = new umc();
                }
                return (umc) TLObject.TLdeserialize("premiumGiftCodeOption", umcVar, inputSerializedData, i, z);
            case 24:
                if (1577421297 != i) {
                    int i15 = dtc.a;
                } else {
                    dtcVar = new dtc();
                }
                return (dtc) TLObject.TLdeserialize("starsGiftOption", dtcVar, inputSerializedData, i, z);
            case 25:
                if (-1798404822 != i) {
                    int i16 = etc.a;
                } else {
                    etcVar = new etc();
                    etcVar.winners = new ArrayList<>();
                }
                return (etc) TLObject.TLdeserialize("starsGiveawayOption", etcVar, inputSerializedData, i, z);
            case 26:
                if (198776256 != i) {
                    int i17 = mtc.a;
                } else {
                    mtcVar = new mtc();
                }
                return (mtc) TLObject.TLdeserialize("starsTopupOption", mtcVar, inputSerializedData, i, z);
            case 27:
                return doc.a(inputSerializedData, i, z);
            case 28:
                int i18 = koc.a;
                if (i == -1258914157) {
                    mocVar = new moc();
                } else if (i == -444472087) {
                    mocVar = new noc();
                } else if (i == 84580409) {
                    mocVar = new loc();
                }
                return (koc) TLObject.TLdeserialize("RequirementToContact", mocVar, inputSerializedData, i, z);
            default:
                if (-103410961 != i) {
                    int i19 = wld.a;
                } else {
                    wldVar = new wld();
                }
                return (wld) TLObject.TLdeserialize("wallet.holderDc", wldVar, inputSerializedData, i, z);
        }
    }
}
