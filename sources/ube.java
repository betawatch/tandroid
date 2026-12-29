// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ube extends TLMethod {
    public y6c call;
    public int flags;
    public boolean start;
    public String title;
    public boolean video;
    public boolean video_portrait;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.toggleGroupCallRecord";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-248985848);
        int flag = TLObject.setFlag(this.flags, 1, this.start);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.title != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.call.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeBool(this.video_portrait);
        }
    }
}
