package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_help_getTimezonesList extends TLMethod<TLRPC.help_timezonesList> {
    public int hash;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1236468288);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.help_timezonesList deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_timezonesList.TLdeserialize(inputSerializedData, i, z);
    }
}
