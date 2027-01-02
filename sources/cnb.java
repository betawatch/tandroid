// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cnb extends rmb {
    @Override // rmb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags |= 8204;
        this.id = inputSerializedData.readInt32(z);
        this.participants = xnb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.chat_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.exported_invite = cvb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.bot_info = Vector.deserialize(inputSerializedData, new fce((byte) 14), z);
    }
}
