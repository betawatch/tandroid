// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class avc extends muc {
    public boolean can_stop;
    private int flags;
    public boolean keep_on_stop;
    public long random_id;
    public h1d text;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "sendMessageTextDraftAction";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.can_stop = TLObject.hasFlag(readInt32, 1);
        this.keep_on_stop = TLObject.hasFlag(this.flags, 2);
        this.random_id = inputSerializedData.readInt64(z);
        this.text = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(909162586);
        int flag = TLObject.setFlag(this.flags, 1, this.can_stop);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.keep_on_stop);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.random_id);
        this.text.serializeToStream(outputSerializedData);
    }
}
