// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ped extends TLObject {
    public String email;
    public int flags;
    public String hint;
    public rlc new_algo;
    public byte[] new_password_hash;
    public xtc new_secure_settings;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.passwordInputSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.new_algo = rlc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.new_password_hash = inputSerializedData.readByteArray(z);
            this.hint = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.email = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.new_secure_settings = (xtc) TLObject.TLdeserialize("secureSecretSettings", 354925740 != readInt322 ? null : new xtc(), inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1036572727);
        int flag = TLObject.setFlag(this.flags, 2, this.email != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 4, this.new_secure_settings != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.new_algo.serializeToStream(outputSerializedData);
            outputSerializedData.writeByteArray(this.new_password_hash);
            outputSerializedData.writeString(this.hint);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.email);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.new_secure_settings.serializeToStream(outputSerializedData);
        }
    }
}
