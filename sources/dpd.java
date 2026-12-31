// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class dpd extends TLObject {
    public rzc set;
    public ArrayList<qzc> packs = new ArrayList<>();
    public ArrayList<pzc> keywords = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static dpd a(InputSerializedData inputSerializedData, int i, boolean z) {
        dpd jpdVar;
        if (i != -1240849242) {
            jpdVar = i != -738646805 ? i != 1846886166 ? null : new hpd() : new ipd();
        } else {
            jpdVar = new jpd();
            jpdVar.keywords = new ArrayList<>();
        }
        return (dpd) TLObject.TLdeserialize("messages.StickerSet", jpdVar, inputSerializedData, i, z);
    }
}
