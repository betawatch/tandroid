// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bic extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String description;
    public boolean effort_supported;
    private int flags;
    public long icon_emoji_id;
    public String id;
    public String name;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "agentModel";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.effort_supported = TLObject.hasFlag(readInt32, 4);
        this.id = inputSerializedData.readString(z);
        this.name = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.icon_emoji_id = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-707511254);
        int flag = TLObject.setFlag(this.flags, 4, this.effort_supported);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.description != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.name);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.icon_emoji_id);
        }
    }
}
