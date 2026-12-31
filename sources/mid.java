// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class mid implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ mid(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        x1d x1dVar = null;
        cwc cwcVar = null;
        otc otcVar = null;
        ntc ntcVar = null;
        dtc dtcVar = null;
        shc shcVar = null;
        cjc cjcVar = null;
        TLObject iwbVar = null;
        csb csbVar = null;
        kqb kqbVar = null;
        blb blbVar = null;
        alb albVar = null;
        l1d l1dVar = null;
        TLObject tLObject = null;
        TLObject tpcVar = null;
        zjd zjdVar = null;
        rjd rjdVar = null;
        qjd qjdVar = null;
        cjd cjdVar = null;
        xid xidVar = null;
        vxb vxbVar = null;
        switch (this.a) {
            case 0:
                if (-75283823 != i) {
                    int i2 = x1d.a;
                } else {
                    x1dVar = new x1d();
                    x1dVar.peers = new ArrayList<>();
                }
                return (x1d) TLObject.TLdeserialize("topPeerCategoryPeers", x1dVar, inputSerializedData, i, z);
            case 1:
                int i3 = vxb.a;
                if (i == 1697598577) {
                    yxb yxbVar = new yxb();
                    yxbVar.messages = new ArrayList<>();
                    vxbVar = yxbVar;
                } else if (i == 1810307195) {
                    vxbVar = new wxb();
                } else if (i == 2121511845) {
                    vxbVar = new xxb();
                }
                return (vxb) TLObject.TLdeserialize("FeedItem", vxbVar, inputSerializedData, i, z);
            case 2:
                if (-1310347068 != i) {
                    int i4 = xid.a;
                } else {
                    xidVar = new xid();
                }
                return (xid) TLObject.TLdeserialize("feed.hiddenChannel", xidVar, inputSerializedData, i, z);
            case 3:
                if (1816553187 != i) {
                    int i5 = cjd.a;
                } else {
                    cjdVar = new cjd();
                }
                return (cjd) TLObject.TLdeserialize("feed.interestCategory", cjdVar, inputSerializedData, i, z);
            case 4:
                if (-1014526429 != i) {
                    int i6 = qjd.a;
                } else {
                    qjdVar = new qjd();
                    qjdVar.country_codes = new ArrayList<>();
                }
                return (qjd) TLObject.TLdeserialize("help.country", qjdVar, inputSerializedData, i, z);
            case 5:
                if (1107543535 != i) {
                    int i7 = rjd.a;
                } else {
                    rjdVar = new rjd();
                    rjdVar.prefixes = new ArrayList<>();
                    rjdVar.patterns = new ArrayList<>();
                }
                return (rjd) TLObject.TLdeserialize("help.countryCode", rjdVar, inputSerializedData, i, z);
            case 6:
                if (-1377014082 != i) {
                    int i8 = zjd.a;
                } else {
                    zjdVar = new zjd();
                }
                return (zjd) TLObject.TLdeserialize("help.peerColorOption", zjdVar, inputSerializedData, i, z);
            case 7:
                int i9 = rpc.a;
                if (i == -1225711938) {
                    tpcVar = new tpc();
                } else if (i == 1596792306) {
                    tpcVar = new spc();
                }
                return (rpc) TLObject.TLdeserialize("PremiumSubscriptionOption", tpcVar, inputSerializedData, i, z);
            case 8:
                int i10 = arc.a;
                switch (i) {
                    case -1294306862:
                        tLObject = new brc();
                        break;
                    case -1188296222:
                        tLObject = new frc();
                        break;
                    case -1140172836:
                        tLObject = new drc();
                        break;
                    case -347535331:
                        tLObject = new crc();
                        break;
                    case 1189204285:
                        tLObject = new erc();
                        break;
                }
                return (arc) TLObject.TLdeserialize("RecentMeUrl", tLObject, inputSerializedData, i, z);
            case 9:
                if (-7173643 != i) {
                    int i11 = l1d.a;
                } else {
                    l1dVar = new l1d();
                }
                return (l1d) TLObject.TLdeserialize("timezone", l1dVar, inputSerializedData, i, z);
            case 10:
                return rzc.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return szc.a(inputSerializedData, i, z);
            case 12:
                if (-1815879042 != i) {
                    int i12 = alb.a;
                } else {
                    albVar = new alb();
                }
                return (alb) TLObject.TLdeserialize("availableEffect", albVar, inputSerializedData, i, z);
            case 13:
                if (-1065882623 != i) {
                    int i13 = blb.a;
                } else {
                    blbVar = new blb();
                }
                return (blb) TLObject.TLdeserialize("availableReaction", blbVar, inputSerializedData, i, z);
            case 14:
                return pmb.a(inputSerializedData, i, z);
            case 15:
                if (-219353309 != i) {
                    int i14 = kqb.a;
                } else {
                    kqbVar = new kqb();
                }
                return (kqb) TLObject.TLdeserialize("chatAdminWithInvites", kqbVar, inputSerializedData, i, z);
            case 16:
                if (-1940201511 != i) {
                    int i15 = csb.a;
                } else {
                    csbVar = new csb();
                }
                return (csb) TLObject.TLdeserialize("chatInviteImporter", csbVar, inputSerializedData, i, z);
            case 17:
                return rub.a(inputSerializedData, i, z);
            case 18:
                return fyb.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return qub.a(inputSerializedData, i, z);
            case 20:
                int i16 = gwb.a;
                if (i == -2133693241) {
                    iwbVar = new iwb();
                } else if (i == 154914612) {
                    iwbVar = new jwb();
                } else if (i == 2056961449) {
                    iwbVar = new hwb();
                }
                return (gwb) TLObject.TLdeserialize("EmojiGroup", iwbVar, inputSerializedData, i, z);
            case 21:
                return kxb.a(inputSerializedData, i, z);
            case 22:
                if (1653379620 != i) {
                    int i17 = cjc.a;
                } else {
                    cjcVar = new cjc();
                }
                return (cjc) TLObject.TLdeserialize("missingInvitee", cjcVar, inputSerializedData, i, z);
            case 23:
                if (1163625789 != i) {
                    int i18 = shc.a;
                } else {
                    shcVar = new shc();
                }
                return (shc) TLObject.TLdeserialize("messageViews", shcVar, inputSerializedData, i, z);
            case 24:
                return atc.a(inputSerializedData, i, z);
            case 25:
                if (-881854424 != i) {
                    int i19 = dtc.a;
                } else {
                    dtcVar = new dtc();
                }
                return (dtc) TLObject.TLdeserialize("savedReactionTag", dtcVar, inputSerializedData, i, z);
            case 26:
                if (-911191137 != i) {
                    int i20 = ntc.a;
                } else {
                    ntcVar = new ntc();
                }
                return (ntc) TLObject.TLdeserialize("searchResultsCalendarPeriod", ntcVar, inputSerializedData, i, z);
            case 27:
                if (2137295719 != i) {
                    int i21 = otc.a;
                } else {
                    otcVar = new otc();
                }
                return (otc) TLObject.TLdeserialize("searchResultPosition", otcVar, inputSerializedData, i, z);
            case 28:
                if (2109703795 != i) {
                    int i22 = cwc.a;
                } else {
                    cwcVar = new cwc();
                    cwcVar.entities = new ArrayList<>();
                }
                return (cwc) TLObject.TLdeserialize("sponsoredMessage", cwcVar, inputSerializedData, i, z);
            default:
                return trc.a(inputSerializedData, i, z);
        }
    }
}
