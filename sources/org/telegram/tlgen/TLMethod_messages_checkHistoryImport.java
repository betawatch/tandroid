package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class TLMethod_messages_checkHistoryImport extends TLMethod<TLRPC.TL_messages_historyImportParsed> {
    public String import_head;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1140726259);
        outputSerializedData.writeString(this.import_head);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.TL_messages_historyImportParsed deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_historyImportParsed.TLdeserialize(inputSerializedData, i, z);
    }
}
