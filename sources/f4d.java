// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f4d extends a2d {
    public ArrayList<eyb> folder_peers;
    public int pts;
    public int pts_count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateFolderPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.folder_peers = Vector.deserialize(inputSerializedData, new zgc((byte) 21), z);
        this.pts = inputSerializedData.readInt32(z);
        this.pts_count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(422972864);
        Vector.serialize(outputSerializedData, this.folder_peers);
        outputSerializedData.writeInt32(this.pts);
        outputSerializedData.writeInt32(this.pts_count);
    }
}
