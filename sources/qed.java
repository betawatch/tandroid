// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qed extends TLObject {
    public String email;
    private int flags;
    public xtc secure_settings;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.passwordSettings";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.email = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.secure_settings = (xtc) TLObject.TLdeserialize("secureSecretSettings", 354925740 != readInt322 ? null : new xtc(), inputSerializedData, readInt322, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1705233435);
        int flag = TLObject.setFlag(this.flags, 1, this.email != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.secure_settings != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.email);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.secure_settings.serializeToStream(outputSerializedData);
        }
    }
}
