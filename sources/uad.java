// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uad extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int hidden_at;
    public ukc peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feed.hiddenChannel";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.hidden_at = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1310347068);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.hidden_at);
    }
}
