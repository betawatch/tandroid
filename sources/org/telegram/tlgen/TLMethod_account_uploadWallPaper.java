package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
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
