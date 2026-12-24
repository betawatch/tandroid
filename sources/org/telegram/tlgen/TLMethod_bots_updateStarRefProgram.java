package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_bots_updateStarRefProgram extends TLMethod<TL_payments.starRefProgram> {
    public TLRPC.InputUser bot;
    public int commission_permille;
    public int duration_months;
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2005621427);
        outputSerializedData.writeInt32(this.flags);
        this.bot.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.commission_permille);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.duration_months);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_payments.starRefProgram deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments.starRefProgram.TLdeserialize(inputSerializedData, i, z);
    }
}
