// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public enum suc implements TLEnum {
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

    suc(int i) {
        this.constructor = i;
    }

    public static suc a(InputSerializedData inputSerializedData, int i, boolean z) {
        suc sucVar;
        switch (i) {
            case -1995211763:
                sucVar = b;
                break;
            case -1954007928:
                sucVar = w;
                break;
            case -1908627474:
                sucVar = d;
                break;
            case -1717268701:
                sucVar = f;
                break;
            case -1713143702:
                sucVar = n;
                break;
            case -1658158621:
                sucVar = r;
                break;
            case -1596951477:
                sucVar = e;
                break;
            case -1289704741:
                sucVar = s;
                break;
            case -874308058:
                sucVar = a;
                break;
            case -368907213:
                sucVar = x;
                break;
            case -63531698:
                sucVar = y;
                break;
            case 115615172:
                sucVar = c;
                break;
            case 1034709504:
                sucVar = h;
                break;
            default:
                sucVar = null;
                break;
        }
        if (sucVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SecureValueType", i, z);
        }
        return sucVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
