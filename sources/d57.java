// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d57 extends dfc {
    public final /* synthetic */ byte a;

    public /* synthetic */ d57(byte b) {
        this.a = b;
    }

    @Override // dfc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.user_id = inputSerializedData.readInt64(z);
                this.id = inputSerializedData.readInt32(z);
                this.storyItem = i0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.via_mention = inputSerializedData.readBool(z);
                this.peer = rd7.w1(yhf.w0).C1(this.user_id);
                break;
            default:
                this.user_id = inputSerializedData.readInt64(z);
                this.id = inputSerializedData.readInt32(z);
                this.storyItem = i0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
        }
    }

    @Override // dfc, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-946147811);
                outputSerializedData.writeInt64(this.user_id);
                outputSerializedData.writeInt32(this.id);
                this.storyItem.serializeToStream(outputSerializedData);
                outputSerializedData.writeBool(this.via_mention);
                break;
            default:
                outputSerializedData.writeInt32(-946147809);
                outputSerializedData.writeInt64(this.user_id);
                outputSerializedData.writeInt32(this.id);
                this.storyItem.serializeToStream(outputSerializedData);
                break;
        }
    }
}
