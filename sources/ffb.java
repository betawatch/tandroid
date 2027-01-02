// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ffb implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ ffb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        hfb hfbVar = null;
        d7c d7cVar = null;
        u4c u4cVar = null;
        r4c r4cVar = null;
        oxb oxbVar = null;
        rwb rwbVar = null;
        rtb rtbVar = null;
        wpb wpbVar = null;
        kpb kpbVar = null;
        hib hibVar = null;
        switch (this.a) {
            case 0:
                if (1165423600 != i) {
                    int i2 = hfb.a;
                } else {
                    hfbVar = new hfb();
                }
                return (hfb) TLObject.TLdeserialize("attachMenuBotIconColor", hfbVar, inputSerializedData, i, z);
            case 1:
                return efb.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return fgb.a(inputSerializedData, i, z);
            case 3:
                return d2d.a(inputSerializedData, i, z);
            case 4:
                if (302717625 != i) {
                    int i3 = hib.a;
                } else {
                    hibVar = new hib();
                }
                return (hib) TLObject.TLdeserialize("businessWeeklyOpen", hibVar, inputSerializedData, i, z);
            case 5:
                if (1981030077 != i) {
                    int i4 = kpb.a;
                } else {
                    kpbVar = new kpb();
                }
                return (kpb) TLObject.TLdeserialize("communityPeer", kpbVar, inputSerializedData, i, z);
            case 6:
                return zpc.a(inputSerializedData, i, z);
            case 7:
                return j1d.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (414687501 != i) {
                    int i5 = wpb.a;
                } else {
                    wpbVar = new wpb();
                }
                return (wpb) TLObject.TLdeserialize("dcOption", wpbVar, inputSerializedData, i, z);
            case 9:
                return r2c.a(inputSerializedData, i, z);
            case 10:
                return hbd.TLdeserialize(inputSerializedData, i, z);
            case 11:
                int i6 = qtb.a;
                if (i == -709641735) {
                    rtb rtbVar2 = new rtb();
                    rtbVar2.emoticons = new ArrayList<>();
                    rtbVar = rtbVar2;
                } else if (i == 594408994) {
                    stb stbVar = new stb();
                    stbVar.emoticons = new ArrayList<>();
                    rtbVar = stbVar;
                }
                return (qtb) TLObject.TLdeserialize("EmojiKeyword", rtbVar, inputSerializedData, i, z);
            case 12:
                return a9c.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (-592373577 != i) {
                    int i7 = rwb.a;
                } else {
                    rwbVar = new rwb();
                }
                return (rwb) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", rwbVar, inputSerializedData, i, z);
            case 14:
                switch (i) {
                    case -2093215828:
                        oxbVar = oxb.e;
                        break;
                    case -681130742:
                        oxbVar = oxb.c;
                        break;
                    case 238759180:
                        oxbVar = oxb.a;
                        break;
                    case 813821341:
                        oxbVar = oxb.f;
                        break;
                    case 1589952067:
                        oxbVar = oxb.d;
                        break;
                    case 1664413338:
                        oxbVar = oxb.b;
                        break;
                }
                if (oxbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return oxbVar;
            case 15:
                return g6c.a(inputSerializedData, i, z);
            case 16:
                return c1c.a(inputSerializedData, i, z);
            case 17:
                return hzb.a(inputSerializedData, i, z);
            case 18:
                return oic.a(inputSerializedData, i, z);
            case 19:
                return g3c.a(inputSerializedData, i, z);
            case 20:
                return m4c.a(inputSerializedData, i, z);
            case 21:
                if (619505180 != i) {
                    int i8 = r4c.a;
                } else {
                    r4cVar = new r4c();
                }
                return (r4c) TLObject.TLdeserialize("inputSimBindDiagnosticSubscription", r4cVar, inputSerializedData, i, z);
            case 22:
                if (2062611199 != i) {
                    int i9 = u4c.a;
                } else {
                    u4cVar = new u4c();
                }
                return (u4c) TLObject.TLdeserialize("inputSimSlot", u4cVar, inputSerializedData, i, z);
            case 23:
                return d8c.a(inputSerializedData, i, z);
            case 24:
                return e7c.a(inputSerializedData, i, z);
            case 25:
                if (-1059185703 != i) {
                    int i10 = d7c.a;
                } else {
                    d7cVar = new d7c();
                }
                return (d7c) TLObject.TLdeserialize("jsonObjectValue", d7cVar, inputSerializedData, i, z);
            case 26:
                return q7c.a(inputSerializedData, i, z);
            case 27:
                u7c b = q7c.b(i);
                if (b == null) {
                    return v7c.a(inputSerializedData, i, z);
                }
                b.readParams(inputSerializedData, z);
                return null;
            case 28:
                return v7c.a(inputSerializedData, i, z);
            default:
                return g8c.a(inputSerializedData, i, z);
        }
    }
}
