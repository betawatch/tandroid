// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i3e extends TLMethod {
    public int flags;
    public boolean for_both;
    public int id;
    public p5c peer;
    public boolean revert;
    public t1d settings;
    public i9c wallpaper;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return ezc.a(inputSerializedData, i, z);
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
