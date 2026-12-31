// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lpc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public long client_id;
    public int importers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "popularContact";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.client_id = inputSerializedData.readInt64(z);
        this.importers = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1558266229);
        outputSerializedData.writeInt64(this.client_id);
        outputSerializedData.writeInt32(this.importers);
    }
}
