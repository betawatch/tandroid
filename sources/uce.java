// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uce extends TLMethod {
    public int hash;
    public String url;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        xpd xpdVar;
        if (-44166467 != i) {
            xpdVar = null;
        } else {
            xpdVar = new xpd();
            xpdVar.chats = new ArrayList<>();
            xpdVar.users = new ArrayList<>();
        }
        return (xpd) TLObject.TLdeserialize("messages.webPage", xpdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getWebPage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1919511901);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.hash);
    }
}
