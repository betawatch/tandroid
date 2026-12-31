// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ddd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ ddd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        ewc ewcVar = null;
        lpc lpcVar = null;
        gzb gzbVar = null;
        jub jubVar = null;
        kub kubVar = null;
        cnc cncVar = null;
        fub fubVar = null;
        dwc dwcVar = null;
        tuc tucVar = null;
        snb snbVar = null;
        wfd wfdVar = null;
        vfd vfdVar = null;
        tfd tfdVar = null;
        ncd ncdVar = null;
        tmc tmcVar = null;
        hub hubVar = null;
        ykb ykbVar = null;
        switch (this.a) {
            case 0:
                return ucd.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return guc.a(inputSerializedData, i, z);
            case 2:
                int i2 = huc.a;
                switch (i) {
                    case -2037765467:
                        tLObject = new nuc();
                        break;
                    case -2036501105:
                        tLObject = new iuc();
                        break;
                    case -1592506512:
                        tLObject = new puc();
                        break;
                    case -449327402:
                        tLObject = new ouc();
                        break;
                    case -391902247:
                        tLObject = new juc();
                        break;
                    case 12467706:
                        tLObject = new muc();
                        break;
                    case 878931416:
                        quc qucVar = new quc();
                        qucVar.file_hash = new ArrayList<>();
                        tLObject = qucVar;
                        break;
                    case 1717706985:
                        luc lucVar = new luc();
                        lucVar.file_hash = new ArrayList<>();
                        tLObject = lucVar;
                        break;
                    case 2054162547:
                        tLObject = new kuc();
                        break;
                }
                return (huc) TLObject.TLdeserialize("SecureValueError", tLObject, inputSerializedData, i, z);
            case 3:
                if (-1392388579 != i) {
                    int i3 = ykb.a;
                } else {
                    ykbVar = new ykb();
                }
                return (ykb) TLObject.TLdeserialize("authorization", ykbVar, inputSerializedData, i, z);
            case 4:
                return lnb.a(inputSerializedData, i, z);
            case 5:
                return dtb.a(inputSerializedData, i, z);
            case 6:
                if (54448129 != i) {
                    int i4 = hub.a;
                } else {
                    hubVar = new hub();
                }
                return (hub) TLObject.TLdeserialize("connectedBot", hubVar, inputSerializedData, i, z);
            case 7:
                return rwb.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (-1738457409 != i) {
                    int i5 = tmc.a;
                } else {
                    tmcVar = new tmc();
                }
                return (tmc) TLObject.TLdeserialize("passkey", tmcVar, inputSerializedData, i, z);
            case 9:
                return c1d.a(inputSerializedData, i, z);
            case 10:
                return ibd.TLdeserialize(inputSerializedData, i, z);
            case 11:
                if (-1493633966 != i) {
                    int i6 = ncd.a;
                } else {
                    ncdVar = new ncd();
                }
                return (ncd) TLObject.TLdeserialize("webAuthorization", ncdVar, inputSerializedData, i, z);
            case 12:
                return scd.a(inputSerializedData, i, z);
            case 13:
                if (-707511254 != i) {
                    int i7 = tfd.a;
                } else {
                    tfdVar = new tfd();
                }
                return (tfd) TLObject.TLdeserialize("agentModel", tfdVar, inputSerializedData, i, z);
            case 14:
                if (1194491015 != i) {
                    int i8 = vfd.a;
                } else {
                    vfdVar = new vfd();
                }
                return (vfd) TLObject.TLdeserialize("agentProvider", vfdVar, inputSerializedData, i, z);
            case 15:
                if (2018344464 != i) {
                    int i9 = wfd.a;
                } else {
                    wfdVar = new wfd();
                }
                return (wfd) TLObject.TLdeserialize("agent.providerKey", wfdVar, inputSerializedData, i, z);
            case 16:
                return ikb.a(inputSerializedData, i, z);
            case 17:
                return wmb.a(inputSerializedData, i, z);
            case 18:
                if (531458253 != i) {
                    int i10 = snb.a;
                } else {
                    snbVar = new snb();
                }
                return (snb) TLObject.TLdeserialize("channelAdminLogEvent", snbVar, inputSerializedData, i, z);
            case 19:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 20:
                if (-1206095820 != i) {
                    int i11 = tuc.a;
                } else {
                    tucVar = new tuc();
                }
                return (tuc) TLObject.TLdeserialize("sendAsPeer", tucVar, inputSerializedData, i, z);
            case 21:
                if (1124938064 != i) {
                    int i12 = dwc.a;
                } else {
                    dwcVar = new dwc();
                }
                return (dwc) TLObject.TLdeserialize("sponsoredMessageReportOption", dwcVar, inputSerializedData, i, z);
            case 22:
                return oxb.a(inputSerializedData, i, z);
            case 23:
                if (2078997125 != i) {
                    int i13 = fub.a;
                } else {
                    fubVar = new fub();
                }
                return (fub) TLObject.TLdeserialize("communityPeerRequest", fubVar, inputSerializedData, i, z);
            case 24:
                if (-386039788 != i) {
                    int i14 = cnc.a;
                } else {
                    cncVar = new cnc();
                }
                return (cnc) TLObject.TLdeserialize("peerBlocked", cncVar, inputSerializedData, i, z);
            case 25:
                if (496600883 != i) {
                    int i15 = kub.a;
                } else {
                    kubVar = new kub();
                }
                return (kub) TLObject.TLdeserialize("contactBirthday", kubVar, inputSerializedData, i, z);
            case 26:
                if (341499403 != i) {
                    int i16 = jub.a;
                } else {
                    jubVar = new jub();
                }
                return (jub) TLObject.TLdeserialize("contact", jubVar, inputSerializedData, i, z);
            case 27:
                if (-1052885936 != i) {
                    int i17 = gzb.a;
                } else {
                    gzbVar = new gzb();
                }
                return (gzb) TLObject.TLdeserialize("importedContact", gzbVar, inputSerializedData, i, z);
            case 28:
                if (1558266229 != i) {
                    int i18 = lpc.a;
                } else {
                    lpcVar = new lpc();
                }
                return (lpc) TLObject.TLdeserialize("popularContact", lpcVar, inputSerializedData, i, z);
            default:
                if (-963180333 != i) {
                    int i19 = ewc.a;
                } else {
                    ewcVar = new ewc();
                }
                return (ewc) TLObject.TLdeserialize("sponsoredPeer", ewcVar, inputSerializedData, i, z);
        }
    }
}
