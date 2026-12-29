// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public enum ekd implements TLEnum {
    a(-891180321),
    b(8322574),
    c(1258941372),
    d(1384777335),
    e(-1278304028),
    f(1086091090),
    h(-1373745011),
    n(172975040),
    r(-1432995067),
    s(276907596);

    private final int constructor;

    ekd(int i) {
        this.constructor = i;
    }

    public static ekd a(InputSerializedData inputSerializedData, int i, boolean z) {
        ekd ekdVar;
        switch (i) {
            case -1432995067:
                ekdVar = r;
                break;
            case -1373745011:
                ekdVar = h;
                break;
            case -1278304028:
                ekdVar = e;
                break;
            case -891180321:
                ekdVar = a;
                break;
            case 8322574:
                ekdVar = b;
                break;
            case 172975040:
                ekdVar = n;
                break;
            case 276907596:
                ekdVar = s;
                break;
            case 1086091090:
                ekdVar = f;
                break;
            case 1258941372:
                ekdVar = c;
                break;
            case 1384777335:
                ekdVar = d;
                break;
            default:
                ekdVar = null;
                break;
        }
        if (ekdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "storage.FileType", i, z);
        }
        return ekdVar;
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
