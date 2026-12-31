// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class poc extends TLObject {
    public long id;
    public String ip;
    public String ipv6;
    public String password;
    public byte[] peer_tag;
    public int port;
    public boolean stun;
    public boolean tcp;
    public boolean turn;
    public String username;

    public static poc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (poc) TLObject.TLdeserialize("PhoneConnection", i != -1665063993 ? i != 1667228533 ? null : new roc() : new qoc(), inputSerializedData, i, z);
    }
}
