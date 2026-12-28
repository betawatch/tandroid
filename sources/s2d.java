// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class s2d extends TLObject {
    private int flags;
    public boolean fullscreen;
    public boolean fullsize;
    public long query_id;
    public boolean same_origin;
    public String url;

    public static s2d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (s2d) TLObject.TLdeserialize("webViewResultUrl", 1294139288 != i ? null : new s2d(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "webViewResultUrl";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.fullsize = TLObject.hasFlag(readInt32, 2);
        this.fullscreen = TLObject.hasFlag(this.flags, 4);
        this.same_origin = TLObject.hasFlag(this.flags, 8);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.query_id = inputSerializedData.readInt64(z);
        }
        this.url = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1294139288);
        int flag = TLObject.setFlag(this.flags, 2, this.fullsize);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.fullscreen);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 8, this.same_origin);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.query_id);
        }
        outputSerializedData.writeString(this.url);
    }
}
