// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ric extends oic {
    public long audio_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockAudio";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.audio_id = inputSerializedData.readInt64(z);
        this.caption = rkc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2143067670);
        outputSerializedData.writeInt64(this.audio_id);
        this.caption.serializeToStream(outputSerializedData);
    }
}
