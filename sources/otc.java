// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class otc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int date;
    public int msg_id;
    public int offset;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "searchResultPosition";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.msg_id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        this.offset = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2137295719);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt32(this.offset);
    }
}
