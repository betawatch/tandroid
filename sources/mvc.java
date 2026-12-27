// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mvc extends TLMethod {
    public TLRPC.InputFile file;
    private int flags;
    public boolean for_chat;
    public String mime_type;
    public TLRPC.TL_wallPaperSettings settings;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.WallPaper.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.uploadWallPaper";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-476410109);
        int flag = TLObject.setFlag(this.flags, 1, this.for_chat);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.file.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.mime_type);
        this.settings.serializeToStream(outputSerializedData);
    }
}
