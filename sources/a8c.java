// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a8c extends z7c {
    public byte[] authenticator_data;
    public d0c client_data;
    public byte[] signature;
    public String user_handle;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputPasskeyResponseLogin";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.client_data = d0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.authenticator_data = inputSerializedData.readByteArray(z);
        this.signature = inputSerializedData.readByteArray(z);
        this.user_handle = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1021329078);
        this.client_data.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.authenticator_data);
        outputSerializedData.writeByteArray(this.signature);
        outputSerializedData.writeString(this.user_handle);
    }
}
