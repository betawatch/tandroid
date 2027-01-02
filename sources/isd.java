// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class isd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ isd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        mwb mwbVar = null;
        iqc iqcVar = null;
        f8c f8cVar = null;
        tpb tpbVar = null;
        xfb xfbVar = null;
        qcd qcdVar = null;
        x1d x1dVar = null;
        avd avdVar = null;
        uud uudVar = null;
        TLObject v0dVar = null;
        bwb bwbVar = null;
        TLObject xpcVar = null;
        ozc ozcVar = null;
        nzc nzcVar = null;
        pzc pzcVar = null;
        TLObject yocVar = null;
        vhc vhcVar = null;
        TLObject fpcVar = null;
        TLObject agbVar = null;
        uwb uwbVar = null;
        switch (this.a) {
            case 0:
                if (-297595771 != i) {
                    int i2 = mwb.a;
                } else {
                    mwbVar = new mwb();
                }
                return (mwb) TLObject.TLdeserialize("groupCallDonor", mwbVar, inputSerializedData, i, z);
            case 1:
                if (-2132064081 != i) {
                    int i3 = uwb.a;
                } else {
                    uwbVar = new uwb();
                }
                return (uwb) TLObject.TLdeserialize("groupCallStreamChannel", uwbVar, inputSerializedData, i, z);
            case 2:
                int i4 = yfb.a;
                if (i == 706514033) {
                    agbVar = new agb();
                } else if (i == 1262359766) {
                    agbVar = new zfb();
                }
                return (yfb) TLObject.TLdeserialize("Boost", agbVar, inputSerializedData, i, z);
            case 3:
                int i5 = dpc.a;
                if (i == -1700956192) {
                    fpcVar = new fpc();
                } else if (i == -1303143084) {
                    fpcVar = new epc();
                }
                return (dpc) TLObject.TLdeserialize("PrepaidGiveaway", fpcVar, inputSerializedData, i, z);
            case 4:
                if (-1001897636 != i) {
                    int i6 = vhc.a;
                } else {
                    vhcVar = new vhc();
                }
                return (vhc) TLObject.TLdeserialize("myBoost", vhcVar, inputSerializedData, i, z);
            case 5:
                int i7 = woc.a;
                if (i == -1974989273) {
                    yocVar = new yoc();
                } else if (i == -419066241) {
                    yocVar = new xoc();
                }
                return (woc) TLObject.TLdeserialize("PostInteractionCounters", yocVar, inputSerializedData, i, z);
            case 6:
                if (-1660637285 != i) {
                    int i8 = pzc.a;
                } else {
                    pzcVar = new pzc();
                }
                return (pzc) TLObject.TLdeserialize("statsGroupTopPoster", pzcVar, inputSerializedData, i, z);
            case 7:
                if (-682079097 != i) {
                    int i9 = nzc.a;
                } else {
                    nzcVar = new nzc();
                }
                return (nzc) TLObject.TLdeserialize("statsGroupTopAdmin", nzcVar, inputSerializedData, i, z);
            case 8:
                if (1398765469 != i) {
                    int i10 = ozc.a;
                } else {
                    ozcVar = new ozc();
                }
                return (ozc) TLObject.TLdeserialize("statsGroupTopInviter", ozcVar, inputSerializedData, i, z);
            case 9:
                int i11 = vpc.a;
                if (i == -302797360) {
                    xpcVar = new xpc();
                } else if (i == 32685898) {
                    xpcVar = new wpc();
                }
                return (vpc) TLObject.TLdeserialize("PublicForward", xpcVar, inputSerializedData, i, z);
            case 10:
                return g0d.a(inputSerializedData, i, z);
            case 11:
                return nmc.a(inputSerializedData, i, z);
            case 12:
                if (-394605632 != i) {
                    int i12 = bwb.a;
                } else {
                    bwbVar = new bwb();
                }
                return (bwb) TLObject.TLdeserialize("foundStory", bwbVar, inputSerializedData, i, z);
            case 13:
                int i13 = t0d.a;
                if (i == -1146411453) {
                    v0dVar = new v0d();
                } else if (i == -808644845) {
                    v0dVar = new w0d();
                } else if (i == 1620104917) {
                    v0dVar = new u0d();
                }
                return (t0d) TLObject.TLdeserialize("StoryReaction", v0dVar, inputSerializedData, i, z);
            case 14:
                return c1d.a(inputSerializedData, i, z);
            case 15:
                return x0d.a(inputSerializedData, i, z);
            case 16:
                return uub.a(inputSerializedData, i, z);
            case 17:
                return uvb.a(inputSerializedData, i, z);
            case 18:
                if (-218035014 != i) {
                    int i14 = uud.a;
                } else {
                    uudVar = new uud();
                }
                return (uud) TLObject.TLdeserialize("wallet.cardSticker", uudVar, inputSerializedData, i, z);
            case 19:
                if (1277096206 != i) {
                    int i15 = avd.a;
                } else {
                    avdVar = new avd();
                }
                return (avd) TLObject.TLdeserialize("wallet.nftAttribute", avdVar, inputSerializedData, i, z);
            case 20:
                return bvd.a(inputSerializedData, i, z);
            case 21:
                if (-1587575533 != i) {
                    int i16 = x1d.a;
                } else {
                    x1dVar = new x1d();
                }
                return (x1d) TLObject.TLdeserialize("tonConnectRequest", x1dVar, inputSerializedData, i, z);
            case 22:
                return y1d.a(inputSerializedData, i, z);
            case 23:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 24:
                if (-25628980 != i) {
                    int i17 = qcd.a;
                } else {
                    qcdVar = new qcd();
                }
                return (qcd) TLObject.TLdeserialize("walletUserAddress", qcdVar, inputSerializedData, i, z);
            case 25:
                if (i == -1720552011) {
                    xfbVar = xfb.b;
                } else if (i == -1132882121) {
                    xfbVar = xfb.a;
                }
                if (xfbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "Bool", i, z);
                }
                return xfbVar;
            case 26:
                if (383348795 != i) {
                    int i18 = tpb.a;
                } else {
                    tpbVar = new tpb();
                }
                return (tpb) TLObject.TLdeserialize("contactStatus", tpbVar, inputSerializedData, i, z);
            case 27:
                if (-288727837 != i) {
                    int i19 = f8c.a;
                } else {
                    f8cVar = new f8c();
                }
                return (f8c) TLObject.TLdeserialize("langPackLanguage", f8cVar, inputSerializedData, i, z);
            case 28:
                return mvb.a(inputSerializedData, i, z);
            default:
                if (1246753138 != i) {
                    int i20 = iqc.a;
                } else {
                    iqcVar = new iqc();
                }
                return (iqc) TLObject.TLdeserialize("readParticipantDate", iqcVar, inputSerializedData, i, z);
        }
    }
}
