// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class iec extends fec {
    public static final int constructor = -238245204;

    @Override // org.telegram.tgnet.json.TLJsonParser.Deserializable
    public void deserializeFromJson(TLJsonParser tLJsonParser) {
        this.offset = tLJsonParser.readInt32("offset", 0);
        this.length = tLJsonParser.readInt32("length", 0);
        this.collapsed = tLJsonParser.readBoolean("collapsed", false);
    }

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "messageEntityBlockquote";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.collapsed = TLObject.hasFlag(readInt32, 1);
        this.offset = inputSerializedData.readInt32(z);
        this.length = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.json.TLJsonBuilder.Serializable
    public void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        tLJsonBuilder.writeString("_", "messageEntityBlockquote");
        tLJsonBuilder.writeInt32("offset", this.offset);
        tLJsonBuilder.writeInt32("length", this.length);
        tLJsonBuilder.writeBoolean("collapsed", this.collapsed);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.collapsed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.length);
    }
}
