package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class TLMethod_messages_reportSponsoredMessage extends TLMethod<TLRPC.channels_SponsoredMessageReportResult> {
    public byte[] option;
    public byte[] random_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(315355332);
        outputSerializedData.writeByteArray(this.random_id);
        outputSerializedData.writeByteArray(this.option);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.channels_SponsoredMessageReportResult deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.channels_SponsoredMessageReportResult.TLdeserialize(inputSerializedData, i, z);
    }
}
