// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class usb extends tsb {
    public final /* synthetic */ byte a;

    public /* synthetic */ usb(byte b) {
        this.a = b;
    }

    @Override // tsb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = inputSerializedData.readInt32(z);
                this.chat_id = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    this.self_participant = ksb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                    break;
                }
                break;
            default:
                this.chat_id = inputSerializedData.readInt32(z);
                break;
        }
    }
}
