// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class c5d extends TLObject {
    public String domain;
    public long favicon;
    private int flags;
    public String title;
    public String url;

    public static c5d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (c5d) TLObject.TLdeserialize("webDomainException", -1824741993 != i ? null : new c5d(), inputSerializedData, i, z);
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
