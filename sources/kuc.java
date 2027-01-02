// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public enum kuc implements TLEnum {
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

    public final int constructor;

    kuc(int i) {
        this.constructor = i;
    }

    public static kuc a(InputSerializedData inputSerializedData, int i, boolean z) {
        kuc kucVar;
        switch (i) {
            case -1995211763:
                kucVar = b;
                break;
            case -1954007928:
                kucVar = w;
                break;
            case -1908627474:
                kucVar = d;
                break;
            case -1717268701:
                kucVar = f;
                break;
            case -1713143702:
                kucVar = n;
                break;
            case -1658158621:
                kucVar = r;
                break;
            case -1596951477:
                kucVar = e;
                break;
            case -1289704741:
                kucVar = s;
                break;
            case -874308058:
                kucVar = a;
                break;
            case -368907213:
                kucVar = x;
                break;
            case -63531698:
                kucVar = y;
                break;
            case 115615172:
                kucVar = c;
                break;
            case 1034709504:
                kucVar = h;
                break;
            default:
                kucVar = null;
                break;
        }
        if (kucVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "SecureValueType", i, z);
        }
        return kucVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return dja.b(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
