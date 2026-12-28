// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public enum rnc implements TLEnum {
    a(-874308058),
    b(-1995211763),
    c(115615172),
    d(-1908627474),
    e(-1596951477),
    f(-1717268701),
    h(1034709504),
    n(-1713143702),
    r(-1658158621),
    s(-1289704741),
    w(-1954007928),
    x(-368907213),
    y(-63531698);

    private final int constructor;

    rnc(int i) {
        this.constructor = i;
    }

    public static rnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        rnc rncVar;
        switch (i) {
            case -1995211763:
                rncVar = b;
                break;
            case -1954007928:
                rncVar = w;
                break;
            case -1908627474:
                rncVar = d;
                break;
            case -1717268701:
                rncVar = f;
                break;
            case -1713143702:
                rncVar = n;
                break;
            case -1658158621:
                rncVar = r;
                break;
            case -1596951477:
                rncVar = e;
                break;
            case -1289704741:
                rncVar = s;
                break;
            case -874308058:
                rncVar = a;
                break;
            case -368907213:
                rncVar = x;
                break;
            case -63531698:
                rncVar = y;
                break;
            case 115615172:
                rncVar = c;
                break;
            case 1034709504:
                rncVar = h;
                break;
            default:
                rncVar = null;
                break;
        }
        if (rncVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SecureValueType", i, z);
        }
        return rncVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
