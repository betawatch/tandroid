// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p77 extends jgc {
    public final /* synthetic */ byte a;

    public /* synthetic */ p77(byte b) {
        this.a = b;
    }

    @Override // jgc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.user_id = inputSerializedData.readInt64(z);
                this.id = inputSerializedData.readInt32(z);
                this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.via_mention = inputSerializedData.readBool(z);
                this.peer = gg7.w1(zhf.w0).C1(this.user_id);
                break;
            default:
                this.user_id = inputSerializedData.readInt64(z);
                this.id = inputSerializedData.readInt32(z);
                this.storyItem = e0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
        }
    }

    @Override // jgc, org.telegram.tgnet.TLObject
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
