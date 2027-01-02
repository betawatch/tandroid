// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class odc extends wcc {
    public long user_id;

    @Override // org.telegram.tgnet.json.TLJsonParser.Deserializable
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        this.offset = tLJsonParser.readInt32("offset", 0);
        this.length = tLJsonParser.readInt32("length", 0);
        this.user_id = tLJsonParser.readInt64("user_id", 0L);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageEntityMentionName";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
        this.user_id = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.json.TLJsonBuilder.Serializable
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        tLJsonBuilder.writeString("_", "messageEntityMentionName");
        tLJsonBuilder.writeInt32("offset", this.offset);
        tLJsonBuilder.writeInt32("length", this.length);
        tLJsonBuilder.writeInt64("user_id", this.user_id);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-595914432);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
        outputSerializedData.writeInt64(this.user_id);
    }
}
