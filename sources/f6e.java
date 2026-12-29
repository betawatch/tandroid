// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class f6e extends TLMethod {
    public int flags;
    public boolean for_both;
    public int id;
    public g8c peer;
    public boolean revert;
    public n4d settings;
    public zbc wallpaper;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.setChatWallPaper";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1879389471);
        int flag = TLObject.setFlag(this.flags, 8, this.for_both);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.revert);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.wallpaper != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.settings != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.settings.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.id);
        }
    }
}
