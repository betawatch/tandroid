// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class swc extends ewc {
    public boolean crafted;
    public dsb document;
    int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAttributeModel";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.crafted = TLObject.hasFlag(readInt32, 1);
        this.name = inputSerializedData.readString(z);
        this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.rarity = kwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1448235490);
        int flag = TLObject.setFlag(this.flags, 1, this.crafted);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.name);
        this.document.serializeToStream(outputSerializedData);
        this.rarity.serializeToStream(outputSerializedData);
    }
}
