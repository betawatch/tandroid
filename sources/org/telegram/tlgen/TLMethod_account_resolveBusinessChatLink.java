package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_account_resolveBusinessChatLink extends TLMethod<TL_account.resolvedBusinessChatLinks> {
    public String slug;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1418913262);
        outputSerializedData.writeString(this.slug);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.resolvedBusinessChatLinks deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.resolvedBusinessChatLinks.TLdeserialize(inputSerializedData, i, z);
    }
}
