// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c4e extends TLMethod {
    public String slug;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qhd qhdVar;
        if (i == -250687953) {
            qhdVar = new qhd();
        } else if (i != -91752871) {
            qhdVar = i != 500007837 ? null : new shd();
        } else {
            rhd rhdVar = new rhd();
            rhdVar.missing_peers = new ArrayList<>();
            rhdVar.already_peers = new ArrayList<>();
            rhdVar.chats = new ArrayList<>();
            rhdVar.users = new ArrayList<>();
            qhdVar = rhdVar;
        }
        return (phd) TLObject.TLdeserialize("chatlists.ChatlistInvite", qhdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.checkChatlistInvite";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1103171583);
        outputSerializedData.writeString(this.slug);
    }
}
