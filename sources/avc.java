// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class avc extends TLMethod {
    public TLRPC.InputUser bot;
    public boolean deleted;
    private int flags;
    public TL_account.TL_inputBusinessBotRecipients recipients;
    public TL_account.TL_businessBotRights rights;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.updateConnectedBot";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1721797758);
        int flag = TLObject.setFlag(this.flags, 2, this.deleted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.rights != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.rights.serializeToStream(outputSerializedData);
        }
        this.bot.serializeToStream(outputSerializedData);
        this.recipients.serializeToStream(outputSerializedData);
    }
}
