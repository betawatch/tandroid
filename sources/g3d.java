// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class g3d extends a2d {
    public ArrayList<oub> dc_options;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateDcOptions";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dc_options = Vector.deserialize(inputSerializedData, new nkb((byte) 8), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1906403213);
        Vector.serialize(outputSerializedData, this.dc_options);
    }
}
