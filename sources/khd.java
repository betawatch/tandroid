// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public enum khd implements TLEnum {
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

    khd(int i) {
        this.constructor = i;
    }

    public static khd a(InputSerializedData inputSerializedData, int i, boolean z) {
        khd khdVar;
        switch (i) {
            case -1432995067:
                khdVar = r;
                break;
            case -1373745011:
                khdVar = h;
                break;
            case -1278304028:
                khdVar = e;
                break;
            case -891180321:
                khdVar = a;
                break;
            case 8322574:
                khdVar = b;
                break;
            case 172975040:
                khdVar = n;
                break;
            case 276907596:
                khdVar = s;
                break;
            case 1086091090:
                khdVar = f;
                break;
            case 1258941372:
                khdVar = c;
                break;
            case 1384777335:
                khdVar = d;
                break;
            default:
                khdVar = null;
                break;
        }
        if (khdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "storage.FileType", i, z);
        }
        return khdVar;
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
