// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fsc extends esc {
    public final /* synthetic */ byte a;

    public /* synthetic */ fsc(byte b) {
        this.a = b;
    }

    @Override // esc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z) & (-31);
                this.views_count = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
                    break;
                }
                break;
            default:
                int readInt32 = (inputSerializedData.readInt32(z) & (-13)) | 16;
                this.flags = readInt32;
                this.has_viewers = TLObject.hasFlag(readInt32, 2);
                this.views_count = inputSerializedData.readInt32(z);
                this.reactions_count = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.recent_viewers = Vector.deserializeLong(inputSerializedData, z);
                    break;
                }
                break;
        }
    }
}
