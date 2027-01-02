// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dkd extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int channel_min_level;
    public int color_id;
    public ekd colors;
    public ekd dark_colors;
    public int flags;
    public int group_min_level;
    public boolean hidden;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.peerColorOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.hidden = TLObject.hasFlag(readInt32, 1);
        this.color_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.colors = ekd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.dark_colors = ekd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.channel_min_level = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.group_min_level = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1377014082);
        int flag = TLObject.setFlag(this.flags, 1, this.hidden);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.colors != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.dark_colors != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeInt32(this.color_id);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.colors.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.dark_colors.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.channel_min_level);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.group_min_level);
        }
    }
}
