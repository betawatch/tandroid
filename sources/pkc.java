// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pkc extends okc {
    @Override // okc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-5);
        this.flags = readInt32;
        this.autoplay = TLObject.hasFlag(readInt32, 1);
        this.loop = TLObject.hasFlag(this.flags, 2);
        this.video_id = inputSerializedData.readInt64(z);
        this.caption = voe.a(qrc.a(inputSerializedData, inputSerializedData.readInt32(z), z));
    }
}
