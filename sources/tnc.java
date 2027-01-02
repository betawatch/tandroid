// default package

import android.graphics.Path;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tnc extends qnc {
    public Path svgPath;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photoPathSize";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = inputSerializedData.readString(z);
        byte[] readByteArray = inputSerializedData.readByteArray(z);
        this.bytes = readByteArray;
        this.h = 512;
        this.w = 512;
        this.svgPath = beb.b(beb.a(readByteArray));
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-668906175);
        outputSerializedData.writeString(this.type);
        outputSerializedData.writeByteArray(this.bytes);
    }
}
