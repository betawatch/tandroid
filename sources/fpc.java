// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fpc extends bpc {
    @Override // bpc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-225);
        this.flags = readInt32;
        this.min = TLObject.hasFlag(readInt32, 1);
        byte b = 8;
        if (TLObject.hasFlag(this.flags, 2)) {
            this.results = Vector.deserialize(inputSerializedData, new zgc(b), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.total_voters = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            ArrayList<Long> deserializeLong = Vector.deserializeLong(inputSerializedData, z);
            ArrayList<bnc> arrayList = new ArrayList<>(deserializeLong.size());
            int size = deserializeLong.size();
            int i = 0;
            while (i < size) {
                Long l = deserializeLong.get(i);
                i++;
                arrayList.add(ubi.b(l.longValue()));
            }
            this.recent_voters = arrayList;
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.solution = inputSerializedData.readString(z);
            this.solution_entities = Vector.deserialize(inputSerializedData, new u27((byte) 28), z);
        }
    }
}
