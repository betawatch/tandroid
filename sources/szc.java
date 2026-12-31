// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class szc extends TLObject {
    public TLRPC.Document cover;
    public ArrayList<TLRPC.Document> covers = new ArrayList<>();
    public rzc set;

    public static szc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case 451763941:
                vzc vzcVar = new vzc();
                vzcVar.keywords = new ArrayList<>();
                tLObject = vzcVar;
                break;
            case 872932635:
                tLObject = new wzc();
                break;
            case 1087454222:
                tLObject = new uzc();
                break;
            case 1678812626:
                tLObject = new tzc();
                break;
            case 2008112412:
                tLObject = new xzc();
                break;
            default:
                tLObject = null;
                break;
        }
        return (szc) TLObject.TLdeserialize("StickerSetCovered", tLObject, inputSerializedData, i, z);
    }
}
