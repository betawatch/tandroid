// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class jdd extends tcd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "webPagePending";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.url = inputSerializedData.readString(z);
        }
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1328464313);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.url);
        }
        outputSerializedData.writeInt32(this.date);
    }
}
