// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tvc extends svc {
    public ArrayList<rvc> backdrops;
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "shareThemeBackdrops";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt32(z);
        this.backdrops = Vector.deserialize(inputSerializedData, new zgc((byte) 12), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1427448608);
        outputSerializedData.writeInt32(this.hash);
        Vector.serialize(outputSerializedData, this.backdrops);
    }
}
