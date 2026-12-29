// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public enum jqc implements TLEnum {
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

    jqc(int i) {
        this.constructor = i;
    }

    public static jqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        jqc jqcVar;
        switch (i) {
            case -1995211763:
                jqcVar = b;
                break;
            case -1954007928:
                jqcVar = w;
                break;
            case -1908627474:
                jqcVar = d;
                break;
            case -1717268701:
                jqcVar = f;
                break;
            case -1713143702:
                jqcVar = n;
                break;
            case -1658158621:
                jqcVar = r;
                break;
            case -1596951477:
                jqcVar = e;
                break;
            case -1289704741:
                jqcVar = s;
                break;
            case -874308058:
                jqcVar = a;
                break;
            case -368907213:
                jqcVar = x;
                break;
            case -63531698:
                jqcVar = y;
                break;
            case 115615172:
                jqcVar = c;
                break;
            case 1034709504:
                jqcVar = h;
                break;
            default:
                jqcVar = null;
                break;
        }
        if (jqcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SecureValueType", i, z);
        }
        return jqcVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return mob.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
