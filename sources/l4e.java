// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l4e extends TLMethod {
    public vyb chatlist;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        xhd xhdVar;
        if (-1816295539 != i) {
            xhdVar = null;
        } else {
            xhdVar = new xhd();
            xhdVar.missing_peers = new ArrayList<>();
            xhdVar.chats = new ArrayList<>();
            xhdVar.users = new ArrayList<>();
        }
        return (xhd) TLObject.TLdeserialize("chatlists.chatlistUpdates", xhdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.getChatlistUpdates";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1992190687);
        this.chatlist.serializeToStream(outputSerializedData);
    }
}
