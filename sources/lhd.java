// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lhd implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ lhd(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        luc lucVar = null;
        inb inbVar = null;
        llb llbVar = null;
        tfb tfbVar = null;
        sfb sfbVar = null;
        p1d p1dVar = null;
        TLObject tLObject = null;
        TLObject cpcVar = null;
        dkd dkdVar = null;
        vjd vjdVar = null;
        ujd ujdVar = null;
        gjd gjdVar = null;
        bjd bjdVar = null;
        TLObject tLObject2 = null;
        b2d b2dVar = null;
        bwc bwcVar = null;
        uoc uocVar = null;
        ywb ywbVar = null;
        ppb ppbVar = null;
        qpb qpbVar = null;
        zlc zlcVar = null;
        lpb lpbVar = null;
        awc awcVar = null;
        switch (this.a) {
            case 0:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 1:
                if (-1206095820 != i) {
                    int i2 = luc.a;
                } else {
                    lucVar = new luc();
                }
                return (luc) TLObject.TLdeserialize("sendAsPeer", lucVar, inputSerializedData, i, z);
            case 2:
                if (1124938064 != i) {
                    int i3 = awc.a;
                } else {
                    awcVar = new awc();
                }
                return (awc) TLObject.TLdeserialize("sponsoredMessageReportOption", awcVar, inputSerializedData, i, z);
            case 3:
                return hvb.a(inputSerializedData, i, z);
            case 4:
                if (2078997125 != i) {
                    int i4 = lpb.a;
                } else {
                    lpbVar = new lpb();
                }
                return (lpb) TLObject.TLdeserialize("communityPeerRequest", lpbVar, inputSerializedData, i, z);
            case 5:
                if (-386039788 != i) {
                    int i5 = zlc.a;
                } else {
                    zlcVar = new zlc();
                }
                return (zlc) TLObject.TLdeserialize("peerBlocked", zlcVar, inputSerializedData, i, z);
            case 6:
                if (496600883 != i) {
                    int i6 = qpb.a;
                } else {
                    qpbVar = new qpb();
                }
                return (qpb) TLObject.TLdeserialize("contactBirthday", qpbVar, inputSerializedData, i, z);
            case 7:
                if (341499403 != i) {
                    int i7 = ppb.a;
                } else {
                    ppbVar = new ppb();
                }
                return (ppb) TLObject.TLdeserialize("contact", ppbVar, inputSerializedData, i, z);
            case 8:
                if (-1052885936 != i) {
                    int i8 = ywb.a;
                } else {
                    ywbVar = new ywb();
                }
                return (ywb) TLObject.TLdeserialize("importedContact", ywbVar, inputSerializedData, i, z);
            case 9:
                if (1558266229 != i) {
                    int i9 = uoc.a;
                } else {
                    uocVar = new uoc();
                }
                return (uoc) TLObject.TLdeserialize("popularContact", uocVar, inputSerializedData, i, z);
            case 10:
                if (-963180333 != i) {
                    int i10 = bwc.a;
                } else {
                    bwcVar = new bwc();
                }
                return (bwc) TLObject.TLdeserialize("sponsoredPeer", bwcVar, inputSerializedData, i, z);
            case 11:
                if (-75283823 != i) {
                    int i11 = b2d.a;
                } else {
                    b2dVar = new b2d();
                    b2dVar.peers = new ArrayList<>();
                }
                return (b2d) TLObject.TLdeserialize("topPeerCategoryPeers", b2dVar, inputSerializedData, i, z);
            case 12:
                int i12 = nvb.a;
                if (i == 1697598577) {
                    qvb qvbVar = new qvb();
                    qvbVar.messages = new ArrayList<>();
                    tLObject2 = qvbVar;
                } else if (i == 1810307195) {
                    tLObject2 = new ovb();
                } else if (i == 2121511845) {
                    tLObject2 = new pvb();
                }
                return (nvb) TLObject.TLdeserialize("FeedItem", tLObject2, inputSerializedData, i, z);
            case 13:
                if (-1310347068 != i) {
                    int i13 = bjd.a;
                } else {
                    bjdVar = new bjd();
                }
                return (bjd) TLObject.TLdeserialize("feed.hiddenChannel", bjdVar, inputSerializedData, i, z);
            case 14:
                if (1816553187 != i) {
                    int i14 = gjd.a;
                } else {
                    gjdVar = new gjd();
                }
                return (gjd) TLObject.TLdeserialize("feed.interestCategory", gjdVar, inputSerializedData, i, z);
            case 15:
                if (-1014526429 != i) {
                    int i15 = ujd.a;
                } else {
                    ujdVar = new ujd();
                    ujdVar.country_codes = new ArrayList<>();
                }
                return (ujd) TLObject.TLdeserialize("help.country", ujdVar, inputSerializedData, i, z);
            case 16:
                if (1107543535 != i) {
                    int i16 = vjd.a;
                } else {
                    vjdVar = new vjd();
                    vjdVar.prefixes = new ArrayList<>();
                    vjdVar.patterns = new ArrayList<>();
                }
                return (vjd) TLObject.TLdeserialize("help.countryCode", vjdVar, inputSerializedData, i, z);
            case 17:
                if (-1377014082 != i) {
                    int i17 = dkd.a;
                } else {
                    dkdVar = new dkd();
                }
                return (dkd) TLObject.TLdeserialize("help.peerColorOption", dkdVar, inputSerializedData, i, z);
            case 18:
                int i18 = apc.a;
                if (i == -1225711938) {
                    cpcVar = new cpc();
                } else if (i == 1596792306) {
                    cpcVar = new bpc();
                }
                return (apc) TLObject.TLdeserialize("PremiumSubscriptionOption", cpcVar, inputSerializedData, i, z);
            case 19:
                int i19 = jqc.a;
                switch (i) {
                    case -1294306862:
                        tLObject = new kqc();
                        break;
                    case -1188296222:
                        tLObject = new oqc();
                        break;
                    case -1140172836:
                        tLObject = new mqc();
                        break;
                    case -347535331:
                        tLObject = new lqc();
                        break;
                    case 1189204285:
                        tLObject = new nqc();
                        break;
                }
                return (jqc) TLObject.TLdeserialize("RecentMeUrl", tLObject, inputSerializedData, i, z);
            case 20:
                if (-7173643 != i) {
                    int i20 = p1d.a;
                } else {
                    p1dVar = new p1d();
                }
                return (p1d) TLObject.TLdeserialize("timezone", p1dVar, inputSerializedData, i, z);
            case 21:
                return uzc.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return vzc.a(inputSerializedData, i, z);
            case 23:
                if (-1815879042 != i) {
                    int i21 = sfb.a;
                } else {
                    sfbVar = new sfb();
                }
                return (sfb) TLObject.TLdeserialize("availableEffect", sfbVar, inputSerializedData, i, z);
            case 24:
                if (-1065882623 != i) {
                    int i22 = tfb.a;
                } else {
                    tfbVar = new tfb();
                }
                return (tfb) TLObject.TLdeserialize("availableReaction", tfbVar, inputSerializedData, i, z);
            case 25:
                return ghb.a(inputSerializedData, i, z);
            case 26:
                if (-219353309 != i) {
                    int i23 = llb.a;
                } else {
                    llbVar = new llb();
                }
                return (llb) TLObject.TLdeserialize("chatAdminWithInvites", llbVar, inputSerializedData, i, z);
            case 27:
                if (-1940201511 != i) {
                    int i24 = inb.a;
                } else {
                    inbVar = new inb();
                }
                return (inb) TLObject.TLdeserialize("chatInviteImporter", inbVar, inputSerializedData, i, z);
            case 28:
                return lrb.a(inputSerializedData, i, z);
            default:
                return xvb.a(inputSerializedData, i, z);
        }
    }
}
