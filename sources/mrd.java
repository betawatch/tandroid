// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class mrd extends TLObject {
    public static mrd a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -2097560905) {
            tLObject = i != 1024677616 ? null : new ord();
        } else {
            nrd nrdVar = new nrd();
            nrdVar.messages = new ArrayList<>();
            tLObject = nrdVar;
        }
        return (mrd) TLObject.TLdeserialize("payments.StarGiftOnchainSalePayload", tLObject, inputSerializedData, i, z);
    }
}
