// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pnc extends nnc {
    private int flags;
    public String password;
    public boolean stun;
    public boolean turn;
    public String username;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "phoneConnectionWebrtc";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.turn = TLObject.hasFlag(readInt32, 1);
        this.stun = TLObject.hasFlag(this.flags, 2);
        this.id = inputSerializedData.readInt64(z);
        this.ip = inputSerializedData.readString(z);
        this.ipv6 = inputSerializedData.readString(z);
        this.port = inputSerializedData.readInt32(z);
        this.username = inputSerializedData.readString(z);
        this.password = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1667228533);
        int flag = TLObject.setFlag(this.flags, 1, this.turn);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.stun);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.ip);
        outputSerializedData.writeString(this.ipv6);
        outputSerializedData.writeInt32(this.port);
        outputSerializedData.writeString(this.username);
        outputSerializedData.writeString(this.password);
    }
}
