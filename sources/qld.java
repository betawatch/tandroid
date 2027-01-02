// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qld extends pld {
    @Override // pld, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-9);
        this.flags = readInt32;
        this.gallery = TLObject.hasFlag(readInt32, 1);
        this.query_id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.switch_pm = zwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.results = Vector.deserialize(inputSerializedData, new lhd((byte) 25), z);
        this.cache_time = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
    }
}
