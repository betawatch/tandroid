// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public enum upc implements TLEnum {
    a(-1422681088),
    b(-1564412267),
    c(1296815210),
    d(-748329831),
    e(1925597525),
    f(-1624780178),
    h(-1181952362),
    n(-461960914);

    public final int constructor;

    upc(int i) {
        this.constructor = i;
    }

    public static upc a(InputSerializedData inputSerializedData, int i, boolean z) {
        upc upcVar;
        switch (i) {
            case -1624780178:
                upcVar = f;
                break;
            case -1564412267:
                upcVar = b;
                break;
            case -1422681088:
                upcVar = a;
                break;
            case -1181952362:
                upcVar = h;
                break;
            case -748329831:
                upcVar = d;
                break;
            case -461960914:
                upcVar = n;
                break;
            case 1296815210:
                upcVar = c;
                break;
            case 1925597525:
                upcVar = e;
                break;
            default:
                upcVar = null;
                break;
        }
        if (upcVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "ProfileTab", i, z);
        }
        return upcVar;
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
