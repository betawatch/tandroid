// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class bfc extends fec {
    public fec attached_media;
    public aoc poll;
    public ioc results;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageMediaPoll";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.poll = aoc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.results = ioc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.attached_media = fec.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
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
