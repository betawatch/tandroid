// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class erc extends TLObject {
    public klb bot_admin_rights;
    public boolean bot_participant;
    public boolean creator;
    public Boolean forum;
    public Boolean has_username;
    public klb user_admin_rights;

    public static erc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject grcVar;
        switch (i) {
            case -906990053:
                grcVar = new grc();
                break;
            case 865857388:
                grcVar = new frc();
                break;
            case 1048699000:
                grcVar = new hrc();
                break;
            case 1597737472:
                grcVar = new irc();
                break;
            default:
                grcVar = null;
                break;
        }
        return (erc) TLObject.TLdeserialize("RequestPeerType", grcVar, inputSerializedData, i, z);
    }
}
