// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kld extends ild {
    public int dc_id;
    public byte[] encryption_iv;
    public byte[] encryption_key;
    public ArrayList<f3c> file_hashes;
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
        this.file_hashes = Vector.deserialize(inputSerializedData, new akd((byte) 7), z);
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
