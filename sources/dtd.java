// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public enum dtd implements TLEnum {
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

    public final int constructor;

    dtd(int i) {
        this.constructor = i;
    }

    public static dtd a(InputSerializedData inputSerializedData, int i, boolean z) {
        dtd dtdVar;
        switch (i) {
            case -1432995067:
                dtdVar = r;
                break;
            case -1373745011:
                dtdVar = h;
                break;
            case -1278304028:
                dtdVar = e;
                break;
            case -891180321:
                dtdVar = a;
                break;
            case 8322574:
                dtdVar = b;
                break;
            case 172975040:
                dtdVar = n;
                break;
            case 276907596:
                dtdVar = s;
                break;
            case 1086091090:
                dtdVar = f;
                break;
            case 1258941372:
                dtdVar = c;
                break;
            case 1384777335:
                dtdVar = d;
                break;
            default:
                dtdVar = null;
                break;
        }
        if (dtdVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "storage.FileType", i, z);
        }
        return dtdVar;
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
