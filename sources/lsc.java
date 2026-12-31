// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lsc extends urc {
    public long document_id;
    public int h;
    public long photo_id;
    public int w;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "textImage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.document_id = inputSerializedData.readInt64(z);
        this.w = inputSerializedData.readInt32(z);
        this.h = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(136105807);
        outputSerializedData.writeInt64(this.document_id);
        outputSerializedData.writeInt32(this.w);
        outputSerializedData.writeInt32(this.h);
    }
}
