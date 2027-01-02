// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n1c extends m1c {
    @Override // m1c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stars_amount = inputSerializedData.readInt64(z);
        this.extended_media = Vector.deserialize(inputSerializedData, new ffb((byte) 16), z);
    }
}
