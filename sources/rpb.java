// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class rpb extends TLObject {
    public static rpb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (rpb) TLObject.TLdeserialize("ContactLink", i != -721239344 ? i != -17968211 ? i != 1599050311 ? null : new spb((byte) 2) : new spb((byte) 1) : new spb((byte) 0), inputSerializedData, i, z);
    }
}
