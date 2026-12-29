// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class o2c extends TLObject {
    public long admin_id;
    public int date;
    public int expire_date;
    public boolean expired;
    public int flags;
    public ArrayList<k2d> importers;
    public String link;
    public boolean permanent;
    public boolean request_needed;
    public int requested;
    public boolean revoked;
    public int start_date;
    public int subscription_expired;
    public jtc subscription_pricing;
    public String title;
    public int usage;
    public int usage_limit;

    public static o2c TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject p2cVar;
        switch (i) {
            case p2c.constructor /* -1574126186 */:
                p2cVar = new p2c();
                break;
            case -1316944408:
                p2cVar = new q2c((byte) 1);
                break;
            case -317687113:
                p2cVar = new r2c();
                break;
            case TLRPC.TL_chatInviteExported_layer122.constructor /* -64092740 */:
                p2cVar = new TLRPC.TL_chatInviteExported_layer122();
                break;
            case 179611673:
                p2cVar = new q2c((byte) 2);
                break;
            case TLRPC.TL_chatInviteEmpty_layer122.constructor /* 1776236393 */:
                p2cVar = new TLRPC.TL_chatInviteEmpty_layer122();
                break;
            case 1847917725:
                p2cVar = new q2c((byte) 0);
                break;
            default:
                p2cVar = null;
                break;
        }
        return (o2c) TLObject.TLdeserialize("ExportedChatInvite", p2cVar, inputSerializedData, i, z);
    }
}
