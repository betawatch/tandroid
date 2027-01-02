// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class bqc extends aqc {
    public static final int constructor = -1546531968;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "reactionCount";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.chosen_order = inputSerializedData.readInt32(z);
        }
        this.reaction = zpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.count = inputSerializedData.readInt32(z);
        this.chosen = TLObject.hasFlag(this.flags, 1);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.chosen_order);
        }
        this.reaction.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
