// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ftc extends zsc {
    public long bot_id;
    private int flags;
    public nrb widget;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateBotProfileWidget";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.bot_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.widget = (nrb) TLObject.TLdeserialize("botProfileWidget", 2082111522 != readInt32 ? null : new nrb(), inputSerializedData, readInt32, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1899234323);
        int flag = TLObject.setFlag(this.flags, 1, this.widget != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.bot_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.widget.serializeToStream(outputSerializedData);
        }
    }
}
