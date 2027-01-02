// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nzc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public int banned;
    public int deleted;
    public int kicked;
    public long user_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "statsGroupTopAdmin";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.deleted = inputSerializedData.readInt32(z);
        this.kicked = inputSerializedData.readInt32(z);
        this.banned = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-682079097);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.deleted);
        outputSerializedData.writeInt32(this.kicked);
        outputSerializedData.writeInt32(this.banned);
    }
}
