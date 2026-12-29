// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class u9d implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ u9d(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        vzb vzbVar = null;
        ric ricVar = null;
        ejc ejcVar = null;
        TLObject t1cVar = null;
        myb mybVar = null;
        cxb cxbVar = null;
        lsb lsbVar = null;
        ksb ksbVar = null;
        dvc dvcVar = null;
        TLObject tLObject = null;
        wbd wbdVar = null;
        obd obdVar = null;
        nbd nbdVar = null;
        zad zadVar = null;
        uad uadVar = null;
        TLObject tLObject2 = null;
        ovc ovcVar = null;
        vrc vrcVar = null;
        pmc pmcVar = null;
        d4c d4cVar = null;
        zzb zzbVar = null;
        a0c a0cVar = null;
        vkc vkcVar = null;
        switch (this.a) {
            case 0:
                if (2078997125 != i) {
                    int i2 = vzb.a;
                } else {
                    vzbVar = new vzb();
                }
                return (vzb) TLObject.TLdeserialize("communityPeerRequest", vzbVar, inputSerializedData, i, z);
            case 1:
                if (-386039788 != i) {
                    int i3 = vkc.a;
                } else {
                    vkcVar = new vkc();
                }
                return (vkc) TLObject.TLdeserialize("peerBlocked", vkcVar, inputSerializedData, i, z);
            case 2:
                if (496600883 != i) {
                    int i4 = a0c.a;
                } else {
                    a0cVar = new a0c();
                }
                return (a0c) TLObject.TLdeserialize("contactBirthday", a0cVar, inputSerializedData, i, z);
            case 3:
                if (341499403 != i) {
                    int i5 = zzb.a;
                } else {
                    zzbVar = new zzb();
                }
                return (zzb) TLObject.TLdeserialize("contact", zzbVar, inputSerializedData, i, z);
            case 4:
                if (-1052885936 != i) {
                    int i6 = d4c.a;
                } else {
                    d4cVar = new d4c();
                }
                return (d4c) TLObject.TLdeserialize("importedContact", d4cVar, inputSerializedData, i, z);
            case 5:
                if (1558266229 != i) {
                    int i7 = pmc.a;
                } else {
                    pmcVar = new pmc();
                }
                return (pmc) TLObject.TLdeserialize("popularContact", pmcVar, inputSerializedData, i, z);
            case 6:
                if (-963180333 != i) {
                    int i8 = vrc.a;
                } else {
                    vrcVar = new vrc();
                }
                return (vrc) TLObject.TLdeserialize("sponsoredPeer", vrcVar, inputSerializedData, i, z);
            case 7:
                if (-75283823 != i) {
                    int i9 = ovc.a;
                } else {
                    ovcVar = new ovc();
                    ovcVar.peers = new ArrayList<>();
                }
                return (ovc) TLObject.TLdeserialize("topPeerCategoryPeers", ovcVar, inputSerializedData, i, z);
            case 8:
                int i10 = y2c.a;
                if (i == 1697598577) {
                    b3c b3cVar = new b3c();
                    b3cVar.messages = new ArrayList<>();
                    tLObject2 = b3cVar;
                } else if (i == 1810307195) {
                    tLObject2 = new z2c();
                } else if (i == 2121511845) {
                    tLObject2 = new a3c();
                }
                return (y2c) TLObject.TLdeserialize("FeedItem", tLObject2, inputSerializedData, i, z);
            case 9:
                if (-1310347068 != i) {
                    int i11 = uad.a;
                } else {
                    uadVar = new uad();
                }
                return (uad) TLObject.TLdeserialize("feed.hiddenChannel", uadVar, inputSerializedData, i, z);
            case 10:
                if (1816553187 != i) {
                    int i12 = zad.a;
                } else {
                    zadVar = new zad();
                }
                return (zad) TLObject.TLdeserialize("feed.interestCategory", zadVar, inputSerializedData, i, z);
            case 11:
                if (-1014526429 != i) {
                    int i13 = nbd.a;
                } else {
                    nbdVar = new nbd();
                    nbdVar.country_codes = new ArrayList<>();
                }
                return (nbd) TLObject.TLdeserialize("help.country", nbdVar, inputSerializedData, i, z);
            case 12:
                if (1107543535 != i) {
                    int i14 = obd.a;
                } else {
                    obdVar = new obd();
                    obdVar.prefixes = new ArrayList<>();
                    obdVar.patterns = new ArrayList<>();
                }
                return (obd) TLObject.TLdeserialize("help.countryCode", obdVar, inputSerializedData, i, z);
            case 13:
                if (-1377014082 != i) {
                    int i15 = wbd.a;
                } else {
                    wbdVar = new wbd();
                }
                return (wbd) TLObject.TLdeserialize("help.peerColorOption", wbdVar, inputSerializedData, i, z);
            case 14:
                int i16 = xnc.a;
                switch (i) {
                    case -1294306862:
                        tLObject = new ync();
                        break;
                    case -1188296222:
                        tLObject = new coc();
                        break;
                    case -1140172836:
                        tLObject = new aoc();
                        break;
                    case -347535331:
                        tLObject = new znc();
                        break;
                    case 1189204285:
                        tLObject = new boc();
                        break;
                }
                return (xnc) TLObject.TLdeserialize("RecentMeUrl", tLObject, inputSerializedData, i, z);
            case 15:
                if (-7173643 != i) {
                    int i17 = dvc.a;
                } else {
                    dvcVar = new dvc();
                }
                return (dvc) TLObject.TLdeserialize("timezone", dvcVar, inputSerializedData, i, z);
            case 16:
                return TLRPC.StickerSet.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return juc.TLdeserialize(inputSerializedData, i, z);
            case 18:
                if (-1815879042 != i) {
                    int i18 = ksb.a;
                } else {
                    ksbVar = new ksb();
                }
                return (ksb) TLObject.TLdeserialize("availableEffect", ksbVar, inputSerializedData, i, z);
            case 19:
                if (-1065882623 != i) {
                    int i19 = lsb.a;
                } else {
                    lsbVar = new lsb();
                }
                return (lsb) TLObject.TLdeserialize("availableReaction", lsbVar, inputSerializedData, i, z);
            case 20:
                if (-219353309 != i) {
                    int i20 = cxb.a;
                } else {
                    cxbVar = new cxb();
                }
                return (cxb) TLObject.TLdeserialize("chatAdminWithInvites", cxbVar, inputSerializedData, i, z);
            case 21:
                if (-1940201511 != i) {
                    int i21 = myb.a;
                } else {
                    mybVar = new myb();
                }
                return (myb) TLObject.TLdeserialize("chatInviteImporter", mybVar, inputSerializedData, i, z);
            case 22:
                return h0c.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.ForumTopic.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return g0c.TLdeserialize(inputSerializedData, i, z);
            case 25:
                int i22 = r1c.a;
                if (i == -2133693241) {
                    t1cVar = new t1c();
                } else if (i == 154914612) {
                    t1cVar = new u1c();
                } else if (i == 2056961449) {
                    t1cVar = new s1c();
                }
                return (r1c) TLObject.TLdeserialize("EmojiGroup", t1cVar, inputSerializedData, i, z);
            case 26:
                return o2c.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_forumTopic.TLdeserialize(inputSerializedData, i, z);
            case 28:
                if (1653379620 != i) {
                    int i23 = ejc.a;
                } else {
                    ejcVar = new ejc();
                }
                return (ejc) TLObject.TLdeserialize("missingInvitee", ejcVar, inputSerializedData, i, z);
            default:
                if (1163625789 != i) {
                    int i24 = ric.a;
                } else {
                    ricVar = new ric();
                }
                return (ric) TLObject.TLdeserialize("messageViews", ricVar, inputSerializedData, i, z);
        }
    }
}
