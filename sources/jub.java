// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class jub extends TLObject {
    public static final /* synthetic */ int a = 0;
    public boolean mutual;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "contact";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.mutual = inputSerializedData.readBool(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(341499403);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeBool(this.mutual);
    }
}
