// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum nsb implements TLEnum {
    a(1527845466),
    b(-1012849566),
    c(-69724536),
    d(-1212997976),
    e(1834973166);

    private final int constructor;

    nsb(int i) {
        this.constructor = i;
    }

    public static nsb a(InputSerializedData inputSerializedData, int i, boolean z) {
        nsb nsbVar;
        switch (i) {
            case -1212997976:
                nsbVar = d;
                break;
            case -1012849566:
                nsbVar = b;
                break;
            case -69724536:
                nsbVar = c;
                break;
            case 1527845466:
                nsbVar = a;
                break;
            case 1834973166:
                nsbVar = e;
                break;
            default:
                nsbVar = null;
                break;
        }
        if (nsbVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return nsbVar;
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
