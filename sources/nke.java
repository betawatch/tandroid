// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nke extends TLMethod {
    public byte[] block;
    public j0c call;
    public int flags;
    public String invite_hash;
    public r2c join_as;
    public boolean muted;
    public vpb params;
    public byte[] public_key;
    public boolean video_stopped;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.joinGroupCall";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1883951017);
        int flag = TLObject.setFlag(this.flags, 1, this.muted);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.video_stopped);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.invite_hash != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.call.serializeToStream(outputSerializedData);
        this.join_as.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.invite_hash);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeBytes(this.public_key);
            outputSerializedData.writeByteArray(this.block);
        }
        this.params.serializeToStream(outputSerializedData);
    }
}
