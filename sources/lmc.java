// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lmc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public ArrayList<kmc> cells = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageTableRow";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.cells = Vector.deserialize(inputSerializedData, new zgc((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-524237339);
        Vector.serialize(outputSerializedData, this.cells);
    }
}
