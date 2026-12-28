// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class i2d extends TLObject {
    public String domain;
    public long favicon;
    private int flags;
    public String title;
    public String url;

    public static i2d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (i2d) TLObject.TLdeserialize("webDomainException", -1824741993 != i ? null : new i2d(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "webDomainException";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.domain = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.favicon = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1824741993);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.domain);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.favicon);
        }
    }
}
