// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nkb implements Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ nkb(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        pkb pkbVar = null;
        TLObject n1dVar = null;
        p1d p1dVar = null;
        t8c t8cVar = null;
        k6c k6cVar = null;
        h6c h6cVar = null;
        zyb zybVar = null;
        lwb lwbVar = null;
        oub oubVar = null;
        eub eubVar = null;
        qnb qnbVar = null;
        switch (this.a) {
            case 0:
                if (1165423600 != i) {
                    int i2 = pkb.a;
                } else {
                    pkbVar = new pkb();
                }
                return (pkb) TLObject.TLdeserialize("attachMenuBotIconColor", pkbVar, inputSerializedData, i, z);
            case 1:
                return mkb.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return nlb.a(inputSerializedData, i, z);
            case 3:
                return z1d.a(inputSerializedData, i, z);
            case 4:
                if (302717625 != i) {
                    int i3 = qnb.a;
                } else {
                    qnbVar = new qnb();
                }
                return (qnb) TLObject.TLdeserialize("businessWeeklyOpen", qnbVar, inputSerializedData, i, z);
            case 5:
                if (1981030077 != i) {
                    int i4 = eub.a;
                } else {
                    eubVar = new eub();
                }
                return (eub) TLObject.TLdeserialize("communityPeer", eubVar, inputSerializedData, i, z);
            case 6:
                return qqc.a(inputSerializedData, i, z);
            case 7:
                return d1d.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (414687501 != i) {
                    int i5 = oub.a;
                } else {
                    oubVar = new oub();
                }
                return (oub) TLObject.TLdeserialize("dcOption", oubVar, inputSerializedData, i, z);
            case 9:
                return h4c.a(inputSerializedData, i, z);
            case 10:
                int i6 = kwb.a;
                if (i == -709641735) {
                    lwb lwbVar2 = new lwb();
                    lwbVar2.emoticons = new ArrayList<>();
                    lwbVar = lwbVar2;
                } else if (i == 594408994) {
                    mwb mwbVar = new mwb();
                    mwbVar.emoticons = new ArrayList<>();
                    lwbVar = mwbVar;
                }
                return (kwb) TLObject.TLdeserialize("EmojiKeyword", lwbVar, inputSerializedData, i, z);
            case 11:
                return fac.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (-592373577 != i) {
                    int i7 = zyb.a;
                } else {
                    zybVar = new zyb();
                }
                return (zyb) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", zybVar, inputSerializedData, i, z);
            case 13:
                return w7c.a(inputSerializedData, i, z);
            case 14:
                return v2c.a(inputSerializedData, i, z);
            case 15:
                return c1c.a(inputSerializedData, i, z);
            case 16:
                return w4c.a(inputSerializedData, i, z);
            case 17:
                return c6c.a(inputSerializedData, i, z);
            case 18:
                if (619505180 != i) {
                    int i8 = h6c.a;
                } else {
                    h6cVar = new h6c();
                }
                return (h6c) TLObject.TLdeserialize("inputSimBindDiagnosticSubscription", h6cVar, inputSerializedData, i, z);
            case 19:
                if (2062611199 != i) {
                    int i9 = k6c.a;
                } else {
                    k6cVar = new k6c();
                }
                return (k6c) TLObject.TLdeserialize("inputSimSlot", k6cVar, inputSerializedData, i, z);
            case 20:
                return i9c.a(inputSerializedData, i, z);
            case 21:
                return u8c.a(inputSerializedData, i, z);
            case 22:
                if (-1059185703 != i) {
                    int i10 = t8c.a;
                } else {
                    t8cVar = new t8c();
                }
                return (t8c) TLObject.TLdeserialize("jsonObjectValue", t8cVar, inputSerializedData, i, z);
            case 23:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return l9c.a(inputSerializedData, i, z);
            case 25:
                return suc.a(inputSerializedData, i, z);
            case 26:
                if (-878074577 != i) {
                    int i11 = p1d.a;
                } else {
                    p1dVar = new p1d();
                }
                return (p1d) TLObject.TLdeserialize("todoItem", p1dVar, inputSerializedData, i, z);
            case 27:
                return gfc.a(inputSerializedData, i, z);
            case 28:
                int i12 = m1d.a;
                if (i == 572241380) {
                    n1dVar = new n1d();
                } else if (i == 1287725239) {
                    n1dVar = new o1d();
                }
                return (m1d) TLObject.TLdeserialize("TodoCompletion", n1dVar, inputSerializedData, i, z);
            default:
                return rgc.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
