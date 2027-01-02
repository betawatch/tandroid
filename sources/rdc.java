// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rdc extends wcc {
    @Override // org.telegram.tgnet.json.TLJsonParser.Deserializable
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        this.offset = tLJsonParser.readInt32("offset", 0);
        this.length = tLJsonParser.readInt32("length", 0);
        this.language = tLJsonParser.readString("language", "");
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageEntityPre";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
        this.language = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.json.TLJsonBuilder.Serializable
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        tLJsonBuilder.writeString("_", "messageEntityPre");
        tLJsonBuilder.writeInt32("offset", this.offset);
        tLJsonBuilder.writeInt32("length", this.length);
        tLJsonBuilder.writeString("language", this.language);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1938967520);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
        outputSerializedData.writeString(this.language);
    }
}
