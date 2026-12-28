// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pyb extends oyb {
    public final /* synthetic */ byte a;

    public /* synthetic */ pyb(byte b) {
        this.a = b;
    }

    @Override // oyb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-3);
                this.flags = readInt32;
                if (TLObject.hasFlag(readInt32, 1)) {
                    this.date = inputSerializedData.readInt32(z);
                    break;
                }
                break;
        }
    }

    private final void a(InputSerializedData inputSerializedData, boolean z) {
    }
}
