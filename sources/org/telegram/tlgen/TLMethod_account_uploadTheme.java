package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class TLMethod_account_uploadTheme extends TLMethod<TLRPC.Document> {
    public TLRPC.InputFile file;
    public String file_name;
    private int flags;
    public String mime_type;
    public TLRPC.InputFile thumb;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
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

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Document deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
    }
}
