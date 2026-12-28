// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t7c extends TLObject {
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public int flags;
    public TLRPC.InputMedia media;
    public String message;
    public long random_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputSingleMedia";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.media = TLRPC.InputMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.random_id = inputSerializedData.readInt64(z);
        this.message = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.entities = Vector.deserialize(inputSerializedData, new j57((byte) 28), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(482797855);
        outputSerializedData.writeInt32(this.flags);
        this.media.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
    }
}
