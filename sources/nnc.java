// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class nnc extends TLObject {
    public long id;
    public String ip;
    public String ipv6;
    public int port;

    public static nnc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (nnc) TLObject.TLdeserialize("PhoneConnection", i != -1665063993 ? i != 1667228533 ? null : new pnc() : new onc(), inputSerializedData, i, z);
    }
}
