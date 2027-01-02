// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class bkc extends oic {
    public int flags;
    public long photo_id;
    public boolean spoiler;
    public String url;
    public long webpage_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockPhoto";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.spoiler = TLObject.hasFlag(readInt32, 2);
        this.photo_id = inputSerializedData.readInt64(z);
        this.caption = rkc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.url = inputSerializedData.readString(z);
            this.webpage_id = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(391759200);
        int flag = TLObject.setFlag(this.flags, 2, this.spoiler);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.photo_id);
        this.caption.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.url);
            outputSerializedData.writeInt64(this.webpage_id);
        }
    }
}
