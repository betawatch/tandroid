// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class qwc extends ewc {
    public int backdrop_id;
    public int center_color;
    public int edge_color;
    public int pattern_color;
    public int text_color;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAttributeBackdrop";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
        this.backdrop_id = inputSerializedData.readInt32(z);
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.pattern_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
        this.rarity = kwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1624963868);
        outputSerializedData.writeString(this.name);
        outputSerializedData.writeInt32(this.backdrop_id);
        outputSerializedData.writeInt32(this.center_color);
        outputSerializedData.writeInt32(this.edge_color);
        outputSerializedData.writeInt32(this.pattern_color);
        outputSerializedData.writeInt32(this.text_color);
        this.rarity.serializeToStream(outputSerializedData);
    }
}
