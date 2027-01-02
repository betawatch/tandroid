// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h4e extends TLMethod {
    public String slug;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        uhd uhdVar;
        if (i == -250687953) {
            uhdVar = new uhd();
        } else if (i != -91752871) {
            uhdVar = i != 500007837 ? null : new whd();
        } else {
            vhd vhdVar = new vhd();
            vhdVar.missing_peers = new ArrayList<>();
            vhdVar.already_peers = new ArrayList<>();
            vhdVar.chats = new ArrayList<>();
            vhdVar.users = new ArrayList<>();
            uhdVar = vhdVar;
        }
        return (thd) TLObject.TLdeserialize("chatlists.ChatlistInvite", uhdVar, inputSerializedData, i, z);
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
