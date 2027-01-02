// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class amc extends TLObject {
    public long background_emoji_id;
    public long collectible_id;
    public int color;
    public int flags;

    public static amc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject cmcVar;
        if (i == -1253352753) {
            cmcVar = new cmc();
        } else if (i != -1192589655) {
            cmcVar = null;
            if (i == -1178573926) {
                dmc dmcVar = new dmc();
                dmcVar.colors = null;
                cmcVar = dmcVar;
            }
        } else {
            cmcVar = new bmc();
        }
        return (amc) TLObject.TLdeserialize("PeerColor", cmcVar, inputSerializedData, i, z);
    }
}
