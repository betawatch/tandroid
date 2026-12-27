// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ugc extends TLObject {
    public TLRPC.TL_autoDownloadSettings high;
    public TLRPC.TL_autoDownloadSettings low;
    public TLRPC.TL_autoDownloadSettings medium;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.autoDownloadSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.low = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.medium = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.high = TLRPC.TL_autoDownloadSettings.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1674235686);
        this.low.serializeToStream(outputSerializedData);
        this.medium.serializeToStream(outputSerializedData);
        this.high.serializeToStream(outputSerializedData);
    }
}
