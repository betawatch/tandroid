// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.VectorLegacy;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n9c extends m9c {
    public final /* synthetic */ byte a;

    public /* synthetic */ n9c(byte b) {
        this.a = b;
    }

    @Override // m9c, org.telegram.tgnet.TLObject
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
