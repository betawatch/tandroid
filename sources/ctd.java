// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ctd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ ctd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        jyb jybVar = null;
        TLObject prcVar = null;
        jyc jycVar = null;
        byc bycVar = null;
        ayc aycVar = null;
        qpc qpcVar = null;
        sjc sjcVar = null;
        hbd hbdVar = null;
        y1d y1dVar = null;
        sub subVar = null;
        uod uodVar = null;
        zqc zqcVar = null;
        k9c k9cVar = null;
        lub lubVar = null;
        flb flbVar = null;
        mcd mcdVar = null;
        t1d t1dVar = null;
        vud vudVar = null;
        pud pudVar = null;
        TLObject q0dVar = null;
        switch (this.a) {
            case 0:
                return qnc.TLdeserialize(inputSerializedData, i, z);
            case 1:
                if (-394605632 != i) {
                    int i2 = jyb.a;
                } else {
                    jybVar = new jyb();
                }
                return (jyb) TLObject.TLdeserialize("foundStory", jybVar, inputSerializedData, i, z);
            case 2:
                int i3 = o0d.a;
                if (i == -1146411453) {
                    q0dVar = new q0d();
                } else if (i == -808644845) {
                    q0dVar = new r0d();
                } else if (i == 1620104917) {
                    q0dVar = new p0d();
                }
                return (o0d) TLObject.TLdeserialize("StoryReaction", q0dVar, inputSerializedData, i, z);
            case 3:
                return x0d.a(inputSerializedData, i, z);
            case 4:
                return s0d.a(inputSerializedData, i, z);
            case 5:
                return cxb.a(inputSerializedData, i, z);
            case 6:
                return cyb.a(inputSerializedData, i, z);
            case 7:
                if (-218035014 != i) {
                    int i4 = pud.a;
                } else {
                    pudVar = new pud();
                }
                return (pud) TLObject.TLdeserialize("wallet.cardSticker", pudVar, inputSerializedData, i, z);
            case 8:
                if (1277096206 != i) {
                    int i5 = vud.a;
                } else {
                    vudVar = new vud();
                }
                return (vud) TLObject.TLdeserialize("wallet.nftAttribute", vudVar, inputSerializedData, i, z);
            case 9:
                return wud.a(inputSerializedData, i, z);
            case 10:
                if (-1587575533 != i) {
                    int i6 = t1d.a;
                } else {
                    t1dVar = new t1d();
                }
                return (t1d) TLObject.TLdeserialize("tonConnectRequest", t1dVar, inputSerializedData, i, z);
            case 11:
                return u1d.a(inputSerializedData, i, z);
            case 12:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (-25628980 != i) {
                    int i7 = mcd.a;
                } else {
                    mcdVar = new mcd();
                }
                return (mcd) TLObject.TLdeserialize("walletUserAddress", mcdVar, inputSerializedData, i, z);
            case 14:
                if (i == -1720552011) {
                    flbVar = flb.b;
                } else if (i == -1132882121) {
                    flbVar = flb.a;
                }
                if (flbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "Bool", i, z);
                }
                return flbVar;
            case 15:
                if (383348795 != i) {
                    int i8 = lub.a;
                } else {
                    lubVar = new lub();
                }
                return (lub) TLObject.TLdeserialize("contactStatus", lubVar, inputSerializedData, i, z);
            case 16:
                if (-288727837 != i) {
                    int i9 = k9c.a;
                } else {
                    k9cVar = new k9c();
                }
                return (k9c) TLObject.TLdeserialize("langPackLanguage", k9cVar, inputSerializedData, i, z);
            case 17:
                return uxb.a(inputSerializedData, i, z);
            case 18:
                if (1246753138 != i) {
                    int i10 = zqc.a;
                } else {
                    zqcVar = new zqc();
                }
                return (zqc) TLObject.TLdeserialize("readParticipantDate", zqcVar, inputSerializedData, i, z);
            case 19:
                if (-398136321 != i) {
                    int i11 = uod.a;
                } else {
                    uodVar = new uod();
                }
                return (uod) TLObject.TLdeserialize("messages.searchCounter", uodVar, inputSerializedData, i, z);
            case 20:
                if (2004110666 != i) {
                    int i12 = sub.a;
                } else {
                    subVar = new sub();
                }
                return (sub) TLObject.TLdeserialize("dialogFilterSuggested", subVar, inputSerializedData, i, z);
            case 21:
                if (12676885 != i) {
                    int i13 = y1d.a;
                } else {
                    y1dVar = new y1d();
                }
                return (y1d) TLObject.TLdeserialize("transcriptionModel", y1dVar, inputSerializedData, i, z);
            case 22:
                if (389459662 != i) {
                    int i14 = hbd.a;
                } else {
                    hbdVar = new hbd();
                }
                return (hbd) TLObject.TLdeserialize("voipModel", hbdVar, inputSerializedData, i, z);
            case 23:
                if (230847874 != i) {
                    int i15 = sjc.a;
                } else {
                    sjcVar = new sjc();
                    sjcVar.crypto_currencies = new ArrayList<>();
                }
                return (sjc) TLObject.TLdeserialize("onrampProviderInfo", sjcVar, inputSerializedData, i, z);
            case 24:
                if (629052971 != i) {
                    int i16 = qpc.a;
                } else {
                    qpcVar = new qpc();
                }
                return (qpc) TLObject.TLdeserialize("premiumGiftCodeOption", qpcVar, inputSerializedData, i, z);
            case 25:
                if (1577421297 != i) {
                    int i17 = ayc.a;
                } else {
                    aycVar = new ayc();
                }
                return (ayc) TLObject.TLdeserialize("starsGiftOption", aycVar, inputSerializedData, i, z);
            case 26:
                if (-1798404822 != i) {
                    int i18 = byc.a;
                } else {
                    bycVar = new byc();
                    bycVar.winners = new ArrayList<>();
                }
                return (byc) TLObject.TLdeserialize("starsGiveawayOption", bycVar, inputSerializedData, i, z);
            case 27:
                if (198776256 != i) {
                    int i19 = jyc.a;
                } else {
                    jycVar = new jyc();
                }
                return (jyc) TLObject.TLdeserialize("starsTopupOption", jycVar, inputSerializedData, i, z);
            case 28:
                return grc.a(inputSerializedData, i, z);
            default:
                int i20 = nrc.a;
                if (i == -1258914157) {
                    prcVar = new prc();
                } else if (i == -444472087) {
                    prcVar = new qrc();
                } else if (i == 84580409) {
                    prcVar = new orc();
                }
                return (nrc) TLObject.TLdeserialize("RequirementToContact", prcVar, inputSerializedData, i, z);
        }
    }
}
