// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l7c extends TLObject {
    public int h;
    public int w;
    public int x;
    public int y;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "rect";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.x = inputSerializedData.readInt32(z);
        this.y = inputSerializedData.readInt32(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(767576119);
        outputSerializedData.writeInt32(this.x);
        outputSerializedData.writeInt32(this.y);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
    }
}
