// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class tad extends TLObject {
    public ArrayList<wad> events = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageDisplayMetadata";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.events = Vector.deserialize(inputSerializedData, new zgc((byte) 29), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-735180565);
        Vector.serialize(outputSerializedData, this.events);
    }
}
