// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ljc extends TLObject {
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

    public static ljc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ljc) TLObject.TLdeserialize("PhoneConnection", i != -1665063993 ? i != 1667228533 ? null : new njc() : new mjc(), inputSerializedData, i, z);
    }
}
