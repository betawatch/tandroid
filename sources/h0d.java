// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class h0d extends TLObject {
    public int flags;
    public ylc from;
    public String from_name;
    public boolean modified;
    public int story_id;

    public static h0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (h0d) TLObject.TLdeserialize("storyFwdHeader", -1205411504 != i ? null : new h0d(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "storyFwdHeader";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.modified = TLObject.hasFlag(readInt32, 8);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.from_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.story_id = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1205411504);
        int flag = TLObject.setFlag(this.flags, 8, this.modified);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.from != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.from_name != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.from_name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.story_id);
        }
    }
}
