// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jfc extends ifc {
    @Override // ifc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-3841);
        this.flags = readInt32;
        this.imported = TLObject.hasFlag(readInt32, 128);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.from_id = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.from_name = inputSerializedData.readString(z);
        }
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.channel_post = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.post_author = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.saved_from_peer = cic.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.saved_from_msg_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.psa_type = inputSerializedData.readString(z);
        }
    }
}
