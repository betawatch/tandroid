// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a8d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int hidden_at;
    public cic peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.hiddenChannel";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hidden_at = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1310347068);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.hidden_at);
    }
}
