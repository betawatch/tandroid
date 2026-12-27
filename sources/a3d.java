// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a3d extends TLMethod {
    public String referer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        okc okcVar;
        if (235081943 != i) {
            okcVar = null;
        } else {
            okcVar = new okc();
            okcVar.urls = new ArrayList<>();
            okcVar.chats = new ArrayList<>();
            okcVar.users = new ArrayList<>();
        }
        return (okc) TLObject.TLdeserialize("help.recentMeUrls", okcVar, inputSerializedData, i, z);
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
