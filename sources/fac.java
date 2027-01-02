// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fac extends b9c {
    public long game_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionGameScore";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.game_id = inputSerializedData.readInt64(z);
        this.score = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1834538890);
        outputSerializedData.writeInt64(this.game_id);
        outputSerializedData.writeInt32(this.score);
    }
}
