// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nac extends TLObject {
    public int from_version;
    public String lang_code;
    public ArrayList<pac> strings;
    public int version;

    public static nac a(InputSerializedData inputSerializedData, int i, boolean z) {
        nac nacVar;
        if (-209337866 != i) {
            nacVar = null;
        } else {
            nacVar = new nac();
            nacVar.strings = new ArrayList<>();
        }
        return (nac) TLObject.TLdeserialize("langPackDifference", nacVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "langPackDifference";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.lang_code = inputSerializedData.readString(z);
        this.from_version = inputSerializedData.readInt32(z);
        this.version = inputSerializedData.readInt32(z);
        this.strings = Vector.deserialize(inputSerializedData, new dpb((byte) 17), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-209337866);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
        outputSerializedData.writeInt32(this.version);
        Vector.serialize(outputSerializedData, this.strings);
    }
}
