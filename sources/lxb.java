// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class lxb extends kxb {
    public final /* synthetic */ byte a;

    public /* synthetic */ lxb(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "chatInviteEmpty";
            default:
                return "chatInviteExported";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 1:
                int readInt32 = inputSerializedData.readInt32(z);
                this.flags = readInt32;
                this.revoked = TLObject.hasFlag(readInt32, 1);
                this.permanent = TLObject.hasFlag(this.flags, 32);
                this.request_needed = TLObject.hasFlag(this.flags, 64);
                this.link = inputSerializedData.readString(z);
                this.admin_id = inputSerializedData.readInt64(z);
                this.date = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 16)) {
                    this.start_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    this.expire_date = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.usage_limit = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    this.usage = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    this.requested = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 1024)) {
                    this.subscription_expired = inputSerializedData.readInt32(z);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    this.title = inputSerializedData.readString(z);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.subscription_pricing = gyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                    break;
                }
                break;
            default:
                super.readParams(inputSerializedData, z);
                break;
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1776236393);
                break;
            default:
                outputSerializedData.writeInt32(-1574126186);
                int flag = TLObject.setFlag(this.flags, 1, this.revoked);
                this.flags = flag;
                int flag2 = TLObject.setFlag(flag, 32, this.permanent);
                this.flags = flag2;
                int flag3 = TLObject.setFlag(flag2, 64, this.request_needed);
                this.flags = flag3;
                outputSerializedData.writeInt32(flag3);
                outputSerializedData.writeString(this.link);
                outputSerializedData.writeInt64(this.admin_id);
                outputSerializedData.writeInt32(this.date);
                if (TLObject.hasFlag(this.flags, 16)) {
                    outputSerializedData.writeInt32(this.start_date);
                }
                if (TLObject.hasFlag(this.flags, 2)) {
                    outputSerializedData.writeInt32(this.expire_date);
                }
                if (TLObject.hasFlag(this.flags, 4)) {
                    outputSerializedData.writeInt32(this.usage_limit);
                }
                if (TLObject.hasFlag(this.flags, 8)) {
                    outputSerializedData.writeInt32(this.usage);
                }
                if (TLObject.hasFlag(this.flags, 128)) {
                    outputSerializedData.writeInt32(this.requested);
                }
                if (TLObject.hasFlag(this.flags, 1024)) {
                    outputSerializedData.writeInt32(this.subscription_expired);
                }
                if (TLObject.hasFlag(this.flags, 256)) {
                    outputSerializedData.writeString(this.title);
                }
                if (TLObject.hasFlag(this.flags, 512)) {
                    this.subscription_pricing.serializeToStream(outputSerializedData);
                    break;
                }
                break;
        }
    }
}
