// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jlc extends flc {
    @Override // flc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.blocks = Vector.deserialize(inputSerializedData, new ffb((byte) 18), z);
        this.photos = Vector.deserialize(inputSerializedData, new tbc((byte) 12), z);
        this.documents = Vector.deserialize(inputSerializedData, new fce((byte) 19), z);
    }
}
