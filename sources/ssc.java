// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ssc extends TLObject {
    public String client_id;
    public boolean closed;
    public boolean closing;
    public String dapp_client_id;
    public int date;
    private int flags;
    public long id;
    public psc manifest;
    public Integer manifest_error;
    public byte[] nonce;
    public boolean pending;

    public static ssc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (ssc) TLObject.TLdeserialize("tonConnectSession", 308631238 != i ? null : new ssc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "tonConnectSession";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.pending = TLObject.hasFlag(readInt32, 1);
        this.closing = TLObject.hasFlag(this.flags, 2);
        this.closed = TLObject.hasFlag(this.flags, 4);
        this.id = inputSerializedData.readInt64(z);
        this.dapp_client_id = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.client_id = inputSerializedData.readString(z);
        }
        this.nonce = inputSerializedData.readByteArray(z);
        if (TLObject.hasFlag(this.flags, 16)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.manifest = (psc) TLObject.TLdeserialize("tonConnectManifest", 304255588 != readInt322 ? null : new psc(), inputSerializedData, readInt322, z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.manifest_error = Integer.valueOf(inputSerializedData.readInt32(z));
        }
        this.date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(308631238);
        int flag = TLObject.setFlag(this.flags, 1, this.pending);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.closing);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.closed);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.client_id != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.manifest != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.manifest_error != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.dapp_client_id);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.client_id);
        }
        outputSerializedData.writeByteArray(this.nonce);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.manifest.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.manifest_error.intValue());
        }
        outputSerializedData.writeInt32(this.date);
    }
}
