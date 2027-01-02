// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class igd extends hgd {
    int flags;
    public byte[] future_auth_token;
    public int otherwise_relogin_days;
    public boolean setup_password_required;
    public int tmp_sessions;
    public w8d user;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.authorization";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.setup_password_required = TLObject.hasFlag(readInt32, 2);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.otherwise_relogin_days = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.tmp_sessions = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.future_auth_token = inputSerializedData.readByteArray(z);
        }
        this.user = w8d.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(782418132);
        int flag = TLObject.setFlag(this.flags, 2, this.setup_password_required);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.future_auth_token != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.otherwise_relogin_days);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.tmp_sessions);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeByteArray(this.future_auth_token);
        }
        this.user.serializeToStream(outputSerializedData);
    }
}
