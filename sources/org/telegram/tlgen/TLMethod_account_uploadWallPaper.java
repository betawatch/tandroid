package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TLMethod_account_uploadWallPaper extends TLMethod<TLRPC.WallPaper> {
    public TLRPC.InputFile file;
    private int flags;
    public boolean for_chat;
    public String mime_type;
    public TLRPC.TL_wallPaperSettings settings;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-476410109);
        int flag = TLObject.setFlag(this.flags, 1, this.for_chat);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.file.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.mime_type);
        this.settings.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.WallPaper deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.WallPaper.TLdeserialize(inputSerializedData, i, z);
    }
}
