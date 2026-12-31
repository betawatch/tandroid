// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t8c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String key;
    public u8c value;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "jsonObjectValue";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.key = inputSerializedData.readString(z);
        this.value = u8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1059185703);
        outputSerializedData.writeString(this.key);
        this.value.serializeToStream(outputSerializedData);
    }
}
