// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class lkd extends kkd {
    public static final int constructor = 1395946908;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "help.premiumPromo";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.status_text = inputSerializedData.readString(z);
        this.status_entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        this.video_sections = Vector.deserializeString(inputSerializedData, z);
        this.videos = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
        this.period_options = Vector.deserialize(inputSerializedData, new lhd((byte) 18), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeString(this.status_text);
        Vector.serialize(outputSerializedData, this.status_entities);
        Vector.serializeString(outputSerializedData, this.video_sections);
        Vector.serialize(outputSerializedData, this.videos);
        Vector.serialize(outputSerializedData, this.period_options);
        Vector.serialize(outputSerializedData, this.users);
    }
}
