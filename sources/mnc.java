// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mnc extends lnc {
    public final /* synthetic */ byte a;

    public /* synthetic */ mnc(byte b) {
        this.a = b;
    }

    @Override // lnc, org.telegram.tgnet.TLObject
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
                    this.ios_sound = fjc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.android_sound = fjc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                if (TLObject.hasFlag(this.flags, 32)) {
                    this.other_sound = fjc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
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
