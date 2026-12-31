// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j3c extends i3c {
    @Override // i3c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-13);
        this.poll = soc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            ArrayList<byte[]> deserializeByteArray = Vector.deserializeByteArray(inputSerializedData, z);
            ArrayList<Integer> arrayList = new ArrayList<>(deserializeByteArray.size());
            int size = deserializeByteArray.size();
            int i = 0;
            while (i < size) {
                byte[] bArr = deserializeByteArray.get(i);
                i++;
                arrayList.add(Integer.valueOf(bArr[0] - 48));
            }
            this.correct_answers = arrayList;
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.solution = inputSerializedData.readString(z);
            this.solution_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
    }
}
