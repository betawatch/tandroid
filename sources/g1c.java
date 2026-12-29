// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g1c extends f1c {
    public final /* synthetic */ byte a;

    public /* synthetic */ g1c(byte b) {
        this.a = b;
    }

    @Override // f1c, org.telegram.tgnet.TLObject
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
