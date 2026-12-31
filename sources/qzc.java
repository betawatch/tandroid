// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qzc extends TLObject {
    public ArrayList<Long> documents = new ArrayList<>();
    public String emoticon;

    public static qzc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (qzc) TLObject.TLdeserialize("stickerPack", 313694676 != i ? null : new qzc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "stickerPack";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
        this.documents = Vector.deserializeLong(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(313694676);
        outputSerializedData.writeString(this.emoticon);
        Vector.serializeLong(outputSerializedData, this.documents);
    }
}
