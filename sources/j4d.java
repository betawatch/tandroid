// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j4d extends a2d {
    public ArrayList<byte[]> blocks;
    public c2c call;
    public int next_offset;
    public int sub_chain_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateGroupCallChainBlocks";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.sub_chain_id = inputSerializedData.readInt32(z);
        this.blocks = Vector.deserializeByteArray(inputSerializedData, z);
        this.next_offset = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1535694705);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.sub_chain_id);
        Vector.serializeByteArray(outputSerializedData, this.blocks);
        outputSerializedData.writeInt32(this.next_offset);
    }
}
