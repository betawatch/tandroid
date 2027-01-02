// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class jgb extends igb {
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.has_preview_medias = TLObject.hasFlag(readInt32, 64);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.user_id = inputSerializedData.readInt64(z);
        }
        byte b = 2;
        if (TLObject.hasFlag(this.flags, 2)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.description_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.description_document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.commands = Vector.deserialize(inputSerializedData, new ffb(b), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.menu_button = khb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.privacy_policy_url = inputSerializedData.readString(z);
        }
        TLObject tLObject = null;
        if (TLObject.hasFlag(this.flags, 256)) {
            int readInt322 = inputSerializedData.readInt32(z);
            this.app_settings = (cgb) TLObject.TLdeserialize("botAppSettings", -912582320 != readInt322 ? null : new cgb(), inputSerializedData, readInt322, z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            int readInt323 = inputSerializedData.readInt32(z);
            if (readInt323 == -1591021569) {
                tLObject = new thb();
            } else if (readInt323 == -1328716265) {
                tLObject = new uhb();
            }
            this.verifier_settings = (shb) TLObject.TLdeserialize("BotVerifierSettings", tLObject, inputSerializedData, readInt323, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1300890265);
        int flag = TLObject.setFlag(this.flags, 64, this.has_preview_medias);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.description != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.description_photo != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.description_document != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.menu_button != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 128, this.privacy_policy_url != null);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 256, this.app_settings != null);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 512, this.verifier_settings != null);
        this.flags = flag8;
        outputSerializedData.writeInt32(flag8);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.user_id);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.description_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.description_document.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serialize(outputSerializedData, this.commands);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.menu_button.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeString(this.privacy_policy_url);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.app_settings.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.verifier_settings.serializeToStream(outputSerializedData);
        }
    }
}
