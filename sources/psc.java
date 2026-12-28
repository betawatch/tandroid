// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class psc extends TLObject {
    private int flags;
    public f2d icon;
    public String name;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "tonConnectManifest";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.url = inputSerializedData.readString(z);
        this.name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon = f2d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(304255588);
        int flag = TLObject.setFlag(this.flags, 1, this.icon != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.name);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon.serializeToStream(outputSerializedData);
        }
    }
}
