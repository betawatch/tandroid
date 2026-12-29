// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public enum pnc implements TLEnum {
    a(-1422681088),
    b(-1564412267),
    c(1296815210),
    d(-748329831),
    e(1925597525),
    f(-1624780178),
    h(-1181952362),
    n(-461960914);

    private final int constructor;

    pnc(int i) {
        this.constructor = i;
    }

    public static pnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        pnc pncVar;
        switch (i) {
            case -1624780178:
                pncVar = f;
                break;
            case -1564412267:
                pncVar = b;
                break;
            case -1422681088:
                pncVar = a;
                break;
            case -1181952362:
                pncVar = h;
                break;
            case -748329831:
                pncVar = d;
                break;
            case -461960914:
                pncVar = n;
                break;
            case 1296815210:
                pncVar = c;
                break;
            case 1925597525:
                pncVar = e;
                break;
            default:
                pncVar = null;
                break;
        }
        if (pncVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return pncVar;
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
