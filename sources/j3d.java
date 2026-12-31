// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j3d extends a2d {
    public c2c call;
    public ArrayList<Integer> messages;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateDeleteGroupCallMessages";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1048963372);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.messages);
    }
}
