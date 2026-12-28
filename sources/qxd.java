// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qxd extends TLMethod {
    public byte[] data;
    private int flags;
    public boolean game;
    public int msg_id;
    public w2c password;
    public p5c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return jad.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.getBotCallbackAnswer";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1824339449);
        int flag = TLObject.setFlag(this.flags, 2, this.game);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.data != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.password != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.data);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.password.serializeToStream(outputSerializedData);
        }
    }
}
