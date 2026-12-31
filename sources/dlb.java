// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public enum dlb implements TLEnum {
    a(1527845466),
    b(-1012849566),
    c(-69724536),
    d(-1212997976),
    e(1834973166);

    private final int constructor;

    dlb(int i) {
        this.constructor = i;
    }

    public static dlb a(InputSerializedData inputSerializedData, int i, boolean z) {
        dlb dlbVar;
        switch (i) {
            case -1212997976:
                dlbVar = d;
                break;
            case -1012849566:
                dlbVar = b;
                break;
            case -69724536:
                dlbVar = c;
                break;
            case 1527845466:
                dlbVar = a;
                break;
            case 1834973166:
                dlbVar = e;
                break;
            default:
                dlbVar = null;
                break;
        }
        if (dlbVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return dlbVar;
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
