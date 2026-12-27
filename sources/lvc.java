// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lvc extends TLMethod {
    public TLRPC.InputFile file;
    public String file_name;
    private int flags;
    public String mime_type;
    public TLRPC.InputFile thumb;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.uploadTheme";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(473805619);
        int flag = TLObject.setFlag(this.flags, 1, this.thumb != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.file.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.thumb.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.file_name);
        outputSerializedData.writeString(this.mime_type);
    }
}
