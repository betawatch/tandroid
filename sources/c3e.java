// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c3e extends TLMethod {
    private int flags;
    public boolean for_live_stories;
    public boolean for_paid_reactions;
    public r2c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        ohd ohdVar;
        if (-191450938 != i) {
            ohdVar = null;
        } else {
            ohdVar = new ohd();
            ohdVar.peers = new ArrayList<>();
            ohdVar.chats = new ArrayList<>();
            ohdVar.users = new ArrayList<>();
        }
        return (ohd) TLObject.TLdeserialize("channels.sendAsPeers", ohdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.getSendAs";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-410672065);
        int flag = TLObject.setFlag(this.flags, 1, this.for_paid_reactions);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.for_live_stories);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
    }
}
