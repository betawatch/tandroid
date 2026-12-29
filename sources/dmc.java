// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class dmc extends TLObject {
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

    public static dmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (dmc) TLObject.TLdeserialize("PhoneConnection", i != -1665063993 ? i != 1667228533 ? null : new fmc() : new emc(), inputSerializedData, i, z);
    }
}
