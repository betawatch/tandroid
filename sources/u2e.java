// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u2e extends TLMethod {
    public boolean by_location;
    public boolean check_limit;
    private int flags;
    public boolean for_community_peer;
    public boolean for_personal;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return zld.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "channels.getAdminedPublicChannels";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-122669393);
        int flag = TLObject.setFlag(this.flags, 1, this.by_location);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.check_limit);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.for_personal);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.for_community_peer);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
    }
}
