// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class fob extends TLObject {
    public static fob a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (fob) TLObject.TLdeserialize("ChatReactions", i != -352570692 ? i != 1385335754 ? i != 1713193015 ? null : new iob() : new gob() : new hob(), inputSerializedData, i, z);
    }
}
