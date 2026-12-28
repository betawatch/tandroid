// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mrc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int avg_chars;
    public int messages;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "statsGroupTopPoster";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.messages = inputSerializedData.readInt32(z);
        this.avg_chars = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1660637285);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.messages);
        outputSerializedData.writeInt32(this.avg_chars);
    }
}
