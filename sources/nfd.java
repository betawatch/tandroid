// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nfd extends mfd {
    public long hash;
    public ArrayList<ibd> wallpapers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.wallPapers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.wallpapers = Vector.deserialize(inputSerializedData, new ddd((byte) 10), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-842824308);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.wallpapers);
    }
}
