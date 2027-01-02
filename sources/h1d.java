// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.json.TLJsonBuilder;
import org.telegram.tgnet.json.TLJsonParser;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h1d extends TLObject implements TLJsonBuilder.Serializable, TLJsonParser.Deserializable {
    public static final /* synthetic */ int a = 0;
    public String text = "";
    public ArrayList<wcc> entities = new ArrayList<>();

    public static h1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (h1d) TLObject.TLdeserialize("textWithEntities", 1964978502 != i ? null : new h1d(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.json.TLJsonParser.Deserializable
    public final void deserializeFromJson(TLJsonParser tLJsonParser) {
        this.text = tLJsonParser.readString("text", "");
        ArrayList<wcc> readVector = tLJsonParser.readVector("entities", new vb((byte) 11));
        this.entities = readVector;
        dj0.B(this.text, readVector);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1d)) {
            return (obj instanceof String) && this.entities.isEmpty() && TextUtils.equals(this.text, (String) obj);
        }
        h1d h1dVar = (h1d) obj;
        return TextUtils.equals(this.text, h1dVar.text) && ut6.N(this.entities, h1dVar.entities);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "textWithEntities";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = inputSerializedData.readString(z);
        ArrayList<wcc> deserialize = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        this.entities = deserialize;
        dj0.B(this.text, deserialize);
    }

    @Override // org.telegram.tgnet.json.TLJsonBuilder.Serializable
    public final void serializeToJson(TLJsonBuilder tLJsonBuilder) {
        tLJsonBuilder.writeString("_", "textWithEntities");
        tLJsonBuilder.writeString("text", this.text);
        tLJsonBuilder.writeVector("entities", this.entities);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1964978502);
        outputSerializedData.writeString(this.text);
        Vector.serialize(outputSerializedData, this.entities);
    }
}
