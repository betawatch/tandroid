// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tbc implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ tbc(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        t1d t1dVar = null;
        szc szcVar = null;
        fyc fycVar = null;
        axc axcVar = null;
        pfb pfbVar = null;
        ovc ovcVar = null;
        jgc jgcVar = null;
        r7c r7cVar = null;
        dlc dlcVar = null;
        elc elcVar = null;
        clc clcVar = null;
        TLObject tLObject = null;
        qkc qkcVar = null;
        wfc wfcVar = null;
        TLObject r1dVar = null;
        switch (this.a) {
            case 0:
                return kuc.a(inputSerializedData, i, z);
            case 1:
                if (-878074577 != i) {
                    int i2 = t1d.a;
                } else {
                    t1dVar = new t1d();
                }
                return (t1d) TLObject.TLdeserialize("todoItem", t1dVar, inputSerializedData, i, z);
            case 2:
                return zdc.a(inputSerializedData, i, z);
            case 3:
                int i3 = q1d.a;
                if (i == 572241380) {
                    r1dVar = new r1d();
                } else if (i == 1287725239) {
                    r1dVar = new s1d();
                }
                return (q1d) TLObject.TLdeserialize("TodoCompletion", r1dVar, inputSerializedData, i, z);
            case 4:
                return lfc.a(inputSerializedData, i, z);
            case 5:
                if (1269016922 != i) {
                    int i4 = wfc.a;
                } else {
                    wfcVar = new wfc();
                }
                return (wfc) TLObject.TLdeserialize("messageReactor", wfcVar, inputSerializedData, i, z);
            case 6:
                if (1764381832 != i) {
                    int i5 = qkc.a;
                } else {
                    qkcVar = new qkc();
                }
                return (qkc) TLObject.TLdeserialize("pageButton", qkcVar, inputSerializedData, i, z);
            case 7:
                int i6 = skc.a;
                switch (i) {
                    case -1188055347:
                        tLObject = new wkc();
                        break;
                    case 635466748:
                        tLObject = new ukc();
                        break;
                    case 794323004:
                        tLObject = new vkc();
                        break;
                    case 1674209194:
                        tLObject = new tkc();
                        break;
                }
                return (skc) TLObject.TLdeserialize("PageListItem", tLObject, inputSerializedData, i, z);
            case 8:
                return xkc.a(inputSerializedData, i, z);
            case 9:
                if (-1282352120 != i) {
                    int i7 = clc.a;
                } else {
                    clcVar = new clc();
                }
                return (clc) TLObject.TLdeserialize("pageRelatedArticle", clcVar, inputSerializedData, i, z);
            case 10:
                if (-524237339 != i) {
                    int i8 = elc.a;
                } else {
                    elcVar = new elc();
                }
                return (elc) TLObject.TLdeserialize("pageTableRow", elcVar, inputSerializedData, i, z);
            case 11:
                if (878078826 != i) {
                    int i9 = dlc.a;
                } else {
                    dlcVar = new dlc();
                }
                return (dlc) TLObject.TLdeserialize("pageTableCell", dlcVar, inputSerializedData, i, z);
            case 12:
                return TLRPC.Photo.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return i0d.a(inputSerializedData, i, z);
            case 14:
                return nnc.a(inputSerializedData, i, z);
            case 15:
                return coc.a(inputSerializedData, i, z);
            case 16:
                if (2002815875 != i) {
                    int i10 = r7c.a;
                } else {
                    r7cVar = new r7c();
                    r7cVar.buttons = new ArrayList<>();
                }
                return (r7c) TLObject.TLdeserialize("keyboardButtonRow", r7cVar, inputSerializedData, i, z);
            case 17:
                if (2030298073 != i) {
                    int i11 = jgc.a;
                } else {
                    jgcVar = new jgc();
                }
                return (jgc) TLObject.TLdeserialize("messageReportOption", jgcVar, inputSerializedData, i, z);
            case 18:
                return utc.a(inputSerializedData, i, z);
            case 19:
                return jtc.a(inputSerializedData, i, z);
            case 20:
                if (1170331218 != i) {
                    int i12 = ovc.a;
                } else {
                    ovcVar = new ovc();
                }
                return (ovc) TLObject.TLdeserialize("shareThemeBackdropOption", ovcVar, inputSerializedData, i, z);
            case 21:
                if (822231244 != i) {
                    int i13 = pfb.a;
                } else {
                    pfbVar = new pfb();
                }
                return (pfb) TLObject.TLdeserialize("auctionBidLevel", pfbVar, inputSerializedData, i, z);
            case 22:
                int i14 = zwc.a;
                if (i == 178266597) {
                    axcVar = new axc((byte) 1);
                } else if (i == 984483112) {
                    axcVar = new axc((byte) 0);
                }
                return (zwc) TLObject.TLdeserialize("StarGiftAuctionRound", axcVar, inputSerializedData, i, z);
            case 23:
                return ewc.a(inputSerializedData, i, z);
            case 24:
                return ayc.a(inputSerializedData, i, z);
            case 25:
                if (1411605001 != i) {
                    int i15 = fyc.a;
                } else {
                    fycVar = new fyc();
                }
                return (fyc) TLObject.TLdeserialize("starsGiveawayWinnersOption", fycVar, inputSerializedData, i, z);
            case 26:
                return fec.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return tzc.a(inputSerializedData, i, z);
            case 28:
                if (-50416996 != i) {
                    int i16 = szc.a;
                } else {
                    szcVar = new szc();
                    szcVar.keyword = new ArrayList<>();
                }
                return (szc) TLObject.TLdeserialize("stickerKeyword", szcVar, inputSerializedData, i, z);
            default:
                return m8c.a(inputSerializedData, i, z);
        }
    }
}
