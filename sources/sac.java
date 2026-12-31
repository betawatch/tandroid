// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sac extends rac {
    public final /* synthetic */ byte a;

    public /* synthetic */ sac(byte b) {
        this.a = b;
    }

    @Override // rac, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.users = VectorLegacy.deserialize_IntAsLong(inputSerializedData, z);
                break;
            default:
                int readInt32 = inputSerializedData.readInt32(z);
                ArrayList<Long> arrayList = new ArrayList<>(1);
                arrayList.add(Long.valueOf(readInt32));
                this.users = arrayList;
                break;
        }
    }
}
