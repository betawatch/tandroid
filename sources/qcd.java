// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qcd extends TLObject {
    public int offset;
    public int pts;
    public int pts_count;

    public static qcd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qcd) TLObject.TLdeserialize("messages.affectedHistory", -1269012015 != i ? null : new qcd(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.affectedHistory";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
        this.offset = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1269012015);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
        outputSerializedData.writeInt32(this.offset);
    }
}
