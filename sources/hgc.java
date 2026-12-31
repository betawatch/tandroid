// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class hgc extends mfc {
    public mfc attached_media;
    public soc poll;
    public apc results;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageMediaPoll";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.poll = soc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.results = apc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.attached_media = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2000637542);
        int flag = TLObject.setFlag(this.flags, 1, this.attached_media != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.poll.serializeToStream(outputSerializedData);
        this.results.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.attached_media.serializeToStream(outputSerializedData);
        }
    }
}
