// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public enum lqc implements TLEnum {
    a(-1422681088),
    b(-1564412267),
    c(1296815210),
    d(-748329831),
    e(1925597525),
    f(-1624780178),
    h(-1181952362),
    n(-461960914);

    private final int constructor;

    lqc(int i) {
        this.constructor = i;
    }

    public static lqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        lqc lqcVar;
        switch (i) {
            case -1624780178:
                lqcVar = f;
                break;
            case -1564412267:
                lqcVar = b;
                break;
            case -1422681088:
                lqcVar = a;
                break;
            case -1181952362:
                lqcVar = h;
                break;
            case -748329831:
                lqcVar = d;
                break;
            case -461960914:
                lqcVar = n;
                break;
            case 1296815210:
                lqcVar = c;
                break;
            case 1925597525:
                lqcVar = e;
                break;
            default:
                lqcVar = null;
                break;
        }
        if (lqcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return lqcVar;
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
