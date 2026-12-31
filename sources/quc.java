// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class quc extends huc {
    public ArrayList<byte[]> file_hash;
    public String text;
    public suc type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValueErrorTranslationFiles";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = suc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.file_hash = Vector.deserializeByteArray(inputSerializedData, z);
        this.text = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(878931416);
        this.type.serializeToStream(outputSerializedData);
        Vector.serializeByteArray(outputSerializedData, this.file_hash);
        outputSerializedData.writeString(this.text);
    }
}
