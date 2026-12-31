// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class byb extends TLObject {
    public boolean exclude_archive;
    public ArrayList<Integer> filter_ids;
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "feedSourcesSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.exclude_archive = TLObject.hasFlag(readInt32, 1);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.filter_ids = Vector.deserializeInt(inputSerializedData, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(333913276);
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_archive);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.filter_ids != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeInt(outputSerializedData, this.filter_ids);
        }
    }
}
