// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class uub extends TLObject {
    public byte[] bytes;
    public int chat_id;
    public int date;
    public qub file;

    public static uub a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (uub) TLObject.TLdeserialize("EncryptedMessage", i != -317144808 ? i != 594758406 ? null : new wub() : new vub(), inputSerializedData, i, z);
    }
}
