// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jjc extends ijc {
    @Override // ijc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.webpage_id = inputSerializedData.readInt64(z);
        this.author_photo_id = inputSerializedData.readInt64(z);
        this.author = inputSerializedData.readString(z);
        this.date = inputSerializedData.readInt32(z);
        this.blocks = Vector.deserialize(inputSerializedData, new ffb((byte) 18), z);
        this.caption = voe.a(qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
    }
}
