// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hrb extends grb {
    @Override // grb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-49);
        this.id = inputSerializedData.readString(z);
        this.type = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.description = inputSerializedData.readString(z);
        }
        this.send_message = tqb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }
}
