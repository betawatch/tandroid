// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class roc extends poc {
    @Override // poc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        int readInt32 = inputSerializedData.readInt32(z) & (-8129);
        this.flags = readInt32;
        this.closed = TLObject.hasFlag(readInt32, 1);
        this.public_voters = TLObject.hasFlag(this.flags, 2);
        this.multiple_choice = TLObject.hasFlag(this.flags, 4);
        this.quiz = TLObject.hasFlag(this.flags, 8);
        this.question = ndi.a(inputSerializedData.readString(z));
        this.answers = Vector.deserialize(inputSerializedData, new o7f((byte) 9), z);
        if (TLObject.hasFlag(this.flags, 16)) {
            this.close_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.close_date = inputSerializedData.readInt32(z);
        }
    }
}
