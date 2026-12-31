// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ffd extends TLObject {
    public String email_pattern;
    public int length;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.sentEmailCode";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email_pattern = inputSerializedData.readString(z);
        this.length = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2128640689);
        outputSerializedData.writeString(this.email_pattern);
        outputSerializedData.writeInt32(this.length);
    }
}
