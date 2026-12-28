// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v1d extends u1d {
    public final /* synthetic */ byte a;

    public /* synthetic */ v1d(byte b) {
        this.a = b;
    }

    @Override // u1d, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-241);
                this.flags = readInt32;
                this.blur = TLObject.hasFlag(readInt32, 2);
                this.motion = TLObject.hasFlag(this.flags, 4);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.background_color = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.intensity = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-225);
                this.flags = readInt322;
                this.blur = TLObject.hasFlag(readInt322, 2);
                this.motion = TLObject.hasFlag(this.flags, 4);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.background_color = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.second_background_color = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.intensity = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.rotation = inputSerializedData.readInt32(z);
                    break;
                }
                break;
            default:
                int readInt323 = inputSerializedData.readInt32(z) & (-129);
                this.flags = readInt323;
                this.blur = TLObject.hasFlag(readInt323, 2);
                this.motion = TLObject.hasFlag(this.flags, 4);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.background_color = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.second_background_color = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.third_background_color = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 64)) {
                    this.fourth_background_color = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.intensity = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.rotation = inputSerializedData.readInt32(z);
                    break;
                }
                break;
        }
    }
}
