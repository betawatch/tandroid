// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uac extends b9c {
    public int schedule_date;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionGroupCallScheduled";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = j0c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.schedule_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1281329567);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.schedule_date);
    }
}
