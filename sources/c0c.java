// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c0c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int folder_id;
    public r2c peer;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputFolderPeer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = r2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.folder_id = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-70073706);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.folder_id);
    }
}
