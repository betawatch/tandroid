// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dpb implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ dpb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        rpb rpbVar = null;
        nqc nqcVar = null;
        bqc bqcVar = null;
        zpb zpbVar = null;
        qoc qocVar = null;
        yfc yfcVar = null;
        qhc qhcVar = null;
        nsc nscVar = null;
        x9c x9cVar = null;
        r7c r7cVar = null;
        o7c o7cVar = null;
        f1c f1cVar = null;
        fzb fzbVar = null;
        wxb wxbVar = null;
        mxb mxbVar = null;
        bsb bsbVar = null;
        switch (this.a) {
            case 1:
                if (1165423600 != i) {
                    int i2 = rpb.a;
                } else {
                    rpbVar = new rpb();
                }
                return (rpb) TLObject.TLdeserialize("attachMenuBotIconColor", rpbVar, inputSerializedData, i, z);
            case 2:
                return ppb.TLdeserialize(inputSerializedData, i, z);
            case 3:
                if (302717625 != i) {
                    int i3 = bsb.a;
                } else {
                    bsbVar = new bsb();
                }
                return (bsb) TLObject.TLdeserialize("businessWeeklyOpen", bsbVar, inputSerializedData, i, z);
            case 4:
                if (1981030077 != i) {
                    int i4 = mxb.a;
                } else {
                    mxbVar = new mxb();
                }
                return (mxb) TLObject.TLdeserialize("communityPeer", mxbVar, inputSerializedData, i, z);
            case 5:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            case 6:
                if (414687501 != i) {
                    int i5 = wxb.a;
                } else {
                    wxbVar = new wxb();
                }
                return (wxb) TLObject.TLdeserialize("dcOption", wxbVar, inputSerializedData, i, z);
            case 7:
                int i6 = ezb.a;
                if (i == -709641735) {
                    fzb fzbVar2 = new fzb();
                    fzbVar2.emoticons = new ArrayList<>();
                    fzbVar = fzbVar2;
                } else if (i == 594408994) {
                    gzb gzbVar = new gzb();
                    gzbVar.emoticons = new ArrayList<>();
                    fzbVar = gzbVar;
                }
                return (ezb) TLObject.TLdeserialize("EmojiKeyword", fzbVar, inputSerializedData, i, z);
            case 8:
                if (-592373577 != i) {
                    int i7 = f1c.a;
                } else {
                    f1cVar = new f1c();
                }
                return (f1c) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", f1cVar, inputSerializedData, i, z);
            case 9:
                return b9c.a(inputSerializedData, i, z);
            case 10:
                return e6c.a(inputSerializedData, i, z);
            case 11:
                return j7c.a(inputSerializedData, i, z);
            case 12:
                if (619505180 != i) {
                    int i8 = o7c.a;
                } else {
                    o7cVar = new o7c();
                }
                return (o7c) TLObject.TLdeserialize("inputSimBindDiagnosticSubscription", o7cVar, inputSerializedData, i, z);
            case 13:
                if (2062611199 != i) {
                    int i9 = r7c.a;
                } else {
                    r7cVar = new r7c();
                }
                return (r7c) TLObject.TLdeserialize("inputSimSlot", r7cVar, inputSerializedData, i, z);
            case 14:
                return y9c.a(inputSerializedData, i, z);
            case 15:
                if (-1059185703 != i) {
                    int i10 = x9c.a;
                } else {
                    x9cVar = new x9c();
                }
                return (x9c) TLObject.TLdeserialize("jsonObjectValue", x9cVar, inputSerializedData, i, z);
            case 16:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return pac.a(inputSerializedData, i, z);
            case 18:
                return rnc.a(inputSerializedData, i, z);
            case 19:
                if (-878074577 != i) {
                    int i11 = nsc.a;
                } else {
                    nscVar = new nsc();
                }
                return (nsc) TLObject.TLdeserialize("todoItem", nscVar, inputSerializedData, i, z);
            case 20:
                return tfc.TLdeserialize(inputSerializedData, i, z);
            case 21:
                if (878078826 != i) {
                    int i12 = qhc.a;
                } else {
                    qhcVar = new qhc();
                }
                return (qhc) TLObject.TLdeserialize("pageTableCell", qhcVar, inputSerializedData, i, z);
            case 22:
                return ljc.a(inputSerializedData, i, z);
            case 23:
                if (2030298073 != i) {
                    int i13 = yfc.a;
                } else {
                    yfcVar = new yfc();
                }
                return (yfc) TLObject.TLdeserialize("messageReportOption", yfcVar, inputSerializedData, i, z);
            case 24:
                return bnc.a(inputSerializedData, i, z);
            case 25:
                return qmc.a(inputSerializedData, i, z);
            case 26:
                if (1170331218 != i) {
                    int i14 = qoc.a;
                } else {
                    qocVar = new qoc();
                }
                return (qoc) TLObject.TLdeserialize("shareThemeBackdropOption", qocVar, inputSerializedData, i, z);
            case 27:
                if (822231244 != i) {
                    int i15 = zpb.a;
                } else {
                    zpbVar = new zpb();
                }
                return (zpb) TLObject.TLdeserialize("auctionBidLevel", zpbVar, inputSerializedData, i, z);
            case 28:
                int i16 = aqc.a;
                if (i == 178266597) {
                    bqcVar = new bqc((byte) 1);
                } else if (i == 984483112) {
                    bqcVar = new bqc((byte) 0);
                }
                return (aqc) TLObject.TLdeserialize("StarGiftAuctionRound", bqcVar, inputSerializedData, i, z);
            default:
                if (1411605001 != i) {
                    int i17 = nqc.a;
                } else {
                    nqcVar = new nqc();
                }
                return (nqc) TLObject.TLdeserialize("starsGiveawayWinnersOption", nqcVar, inputSerializedData, i, z);
        }
    }
}
