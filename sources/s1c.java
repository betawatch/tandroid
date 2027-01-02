// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s1c extends r1c {
    @Override // r1c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z) & (-13);
        this.poll = aoc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
            this.solution_entities = Vector.deserialize(inputSerializedData, new m07((byte) 28), z);
        }
    }
}
