// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jmc extends imc {
    public final /* synthetic */ byte a;

    public /* synthetic */ jmc(byte b) {
        this.a = b;
    }

    @Override // imc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                int readInt32 = inputSerializedData.readInt32(z) & (-2033);
                this.flags = readInt32;
                if (TLObject.hasFlag(readInt32, 1)) {
                    this.show_previews = inputSerializedData.readBool(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.silent = inputSerializedData.readBool(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.mute_until = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    inputSerializedData.readString(z);
                    this.flags &= -9;
                    break;
                }
                break;
            case 1:
                int readInt322 = inputSerializedData.readInt32(z) & (-1985);
                this.flags = readInt322;
                if (TLObject.hasFlag(readInt322, 1)) {
                    this.show_previews = inputSerializedData.readBool(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.silent = inputSerializedData.readBool(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.mute_until = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.ios_sound = xhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.android_sound = xhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.other_sound = xhc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    break;
                }
                break;
            default:
                this.flags |= 5;
                this.mute_until = inputSerializedData.readInt32(z);
                inputSerializedData.readString(z);
                this.show_previews = inputSerializedData.readBool(z);
                inputSerializedData.readInt32(z);
                break;
        }
    }
}
