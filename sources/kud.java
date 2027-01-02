// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kud extends iud {
    public int dc_id;
    public byte[] encryption_iv;
    public byte[] encryption_key;
    public ArrayList<uvb> file_hashes;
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
        this.file_hashes = Vector.deserialize(inputSerializedData, new isd((byte) 17), z);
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
