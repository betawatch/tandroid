package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class TLMethod_messages_getWebPagePreview extends TLMethod<TL_account.webPagePreview> {
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    private int flags;
    public String message;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1460498287);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeString(this.message);
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account.webPagePreview deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.webPagePreview.TLdeserialize(inputSerializedData, i, z);
    }
}
