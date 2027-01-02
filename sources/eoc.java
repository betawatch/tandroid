// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eoc extends doc {
    @Override // doc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) | 4;
        this.flags = readInt32;
        this.chosen = TLObject.hasFlag(readInt32, 1);
        this.correct = TLObject.hasFlag(this.flags, 2);
        this.option = inputSerializedData.readByteArray(z);
        this.voters = inputSerializedData.readInt32(z);
    }
}
