// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d7e extends TLMethod {
    public String referer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        qkd qkdVar;
        if (235081943 != i) {
            qkdVar = null;
        } else {
            qkdVar = new qkd();
            qkdVar.urls = new ArrayList<>();
            qkdVar.chats = new ArrayList<>();
            qkdVar.users = new ArrayList<>();
        }
        return (qkd) TLObject.TLdeserialize("help.recentMeUrls", qkdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.getRecentMeUrls";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1036054804);
        outputSerializedData.writeString(this.referer);
    }
}
