// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k2d extends e2d {
    public long bot_id;
    private int flags;
    public ohb widget;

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
            this.widget = (ohb) TLObject.TLdeserialize("botProfileWidget", 2082111522 != readInt32 ? null : new ohb(), inputSerializedData, readInt32, z);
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
