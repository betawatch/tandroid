// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cpd extends TLObject {
    public int date;

    public static cpd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (cpd) TLObject.TLdeserialize("messages.SentEncryptedMessage", i != -1802240206 ? i != 1443858741 ? null : new epd() : new dpd(), inputSerializedData, i, z);
    }
}
