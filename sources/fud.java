// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fud extends dud {
    public int dc_id;
    public byte[] encryption_iv;
    public byte[] encryption_key;
    public ArrayList<cyb> file_hashes;
    public byte[] file_token;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "upload.fileCdnRedirect";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.dc_id = inputSerializedData.readInt32(z);
        this.file_token = inputSerializedData.readByteArray(z);
        this.encryption_key = inputSerializedData.readByteArray(z);
        this.encryption_iv = inputSerializedData.readByteArray(z);
        this.file_hashes = Vector.deserialize(inputSerializedData, new ctd((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-242427324);
        outputSerializedData.writeInt32(this.dc_id);
        outputSerializedData.writeByteArray(this.file_token);
        outputSerializedData.writeByteArray(this.encryption_key);
        outputSerializedData.writeByteArray(this.encryption_iv);
        Vector.serialize(outputSerializedData, this.file_hashes);
    }
}
