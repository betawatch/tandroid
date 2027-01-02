// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class enc extends dnc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phoneCallProtocol";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.udp_p2p = TLObject.hasFlag(readInt32, 1);
        this.udp_reflector = TLObject.hasFlag(this.flags, 2);
        this.min_layer = inputSerializedData.readInt32(z);
        this.max_layer = inputSerializedData.readInt32(z);
        this.library_versions = Vector.deserializeString(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-58224696);
        int flag = TLObject.setFlag(this.flags, 1, this.udp_p2p);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.udp_reflector);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.min_layer);
        outputSerializedData.writeInt32(this.max_layer);
        Vector.serializeString(outputSerializedData, this.library_versions);
    }
}
